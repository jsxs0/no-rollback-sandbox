# no-rollback-sandbox

Small Java examples for my talk at JJUG CCC 2026 Fall (Tokyo, 28 November 2026):
**When the Code Moves Metal: Verifying AI-Written Code Where There Is No Rollback**.

Each example is a mistake that compiles, looks reasonable in review, and passes a happy-path test.
On a machine it does the wrong physical thing. Every machine here is simulated, nothing talks to real hardware.

## 1. Run the four patterns

Java 21 or newer. No build tool needed.

```
java src/RetryMove.java
java src/Units.java
java src/Narrowing.java
java src/WallClock.java
```

What you should see:

```
relative move + retry : target 100 mm, actual 300 mm
absolute move + check : target 100 mm, actual 100 mm

long     : planned 1.5 s, valve open 1500 s (25 min)
Duration : planned 1.5 s, valve open PT1.5S

sent 30000, drive reads 30000
sent 40000, drive reads -25536
sent 10000000000, drive reads -7168
checked: int16 overflow: 40000, nothing was sent

currentTimeMillis : planned 30 s, heater on 3630 s
nanoTime          : planned 30 s, heater on 30 s
```

| File | The mistake | The fix |
|---|---|---|
| `RetryMove.java` | A retry around a relative move. The move happened, only the reply was lost, so the axis moves three times. | An absolute target, and check the position before you repeat. |
| `Units.java` | Milliseconds passed to a method that takes seconds. Both are `long`, so it compiles. | Let the type carry the unit (`java.time.Duration`). |
| `Narrowing.java` | `(short)` into a signed 16-bit register. Java never throws on a narrowing conversion (JLS 5.1.3), the value is just wrong. | Check the range first, like `Math.toIntExact` does. |
| `WallClock.java` | Elapsed time from `currentTimeMillis()`. An NTP step moves the wall clock, so the heater stays on. | Measure elapsed time with `nanoTime()`. |

## 2. The gates (Maven)

`guards/` has the same ideas as a small project, with four tools that catch them in CI:

- **ArchUnit**: only `sandbox.safety` may talk to the device package.
- **jqwik**: one property, "the drive reads what we sent, or we refuse to send it", finds the overflow and shrinks it to `32768`.
- **forbiddenapis**: `System.currentTimeMillis()`, `Instant.now()` and `LocalDateTime.now()` are not allowed in control code.
- **PIT**: mutation testing shows whether the tests would notice a wrong boundary.

```
cd guards
mvn verify               # green: the safe code passes every gate
mvn verify -Pcatches     # red: adds the bad code in src/bad and src/badtest, every gate fails
```

Mutation testing, first with only a happy-path test, then with four edge tests written from the data sheet:

```
mvn test-compile org.pitest:pitest-maven:mutationCoverage -Dpit.tests=sandbox.registers.Int16HappyPathTest
>> Generated 5 mutations Killed 3 (60%)

mvn org.pitest:pitest-maven:mutationCoverage '-Dpit.tests=sandbox.registers.Int16*Test'
>> Generated 5 mutations Killed 5 (100%)
```

The two mutants that survive the happy-path test move a limit by one: `<` becomes `<=`, and `>` becomes `>=`.
The happy-path test passes either way, so it could not tell you if a limit was off by one.

## Sources

- Ariane 501 Inquiry Board report, 19 July 1996
- NASA, Mars Climate Orbiter loss, 1999
- N. Leveson and C. Turner, "An Investigation of the Therac-25 Accidents", IEEE Computer, July 1993
- The Java Language Specification, section 5.1.3, Narrowing Primitive Conversion
- `java.lang.System` Javadoc, `nanoTime()` and `currentTimeMillis()`

## License

MIT

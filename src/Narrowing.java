/**
 * Pattern 3: a narrowing cast into a 16-bit register.
 *
 * Java never throws on a narrowing primitive conversion (JLS 5.1.3).
 * The value is simply wrong.
 *
 * Run: java src/Narrowing.java
 */
public class Narrowing {

    /** A simulated drive. Its target register is a signed 16-bit value. */
    static final class Drive {
        short targetRegister;

        int target() {
            return targetRegister;
        }
    }

    // [slide narrowing-bad]
    static void sendTarget(Drive drive, long targetCounts) {
        drive.targetRegister = (short) targetCounts;
    }
    // [/slide]

    // [slide narrowing-fix]
    static short toInt16Exact(long value) {
        if (value < Short.MIN_VALUE || value > Short.MAX_VALUE) {
            throw new ArithmeticException("int16 overflow: " + value);
        }
        return (short) value;
    }
    // [/slide]

    public static void main(String[] args) {
        Drive drive = new Drive();
        for (long target : new long[] {30_000, 40_000, 10_000_000_000L}) {
            sendTarget(drive, target);
            System.out.printf("sent %d, drive reads %d%n", target, drive.target());
        }
        try {
            drive.targetRegister = toInt16Exact(40_000);
        } catch (ArithmeticException e) {
            System.out.println("checked: " + e.getMessage() + ", nothing was sent");
        }
    }
}

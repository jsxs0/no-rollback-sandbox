/**
 * Pattern 4: measuring elapsed time with the wall clock.
 *
 * SimSystem stands in for java.lang.System, so the demo runs instantly.
 * Its wall clock can be stepped back, like an NTP correction.
 *
 * Run: java src/WallClock.java
 */
public class WallClock {

    static final class SimSystem {
        private long wallMillis = 1_795_000_000_000L;
        private long monoNanos;
        private long seconds;

        long currentTimeMillis() {
            return wallMillis;
        }

        long nanoTime() {
            return monoNanos;
        }

        void sleepOneSecond() {
            wallMillis += 1_000;
            monoNanos += 1_000_000_000L;
            seconds++;
            if (seconds == 10) {
                wallMillis -= 3_600_000; // the first NTP sync steps the clock back one hour
            }
        }
    }

    static final class Heater {
        long onSeconds;
    }

    // [slide clock-bad]
    static void heat(SimSystem sys, Heater heater, long millis) {
        long start = sys.currentTimeMillis();
        while (sys.currentTimeMillis() - start < millis) {
            heater.onSeconds++;
            sys.sleepOneSecond();
        }
    }
    // [/slide]

    // [slide clock-fix]
    static void heatMonotonic(SimSystem sys, Heater heater, long millis) {
        long start = sys.nanoTime();
        while (sys.nanoTime() - start < millis * 1_000_000) {
            heater.onSeconds++;
            sys.sleepOneSecond();
        }
    }
    // [/slide]

    public static void main(String[] args) {
        Heater h1 = new Heater();
        heat(new SimSystem(), h1, 30_000);
        System.out.printf("currentTimeMillis : planned 30 s, heater on %d s%n", h1.onSeconds);

        Heater h2 = new Heater();
        heatMonotonic(new SimSystem(), h2, 30_000);
        System.out.printf("nanoTime          : planned 30 s, heater on %d s%n", h2.onSeconds);
    }
}

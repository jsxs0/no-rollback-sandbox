import java.time.Duration;

/**
 * Pattern 2: a number without a unit.
 *
 * Run: java src/Units.java
 */
public class Units {

    /** A simulated valve. It records how long it was told to stay open. */
    static final class Valve {
        long openSeconds;
        Duration openTime;

        void openForSeconds(long seconds) {
            openSeconds = seconds;
        }

        void openFor(Duration time) {
            openTime = time;
        }
    }

    // [slide units-bad]
    record Recipe(String step, long flushMillis) {}

    static void flush(Valve valve, Recipe recipe) {
        valve.openForSeconds(recipe.flushMillis()); // it compiles
    }
    // [/slide]

    // [slide units-fix]
    record TypedRecipe(String step, Duration flush) {}

    static void flush(Valve valve, TypedRecipe recipe) {
        valve.openFor(recipe.flush()); // the unit comes with it
    }
    // [/slide]

    public static void main(String[] args) {
        Valve v1 = new Valve();
        flush(v1, new Recipe("rinse", 1_500));
        System.out.printf("long     : planned 1.5 s, valve open %d s (%d min)%n",
                v1.openSeconds, v1.openSeconds / 60);

        Valve v2 = new Valve();
        flush(v2, new TypedRecipe("rinse", Duration.ofMillis(1_500)));
        System.out.printf("Duration : planned 1.5 s, valve open %s%n", v2.openTime);
    }
}

package sandbox.bad;

/** The cast that compiles, runs and never complains. */
public final class BadInt16 {

    private BadInt16() {
    }

    public static short encode(int counts) {
        return (short) counts;
    }
}

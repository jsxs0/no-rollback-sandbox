package sandbox.bad;

/** Elapsed time on the wall clock. An NTP step makes it wrong. */
public final class BadDwell {

    public boolean done(long startMillis, long dwellMillis) {
        return System.currentTimeMillis() - startMillis >= dwellMillis;
    }
}

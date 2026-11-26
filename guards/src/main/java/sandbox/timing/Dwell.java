package sandbox.timing;

import java.time.Duration;
import java.util.function.LongSupplier;

/** Elapsed time on the monotonic clock, so a wall-clock step cannot stretch it. */
public final class Dwell {

    private final LongSupplier nanoTime;

    public Dwell() {
        this(System::nanoTime);
    }

    public Dwell(LongSupplier nanoTime) {
        this.nanoTime = nanoTime;
    }

    public long start() {
        return nanoTime.getAsLong();
    }

    public boolean done(long startNanos, Duration dwell) {
        return nanoTime.getAsLong() - startNanos >= dwell.toNanos();
    }
}

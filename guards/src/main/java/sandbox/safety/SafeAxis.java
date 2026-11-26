package sandbox.safety;

import java.util.concurrent.TimeoutException;
import sandbox.device.Axis;

/** The only door to the axis. It owns the soft limits and the retry rule. */
public final class SafeAxis {

    public static final int MIN_MM = 0;
    public static final int MAX_MM = 500;

    private final Axis axis;

    public SafeAxis(Axis axis) {
        this.axis = axis;
    }

    public void moveTo(int targetMm) throws TimeoutException {
        if (targetMm < MIN_MM || targetMm > MAX_MM) {
            throw new IllegalArgumentException("outside soft limits: " + targetMm + " mm");
        }
        for (int attempt = 1; ; attempt++) {
            try {
                axis.moveTo(targetMm);
                return;
            } catch (TimeoutException e) {
                if (axis.position() == targetMm) return; // already there
                if (attempt == 3) throw e;
            }
        }
    }

    public int position() {
        return axis.position();
    }
}

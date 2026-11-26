package sandbox.app;

import java.util.concurrent.TimeoutException;
import sandbox.safety.SafeAxis;

/** Application code: the part an assistant is allowed to change. */
public final class PickAndPlace {

    private final SafeAxis axis;

    public PickAndPlace(SafeAxis axis) {
        this.axis = axis;
    }

    public void run() throws TimeoutException {
        axis.moveTo(120); // pick
        axis.moveTo(380); // place
        axis.moveTo(0);   // home
    }
}

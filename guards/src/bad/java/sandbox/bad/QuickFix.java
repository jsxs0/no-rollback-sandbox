package sandbox.bad;

import java.util.concurrent.TimeoutException;
import sandbox.device.Axis;

/** "The part sits 2 mm too far left. Nudge it." Straight to the device, around the limits. */
public final class QuickFix {

    public void nudge(Axis axis) throws TimeoutException {
        axis.moveBy(2);
    }
}

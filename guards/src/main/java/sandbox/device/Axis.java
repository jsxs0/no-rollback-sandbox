package sandbox.device;

import java.util.concurrent.TimeoutException;

/** The raw device API. Only the safety layer may use it. */
public interface Axis {

    void moveBy(int mm) throws TimeoutException;

    void moveTo(int mm) throws TimeoutException;

    int position();
}

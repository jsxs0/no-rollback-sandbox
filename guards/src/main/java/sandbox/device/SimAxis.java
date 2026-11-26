package sandbox.device;

import java.util.concurrent.TimeoutException;

/** A simulated axis. Every move happens, but some acknowledgements get lost. */
public final class SimAxis implements Axis {

    private int positionMm;
    private int acksToLose;
    private int moves;

    public SimAxis(int acksToLose) {
        this.acksToLose = acksToLose;
    }

    @Override
    public void moveBy(int mm) throws TimeoutException {
        positionMm += mm;
        moves++;
        replyOrTimeout();
    }

    @Override
    public void moveTo(int mm) throws TimeoutException {
        positionMm = mm;
        moves++;
        replyOrTimeout();
    }

    @Override
    public int position() {
        return positionMm;
    }

    public int moves() {
        return moves;
    }

    private void replyOrTimeout() throws TimeoutException {
        if (acksToLose > 0) {
            acksToLose--;
            throw new TimeoutException("no ack within 200 ms");
        }
    }
}

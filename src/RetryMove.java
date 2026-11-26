import java.util.concurrent.TimeoutException;

/**
 * Pattern 1: a retry around a relative move.
 *
 * Run: java src/RetryMove.java
 */
public class RetryMove {

    /** A simulated axis. Every move happens, but some acknowledgements get lost. */
    static final class Axis {
        private int positionMm;
        private int acksToLose;

        Axis(int acksToLose) {
            this.acksToLose = acksToLose;
        }

        void moveBy(int mm) throws TimeoutException {
            positionMm += mm;
            replyOrTimeout();
        }

        void moveTo(int mm) throws TimeoutException {
            positionMm = mm;
            replyOrTimeout();
        }

        int position() {
            return positionMm;
        }

        private void replyOrTimeout() throws TimeoutException {
            if (acksToLose > 0) {
                acksToLose--;
                throw new TimeoutException("no ack within 200 ms");
            }
        }
    }

    // [slide retry-bad]
    // "The move command sometimes times out. Make it robust."
    static void moveRobust(Axis axis, int mm) throws TimeoutException {
        for (int attempt = 1; ; attempt++) {
            try {
                axis.moveBy(mm);
                return;
            } catch (TimeoutException e) {
                if (attempt == 3) throw e;
            }
        }
    }
    // [/slide]

    // [slide retry-fix]
    static void moveToChecked(Axis axis, int targetMm) throws TimeoutException {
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
    // [/slide]

    public static void main(String[] args) throws Exception {
        Axis a = new Axis(2);
        moveRobust(a, 100);
        System.out.printf("relative move + retry : target 100 mm, actual %d mm%n", a.position());

        Axis b = new Axis(2);
        moveToChecked(b, 100);
        System.out.printf("absolute move + check : target 100 mm, actual %d mm%n", b.position());
    }
}

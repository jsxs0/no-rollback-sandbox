package sandbox.safety;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import sandbox.device.SimAxis;

class SafeAxisTest {

    @Test
    void a_lost_reply_does_not_move_the_axis_twice() throws Exception {
        SimAxis device = new SimAxis(2);
        new SafeAxis(device).moveTo(100);
        assertEquals(100, device.position());
        assertEquals(1, device.moves());
    }

    @Test
    void a_target_outside_the_limits_never_reaches_the_device() {
        SimAxis device = new SimAxis(0);
        assertThrows(IllegalArgumentException.class, () -> new SafeAxis(device).moveTo(900));
        assertEquals(0, device.moves());
    }
}

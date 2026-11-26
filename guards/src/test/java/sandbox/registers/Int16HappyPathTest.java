package sandbox.registers;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** The kind of test that is written from the code: it passes, and it proves very little. */
class Int16HappyPathTest {

    @Test
    void converts_a_target() {
        assertEquals(100, Int16.toInt16Exact(100));
    }
}

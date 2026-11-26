package sandbox.registers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/** Tests written from the data sheet: the edges of a signed 16-bit register. */
class Int16EdgeTest {

    @Test
    void the_largest_value_fits() {
        assertEquals(32_767, Int16.toInt16Exact(32_767));
    }

    @Test
    void the_smallest_value_fits() {
        assertEquals(-32_768, Int16.toInt16Exact(-32_768));
    }

    @Test
    void one_above_is_refused() {
        assertThrows(ArithmeticException.class, () -> Int16.toInt16Exact(32_768));
    }

    @Test
    void one_below_is_refused() {
        assertThrows(ArithmeticException.class, () -> Int16.toInt16Exact(-32_769));
    }
}

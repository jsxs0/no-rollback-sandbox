package sandbox.registers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import net.jqwik.api.constraints.IntRange;

class Int16Properties {

    @Property
    void a_value_in_range_reads_back_exactly(@ForAll @IntRange(min = -32_768, max = 32_767) int counts) {
        assertEquals(counts, Int16.toInt16Exact(counts));
    }

    @Property
    void a_value_out_of_range_is_refused(@ForAll @IntRange(min = 32_768) int counts) {
        assertThrows(ArithmeticException.class, () -> Int16.toInt16Exact(counts));
    }
}

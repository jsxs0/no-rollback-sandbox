package sandbox.bad;

import static org.junit.jupiter.api.Assertions.assertEquals;

import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import net.jqwik.api.constraints.IntRange;

class BadInt16Properties {

    // [slide jqwik]
    @Property
    void the_drive_reads_what_we_sent_or_we_refuse(
            @ForAll @IntRange(min = 0, max = 60_000) int counts) {
        try {
            assertEquals(counts, BadInt16.encode(counts));
        } catch (ArithmeticException refused) {
            // refusing is fine, a changed value is not
        }
    }
    // [/slide]
}

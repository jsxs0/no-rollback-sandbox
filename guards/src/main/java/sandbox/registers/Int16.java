package sandbox.registers;

/** Values for signed 16-bit device registers. */
public final class Int16 {

    private Int16() {
    }

    public static short toInt16Exact(long value) {
        if (value < Short.MIN_VALUE || value > Short.MAX_VALUE) {
            throw new ArithmeticException("int16 overflow: " + value);
        }
        return (short) value;
    }
}

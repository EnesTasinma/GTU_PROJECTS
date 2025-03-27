package HWSystem.Protocols;

public class I2C implements Protocol {

    @Override
    public String toString() {
        return "I2C";
    }

    private boolean empty = true;

    @Override
    public boolean isEmpty() {
        return empty;
    }

    @Override
    public void setEmpty(boolean val) {
        empty = val;
    }

    @Override
    public String getProtocolName() {
        return "I2C";
    }

    @Override
    public String read() {
        return "Reading.";
    }

    @Override
    public String write(String data) {
        return "Writing \"" + data + "\".";
    }
}

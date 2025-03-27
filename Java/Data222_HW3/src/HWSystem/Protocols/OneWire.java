package HWSystem.Protocols;

public class OneWire implements Protocol {

    @Override
    public String toString() {
        return "OneWire";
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
        return "OneWire";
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

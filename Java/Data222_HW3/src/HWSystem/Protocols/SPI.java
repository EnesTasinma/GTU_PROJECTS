package HWSystem.Protocols;

public class SPI implements Protocol {

    @Override
    public String toString() {
        return "SPI";
    }

    private boolean empty = true;

    @Override
    public boolean isEmpty() {
        return this.empty;
    }

    @Override
    public void setEmpty(boolean val) {
        this.empty = val;
    }

    @Override
    public String getProtocolName() {
        return "SPI";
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

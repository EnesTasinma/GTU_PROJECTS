package Data222_HW1.System.Protocols;

public interface Protocol {
    String getProtocolName();
    String read();
    void write(String data);
    boolean isEmpty();
    void setEmpty(boolean val);
}
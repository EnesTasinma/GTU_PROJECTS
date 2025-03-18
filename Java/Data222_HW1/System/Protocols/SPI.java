package Data222_HW1.System.Protocols;

public class SPI implements Protocol {

    @Override
    public String toString(){
        return "SPI";
    }

    private boolean empty = true;

    @Override
    public boolean isEmpty() {
        return empty;
    }

    @Override
    public void setEmpty(boolean val){
        empty = val;
    }

    @Override
    public String getProtocolName() { return "SPI"; }
    @Override
    public String read() { return "SPI: Reading."; }
    @Override
    public void write(String data) { System.out.println("SPI: Writing \"" + data + "\"."); }
}
package Data222_HW1.System.Protocols;

public class UART implements Protocol {

    @Override
    public String toString(){
        return "UART";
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
    public String getProtocolName() { return "UART"; }
    @Override
    public String read() { return "UART: Reading."; }
    @Override
    public void write(String data) { System.out.println("UART: Writing \"" + data + "\"."); }
}
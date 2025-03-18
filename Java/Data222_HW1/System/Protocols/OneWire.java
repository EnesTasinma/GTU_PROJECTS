package Data222_HW1.System.Protocols;

public class OneWire implements Protocol {

    @Override
    public String toString(){
        return "OneWire";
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
    public String getProtocolName() { return "OneWire"; }
    @Override
    public String read() { return "OneWire: Reading."; }
    @Override
    public void write(String data) { System.out.println("OneWire: Writing \"" + data + "\"."); }
}

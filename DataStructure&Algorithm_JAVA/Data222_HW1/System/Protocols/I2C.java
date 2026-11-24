package Data222_HW1.System.Protocols;

public class I2C implements Protocol {
    
    @Override
    public String toString(){
        return "I2C";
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
    public String getProtocolName() { return "I2C"; }
    @Override
    public String read() { return "I2C: Reading."; }
    @Override
    public void write(String data) { System.out.println("I2C: Writing \"" + data + "\"."); }
}
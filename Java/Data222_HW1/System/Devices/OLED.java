package Data222_HW1.System.Devices;

import Data222_HW1.System.Protocols.Protocol;
import Data222_HW1.System.Protocols.SPI;

public class OLED extends Display {

    public OLED(Protocol protocol){
        if(!(protocol instanceof SPI)){
            System.err.println("SparkFunMD only supports SPI protocol.");
            this.protocol = null;
        }
        else this.protocol = protocol;
        state = State.OFF;
        
    }

    @Override
    public String toString() {
        return this.getName();
    }

    @Override
    public Protocol getProtocol(){
        return this.protocol;
    }

    @Override
    public void printData(String Dt){
        System.out.println(this.getName() + " Printing Data...");
        protocol.write(Dt);
    }

    @Override
    public void turnON(){
        System.out.println(this.getName() + " is turning on..!");
        state = State.ON;

        if (protocol != null) {
            protocol.write("TURN_ON " + getName());
        } else {
            System.err.println("Protocol is not set for " + getName());
        }
    }

    @Override
    public void turnOFF(){
        System.out.println(this.getName() + " is turning off..!");
        state = State.OFF;

        if (protocol != null) {
            protocol.write("TURN_OFF " + getName());
        } else {
            System.err.println("Protocol is not set for " + getName());
        }
    }
    
    @Override
    public String getName() {
        return "OLED.";
    }

    @Override
    public State getState() {
        return state;
    }
}

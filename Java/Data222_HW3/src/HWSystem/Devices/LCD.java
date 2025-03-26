package HWSystem.Devices;

import HWSystem.Protocols.I2C;
import HWSystem.Protocols.Protocol;

public class LCD extends Display {

    public LCD(Protocol protocol){
        if(!(protocol instanceof I2C)){
            System.err.println("LCD only supports I2C protocol.");
            this.protocol = null;
        }
        else{
            this.protocol = protocol;
            state = State.OFF;
        }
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
        System.out.println(this.getName() + " " + ": Printing \"" + Dt + "\"");
    }

    @Override
    public void turnON(){
        System.out.println(this.getName() + ": Turning ON");
        state = State.ON;
    }

    @Override
    public void turnOFF(){
        System.out.println(this.getName() + " Turning OFF");
        state = State.OFF;
    }
    
    @Override
    public String getName() {
        return "LCD";
    }

    @Override
    public State getState() {
        return this.state;
    }
}

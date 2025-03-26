package HWSystem.Devices;

import HWSystem.Protocols.Protocol;
import HWSystem.Protocols.SPI;

public class OLED extends Display {

    public OLED(Protocol protocol){
        if(!(protocol instanceof SPI)){
            System.err.println("OLED only supports SPI protocol.");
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
        return "OLED";
    }

    @Override
    public State getState() {
        return state;
    }
}

package Data222_HW1.System.Devices;

import Data222_HW1.System.Protocols.SPI;
import Data222_HW1.System.Protocols.Protocol;


public class PCA9685 extends MotorDriver {

    public PCA9685(Protocol protocol){
        if(!(protocol instanceof SPI)){
            System.err.println("PCA9685 only supports SPI protocol.");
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
        return "PCA9685.";
    }

    @Override
    public State getState() {
        return state;
    }

    @Override
    public void setMotorSpeed(int Sp){
        if(protocol != null){
            protocol.write("Setting Speed.");
        }
        else{
            System.err.println("Protocol is not set for " + getName());
        }
    }
}

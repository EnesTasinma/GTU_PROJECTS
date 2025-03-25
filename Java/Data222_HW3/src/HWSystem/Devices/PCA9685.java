package HWSystem.Devices;

import HWSystem.Protocols.I2C;
import HWSystem.Protocols.Protocol;


public class PCA9685 extends MotorDriver {

    public PCA9685(Protocol protocol, int ID){
        if(!(protocol instanceof I2C)){
            System.err.println("PCA9685 only supports SPI protocol.");
            this.protocol = null;
        }
        else{
            this.protocol = protocol;
            DevID4Info = ID;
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

package Data222_HW1.System.Devices;

// GY951: SPI, UART.

import Data222_HW1.System.Protocols.Protocol;
import Data222_HW1.System.Protocols.SPI;
import Data222_HW1.System.Protocols.UART;

public class GY_951 extends IMUSensor {

    public GY_951(Protocol protocol){
        if(!(protocol instanceof SPI || protocol instanceof UART)){
            System.err.println("GY_951 only supports SPI and UART protocols.");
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
    public  float getAccel(){
        protocol.read();
        return getRandomFloatInRange(5.0f, 70.0f);
    }

    @Override
    public  float getRot(){
        protocol.read();
        return getRandomFloatInRange(5.0f, 70.0f);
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
        return "GY_951.";
    }

    @Override
    public State getState() {
        return state;
    }
}

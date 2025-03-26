package HWSystem.Devices;

import HWSystem.Protocols.Protocol;
import HWSystem.Protocols.SPI;
import HWSystem.Protocols.UART;

public class GY_951 extends IMUSensor {

    public GY_951(Protocol protocol){
        if(!(protocol instanceof SPI || protocol instanceof UART)){
            System.err.println("GY_951 only supports SPI and UART protocols.");
            this.protocol = null;
            
        }
        else {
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
    public  float getAccel(){
        protocol.read();
        return 1.00f;
    }

    @Override
    public  float getRot(){
        protocol.read();
        return 0.50f;
    }

    @Override
    public void turnON(){
        System.out.println(this.getName() + ": Turning ON.");
        state = State.ON;
    }

    @Override
    public void turnOFF(){
        System.out.println(this.getName() + ": Turning OFF.");
        state = State.OFF;
    }
    
    @Override
    public String getName() {
        return "GY_951";
    }

    @Override
    public State getState() {
        return state;
    }
}

package HWSystem.Devices;

import HWSystem.Protocols.I2C;
import HWSystem.Protocols.Protocol;
import HWSystem.Protocols.SPI;

public class BME280 extends TempSensor {

    public BME280(Protocol protocol, int ID){
        if(!(protocol instanceof I2C || protocol instanceof SPI)){
            System.err.println("BME280 only supports I2C and SPI protocols");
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
    public float getTemp(){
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
        return "BME280.";
    }


    @Override
    public State getState() {
        return state;
    }
}

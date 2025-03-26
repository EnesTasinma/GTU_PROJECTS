package HWSystem.Devices;

import HWSystem.Protocols.I2C;
import HWSystem.Protocols.Protocol;
import HWSystem.Protocols.SPI;

public class BME280 extends TempSensor {

    public BME280(Protocol protocol){
        if(!(protocol instanceof I2C || protocol instanceof SPI)){
            System.err.println("BME280 only supports I2C and SPI protocols");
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
    public float getTemp(){
        protocol.read();
        return 24.00f;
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
        return "BME280";
    }


    @Override
    public State getState() {
        return state;
    }
}

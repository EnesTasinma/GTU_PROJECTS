package HWSystem.Devices;

import HWSystem.Protocols.OneWire;
import HWSystem.Protocols.Protocol;

public class DHT11 extends TempSensor {

    public DHT11(Protocol protocol){
        if(!(protocol instanceof OneWire)){
            System.err.println("DHT11 supports only OneWire protocol.");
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
        return "DHT11";
    }

    @Override
    public State getState() {
        return state;
    }
    
}

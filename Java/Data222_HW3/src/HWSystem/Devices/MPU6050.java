package HWSystem.Devices;

import HWSystem.Protocols.I2C;
import HWSystem.Protocols.Protocol;

public class MPU6050 extends IMUSensor {

    public MPU6050(Protocol protocol){
        if(!(protocol instanceof I2C)){
            System.err.println("MPU6050 only supports I2C protocol.");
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
        return "MPU6050";
    }

    @Override
    public State getState() {
        return this.state;
    }
}

package HWSystem.Devices;

import HWSystem.Protocols.I2C;
import HWSystem.Protocols.Protocol;

public class MPU6050 extends IMUSensor {

    public MPU6050(Protocol protocol, int ID){
        if(!(protocol instanceof I2C)){
            System.err.println("MPU6050 only supports I2C protocol.");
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
        return "MPU6050.";
    }

    @Override
    public State getState() {
        return this.state;
    }
}

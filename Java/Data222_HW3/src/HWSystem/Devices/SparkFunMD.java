package HWSystem.Devices;

import HWSystem.Protocols.Protocol;
import HWSystem.Protocols.SPI;


public class SparkFunMD extends MotorDriver{

    public SparkFunMD(Protocol protocol){
        if(!(protocol instanceof SPI)){
            System.err.println("SparkFunMD only supports SPI protocol.");
            this.protocol = null;
        }else{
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
        return "SparkFunMD";
    }

    @Override
    public State getState() {
        return state;
    }

    @Override
    public void setMotorSpeed(int Sp){
        if(protocol != null){
            System.out.println(this.getName() + ": Setting speed to " + Sp + ".");
        }
        else{
            System.err.println("Protocol is not set for " + getName());
        }
    }
}

package HWSystem.Devices;

import HWSystem.Protocols.Protocol;
import HWSystem.Protocols.SPI;
import HWSystem.Protocols.UART;

public class Wifi extends WirelessIO {

    public Wifi(Protocol protocol){
        if(!(protocol instanceof SPI || protocol instanceof UART)){
            System.err.println("Wifi only supports SPI and UART protocols.");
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
    public void sendData(String dt){
        System.out.println(this.getName() + " " + this.getDevType() + ": Sending \"" + dt + "\"");
    }

    @Override
    public String recvData(){
        return this.getName() +" " + this.getDevType() + ": Received \"Some Data\"";
    }

    @Override
    public void turnON(){
        System.out.println(this.getName() + ": Turning ON");
        state = State.ON;
    }

    @Override
    public void turnOFF(){
        System.out.println(this.getName() + " Turning OFF");
        state = State.OFF;
    }
    
    @Override
    public String getName() {
        return "Wifi";
    }

    @Override
    public State getState() {
        return state;
    }
}

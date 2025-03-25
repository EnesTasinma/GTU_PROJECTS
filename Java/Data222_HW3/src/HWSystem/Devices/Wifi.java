package HWSystem.Devices;

import HWSystem.Protocols.Protocol;
import HWSystem.Protocols.SPI;
import HWSystem.Protocols.UART;

public class Wifi extends WirelessIO {

    public Wifi(Protocol protocol, int ID){
        if(!(protocol instanceof SPI || protocol instanceof UART)){
            System.err.println("Wifi only supports SPI and UART protocols.");
            this.protocol = null;
        }else{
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
    public void sendData(String dt){
        protocol.write(dt);
        System.out.println(this.getName() + " Sending Data: " + dt);
    }

    @Override
    public String recvData(){
        protocol.read();
        return this.getName() + " Reciving Data: ";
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

        if (this.protocol != null) {
            protocol.write("TURN_OFF " + getName());
        } else {
            System.err.println("Protocol is not set for " + getName());
        }
    }
    
    @Override
    public String getName() {
        return "Wifi.";
    }

    @Override
    public State getState() {
        return state;
    }
}

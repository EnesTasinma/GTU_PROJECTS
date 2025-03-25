package HWSystem.Devices;

import HWSystem.Protocols.Protocol;
import HWSystem.Protocols.UART;

public class Bluetooth extends WirelessIO {

    public Bluetooth(Protocol protocol ,int ID){
        if(!(protocol instanceof UART)){
            System.err.println("Bluetooth only supports UART protocol.");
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
    public void sendData(String dt){
        protocol.write(dt);
        System.out.println(this.getName() + " Sending Data: " + dt);
    }

    @Override
    public String recvData(){
        protocol.read();
        return this.getName() + " Reciving Data. ";
    }

    @Override
    public void turnON(){
        System.out.println(this.getName() + " is turning on..!");
        state = State.ON;
    }

    @Override
    public void turnOFF(){
        System.out.println(this.getName() + " is turning off..!");
        state = State.OFF;
    }
    
    @Override
    public String getName() {
        return "Bluetooth.";
    }

    @Override
    public State getState() {
        return state;
    }
    
}

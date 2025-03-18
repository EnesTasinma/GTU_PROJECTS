package Data222_HW1.System.Devices;

import Data222_HW1.System.Protocols.UART;
import Data222_HW1.System.Protocols.Protocol;

public class Bluetooth extends WirelessIO {

    @Override
    public String toString() {
        return this.getName();
    }

    @Override
    public Protocol getProtocol(){
        return this.protocol;
    }

    public Bluetooth(Protocol protocol){
        if(!(protocol instanceof UART)){
            System.err.println("Bluetooth only supports UART protocol.");
            this.protocol = null;
        }
        else this.protocol = protocol;

        state = State.OFF;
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

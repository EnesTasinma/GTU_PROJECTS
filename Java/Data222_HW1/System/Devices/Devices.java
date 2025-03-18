package Data222_HW1.System.Devices;

import Data222_HW1.System.Protocols.Protocol;

public abstract class Devices {
    protected State state;
    protected Protocol protocol;

    public abstract Protocol getProtocol();

    public abstract void turnOFF();
    public abstract void turnON();
    public abstract String getName();
    public abstract String getDevType();
    public abstract State getState();

    public void setMotorSpeed(int Sp){
        System.err.println("Not supported yet.");
    }

    public String data2String(){
        System.err.println("Not supported yet.");
        return "";
    }

    public String getSensType(){
        System.err.println("Not supported yet.");
        return "";
    }

    public void sendData(String dt){
        System.err.println("Not supported yet.");
    }

    public String recvData(){
        System.err.println("Not supported yet.");
        return "";
    }

    public void printData(String Dt){
        System.err.println("Not supported yet.");
    }

    public float getAccel(){
        System.err.println("Not supported yet.");
        return 0.0f;
    }

    public float getRot(){
        System.err.println("Not supported yet.");
        return 0.0f;
    }

    public float getTemp(){
        System.err.println("Not supported yet.");
        return 0.0f;
    }


}


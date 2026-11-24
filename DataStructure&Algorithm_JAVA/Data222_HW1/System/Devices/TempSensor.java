package Data222_HW1.System.Devices;

public abstract class TempSensor extends Sensor {

    @Override
    public  String getSensType(){
        return "TempSensor ";
    }

    @Override
    public String data2String(){

        return String.format("Temperature: %.2f °C", getTemp());

    }

    public abstract float getTemp();

    public abstract void turnOFF();
    public abstract void turnON();
    public abstract String getName();
    public abstract State getState();
    
}

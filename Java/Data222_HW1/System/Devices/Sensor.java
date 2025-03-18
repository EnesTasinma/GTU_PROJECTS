package Data222_HW1.System.Devices;

public abstract class Sensor extends Devices {

    public static float getRandomFloatInRange(float min, float max) {
        return min + (float) Math.random() * (max - min);
    }

    @Override
    public String getDevType(){
        return getSensType() + "Sensor";
    }
    
    public abstract String getSensType();
    public abstract String data2String();

    public abstract void turnOFF();
    public abstract void turnON();
    public abstract String getName();
    public abstract State getState();
} 
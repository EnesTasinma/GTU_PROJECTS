package HWSystem;

import HWSystem.Devices.*;
import HWSystem.Protocols.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class HWSystem{

    private ArrayList<Protocol> Ports;
    private ArrayList<Device> Devices;
    private ArrayList<MotorDriver> MotDev;
    private ArrayList<TempSensor> TempSens;
    private ArrayList<IMUSensor> IMUSens;
    private ArrayList<WirelessIO> wireless;
    private ArrayList<Display> Disp;

    private int NumberOfSensors;
    private int NumberOfDisplay;
    private int NumberOfWirelessIO;
    private int NumberOfMotorDrivers;

    // Constructor
    public HWSystem() {

        //Initialize lists properly with a loop
        this.Ports = new ArrayList<>();
        this.Devices = new ArrayList<>();
        this.MotDev = new ArrayList<>();
        this.TempSens = new ArrayList<>();
        this.IMUSens = new ArrayList<>();
        this.wireless = new ArrayList<>();
        this.Disp = new ArrayList<>();

        this.readConfigFile("config1.txt");

        // Fill lists with null values up to expected size
        for (int i = 0; i < Ports.size(); i++) {
            Devices.add(null);
        }

    }

    // Method to read configuration file and assign values
public void readConfigFile(String filename) {
    try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
        // Step 1: Read the first line (port configurations)
        String portLine = br.readLine();
        if (portLine != null && portLine.startsWith("Port Configuration:")) {
            portLine = portLine.replace("Port Configuration:", "").trim();
        }

        // Step 2: Read device counts
        String sensorLine = br.readLine();
        String displayLine = br.readLine();
        String wirelessLine = br.readLine();
        String motorDriverLine = br.readLine();

        this.NumberOfSensors = Integer.parseInt(sensorLine.replaceAll("[^0-9]", "").trim());
        this.NumberOfDisplay = Integer.parseInt(displayLine.replaceAll("[^0-9]", "").trim());
        this.NumberOfWirelessIO = Integer.parseInt(wirelessLine.replaceAll("[^0-9]", "").trim());
        this.NumberOfMotorDrivers = Integer.parseInt(motorDriverLine.replaceAll("[^0-9]", "").trim());

        // Step 3: Dynamically initialize Ports based on the number of ports in the file
        Ports = new ArrayList<>();

        if (portLine != null) {
            String[] portArray = portLine.split("\\s*,\\s*"); // Split and remove spaces
            for (String port : portArray) {
                Ports.add(createProtocolInstance(port.trim()));  //  Dynamically adding ports
            }
        }

    } catch (IOException | NumberFormatException e) {
        System.out.println("Error reading config file: " + e.getMessage());
    }
}

    
    

    // Method to create protocol instances dynamically
    public Protocol createProtocolInstance(String protocolName) {
        switch (protocolName) {
            case "SPI":
                return new SPI();
            case "UART":
                return new UART();
            case "I2C":
                return new I2C();
            case "OneWire":
                return new OneWire();
            default:
                System.err.println("Unknown Port" + protocolName);
                return null;
        }
    }

    public void printConfig() {
        System.out.println("Ports: " + Ports);
        System.out.println("Devices: " + Devices);
        System.out.println("Number of Sensors: " + NumberOfSensors);
        System.out.println("Number of Displays: " + NumberOfDisplay);
        System.out.println("Number of Wireless IO: " + NumberOfWirelessIO);
        System.out.println("Number of Motor Drivers: " + NumberOfMotorDrivers);
    }

    public void turnON(int portID){
        if(portID < 0 || Ports.get(portID).isEmpty() == true || Devices.get(portID) == null){
            System.err.println("Invalid portID. Port  may be 'null', ID may be less than zero or This index is empty already!");
            return;
        }
        if(Devices.get(portID).getState() == State.ON){
            System.out.println("This device is alread turned ON!");
            return;
        }
        else Devices.get(portID).turnON();
    }

    public void turnOFF(int portID){
        if(portID < 0 || Devices.get(portID) == null || Ports.get(portID).isEmpty() == true){
            System.err.println("Invalid portID. Port  may be 'null', ID may be less than zero or This index is empty already!");
            return;
        }
        if(Devices.get(portID).getState() == State.OFF){
            System.out.println("This device is alread turned ON!");
            return;
        }
        else Devices.get(portID).turnOFF();
    }

    public void addDev(String devName, int portID, int devID) {
        if(portID > Ports.size() || portID < 0){
            System.err.println("Invalid portID!");
            return;
        }
        for(int i = 0; i < Ports.size(); i++){
            if(Devices.get(i) == null){
                continue;
            }
            if(Devices.get(i).getDevID() == devID){
                System.out.println("This Device Already Added!");
                return;
            }
        }

        MotorDriver dev1 = null;
        WirelessIO dev2 = null;
        Display dev3 = null;
        IMUSensor dev4 = null;
        TempSensor dev5 = null;

        String devType = "";

        
        switch (devName) {
            case "SparkFunMD":
                dev1 = new SparkFunMD(Ports.get(portID), devID);
                devType = "MotorDriver";
                break;

            case "PCA9685":
                dev1 = new PCA9685(Ports.get(portID), devID);
                devType = "MotorDriver";
                break;

            case "Bluetooth":
                dev2 = new Bluetooth(Ports.get(portID), devID);
                devType = "WirelessIO";
                break;

            case "Wifi":
                dev2 = new Wifi(Ports.get(portID), devID);
                devType = "WirelessIO";
                break;

            case "LCD":
                dev3 = new LCD(Ports.get(portID), devID);
                devType = "Display";
                break;

            case "OLED":
                dev3 = new OLED(Ports.get(portID), devID);
                devType = "Display";
                break;

            case "GY951":
                dev4 = new GY_951(Ports.get(portID), devID);
                devType = "IMUSensor";
                break;

            case "MPU6050":
                dev4 = new MPU6050(Ports.get(portID), devID);
                devType = "IMUSensor";
                break;

            case "BME280":
                dev5 = new BME280(Ports.get(portID), devID);
                devType = "TempSensor";
                break;

            case "DHT11":
                dev5 = new DHT11(Ports.get(portID), devID);
                devType = "TempSensor";
                break;

            default:
                System.err.println("Invalid Device Name!");
                break;
            }

            switch (devType) {
                case "WirelessIO":
                    if(Ports.get(portID).isEmpty() && this.NumberOfWirelessIO > 0 && dev2.getProtocol() != null){
                        Devices.set(portID, dev2);
                        Ports.get(portID).setEmpty(false);
                        wireless.add(dev2);
                        this.NumberOfWirelessIO--;
                    }
                    else{
                        System.err.println("Couldn't add device! Becaus it may port is not empty or you reached max device # or null port!");
                    }
                    break;

                case "MotorDriver":
                    if(Ports.get(portID).isEmpty() && this.NumberOfMotorDrivers > 0 && dev1.getProtocol() != null){
                        Devices.set(portID, dev1);
                        Ports.get(portID).setEmpty(false);
                        MotDev.add(dev1);
                        this.NumberOfMotorDrivers--;
                    }
                    else{
                        System.err.println("Couldn't add device! Becaus it may port is not empty or you reached max device # or null port!");
                    }
                    break;

                case "Display":
                    if(Ports.get(portID).isEmpty() && this.NumberOfDisplay > 0 && dev3.getProtocol() != null){
                        Devices.set(portID, dev3);
                        Ports.get(portID).setEmpty(false);
                        Disp.add(dev3);
                        this.NumberOfDisplay--;
                    }
                    else{
                        System.err.println("Couldn't add device! Becaus it may port is not empty or you reached max device # or null port!");
                    }
                    break;

                case "IMUSensor":
                    if(Ports.get(portID).isEmpty() && this.NumberOfSensors > 0 && dev4.getProtocol() != null){
                        Devices.set(portID, dev4);
                        Ports.get(portID).setEmpty(false);
                        IMUSens.add(dev4);
                        this.NumberOfSensors--;
                    }
                    else{
                        System.err.println("Couldn't add device! Becaus it may port is not empty or you reached max device # or null port!");
                    }
                    break;

                case "TempSensor":
                    if(Ports.get(portID).isEmpty() && this.NumberOfSensors > 0 && dev5.getProtocol() != null){
                        Devices.set(portID, dev5);
                        Ports.get(portID).setEmpty(false);
                        TempSens.add(dev5);
                        this.NumberOfSensors--;
                    }
                    else{
                        System.err.println("Couldn't add device! Becaus it may port is not empty or you reached max device # or null port!");
                    }
                    break; 

                default:
                    System.err.println("Invalid device type or portID or devID");
                    break;
                }
            }
    
    public void remDev(int portID){
        if(portID < 0 || Devices.get(portID) == null || Ports.get(portID).isEmpty() == true){
            System.err.println("Invalid portID. Port  may be 'null', ID may be less than zero or This index is empty already!");
            return;
        }

        if(Devices.get(portID).getState() == State.ON){
            System.out.println("You can't remove device while it's ON");
            return;
        }

        String temproryDev;
        temproryDev = Devices.get(portID).getDevType();
        int tempDevID = Devices.get(portID).getDevID();

        switch (temproryDev) {
            case "WirelessIO":
                    for(int i = 0; i < wireless.size(); i++){
                        if(wireless.get(i).getDevID() == tempDevID){
                            wireless.remove(i);
                            this.NumberOfWirelessIO++;
                            break;
                        }
                    }
                break;
            case "MotorDriver":
                    for(int i = 0; i < MotDev.size(); i++){
                        if(MotDev.get(i).getDevID() == tempDevID){
                            MotDev.remove(i);
                            this.NumberOfMotorDrivers++;
                            break;
                        }
                    }
                break;
            case "Display":
                    for(int i = 0; i < Disp.size(); i++){
                        if(Disp.get(i).getDevID() == tempDevID){
                            Disp.remove(i);
                            this.NumberOfDisplay++;
                            break;
                        }
                    }
                break;
            case "TempSensor Sensor":
                    for(int i = 0; i < TempSens.size(); i++){
                        if(TempSens.get(i).getDevID() == tempDevID){
                            TempSens.remove(i);
                            this.NumberOfSensors++;
                            break;
                        }
                    }
                break;
            case "IMUSensor Sensor":
                    for(int i = 0; i < IMUSens.size(); i++){
                            if(IMUSens.get(i).getDevID() == tempDevID){
                                IMUSens.remove(i);
                                this.NumberOfSensors++;
                                break;
                            }
                        }
                    break;

            default:
                System.err.println("Invalid device type or portID or devID");
                break;
        }

        Devices.set(portID, null);
        Ports.get(portID).setEmpty(true);
    }

    public void list(){
        System.out.println("List of Ports");
        for(int i = 0; i < Ports.size(); i++){
            System.out.print(i + " " + Ports.get(i).getProtocolName() + " " + Ports.get(i).isEmpty() + "   ");
            if(Devices.get(i) != null){
                System.out.println(Devices.get(i).getName() + " " + Devices.get(i).getDevType()+ " " + Devices.get(i).getDevID() + " " + Devices.get(i).getState());
            }
            else System.out.println();
        }
    }

    public void listDev(String DevTType){

        System.out.println("List of " + DevTType + "s");
        for(int i = 0; i < Ports.size();i++){
            if(Devices.get(i) == null) continue;
            if(Devices.get(i).getDevType().contains(DevTType)){
                System.out.print(Devices.get(i).getName() + " " + Devices.get(i).getDevID() + " " + i + " " + Devices.get(i).getProtocol() + "\n");
            }
        }
    }

    public void readSensor(int DevID){
        for(int i = 0; i < TempSens.size(); i++){
            if(TempSens.get(i) != null && TempSens.get(i).getDevID() == DevID){
                if(TempSens.get(i).getState() == State.OFF){
                    System.out.println("This device is off! Please turn it on to use!");
                    return;
                }
                System.out.println(TempSens.get(DevID).getName() + " " + TempSens.get(DevID).getDevType() + " " + TempSens.get(DevID).data2String());
                return;
            }
        }
        for(int i = 0; i < IMUSens.size(); i++){
            if(IMUSens.get(i) != null && IMUSens.get(i).getDevID() == DevID){
                if(IMUSens.get(i).getState() == State.OFF){
                    System.out.println("This device is off! Please turn it on to use!");
                    return;
                }
                System.out.println(IMUSens.get(DevID).getName() + " " + IMUSens.get(DevID).getDevType() + " " + IMUSens.get(DevID).data2String());
                return;
            }
        }

        System.err.println("Check your DevID! DevID cannot be found!");
        return;
    }

    public void printDisplay(int DevID, String str){
        if(DevID < 0 || DevID >= Disp.size()){
            System.out.println("Invalid ID!");
            return;
        }
        if(Disp.get(DevID).getState() == State.OFF){
            System.out.println("This device is off! Please turn it on to use!");
            return;
        }
        
        System.out.println(Disp.get(DevID).getName() + " " + Disp.get(DevID).getDevType());
        Disp.get(DevID).printData(str);
    }

    public void readWireless(int DevID){
        if(wireless.get(DevID).getState() == State.OFF){
            System.out.println("This device is off! Please turn it on to use!");
            return;
        }
        if(DevID < 0 || DevID > wireless.size()){
            System.out.println("Invalid ID!");
            return;
        }
        System.out.println(wireless.get(DevID).recvData());
    }

    public void writeWireless(int DevID, String str){
        if(wireless.get(DevID).getState() == State.OFF){
            System.out.println("This device is off! Please turn it on to use!");
            return;
        }
        if(DevID < 0 || DevID > wireless.size()){
            System.out.println("Invalid ID!");
            return;
        }
        wireless.get(DevID).sendData(str);
    }

    public void setMotorSpeed(int DevID, int sp){
        if(MotDev.get(DevID).getState() == State.OFF){
            System.out.println("This device is off! Please turn it on to use!");
            return;
        }
        if(DevID < 0 || DevID > MotDev.size()){
            System.out.println("Invalid ID!");
            return;
        }
        MotDev.get(DevID).setMotorSpeed(sp);
    }
}


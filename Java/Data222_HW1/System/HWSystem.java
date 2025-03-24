package Data222_HW1.System;

import Data222_HW1.System.Devices.*;
import Data222_HW1.System.Protocols.*;

import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class HWSystem{

    private ArrayList<Protocol> Ports;
    private ArrayList<Devices> Devices;
    private ArrayList<Devices> MotDev;
    private ArrayList<Devices> Sens;
    private ArrayList<Devices> wireless;
    private ArrayList<Devices> Disp;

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
        this.Sens = new ArrayList<>();
        this.wireless = new ArrayList<>();
        this.Disp = new ArrayList<>();

        this.readConfigFile("config.txt");

        // Fill lists with null values up to expected size
        for (int i = 0; i < Ports.size(); i++) {
            Devices.add(null);
        }

        for (int i = 0; i < NumberOfMotorDrivers; i++) {
            MotDev.add(null);
        }

        for (int i = 0; i < NumberOfSensors; i++) {
            Sens.add(null);
        }

        for (int i = 0; i < NumberOfWirelessIO; i++) {
            wireless.add(null);
        }

        for (int i = 0; i < NumberOfDisplay; i++) {
            Disp.add(null);
        }
    }

    // Method to read configuration file and assign values
    public void readConfigFile(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            // Step 1: Read the first line (port configurations)
            String portLine = br.readLine();
    
            // Step 2: Read device counts
            NumberOfSensors = Integer.parseInt(br.readLine().trim());
            NumberOfDisplay = Integer.parseInt(br.readLine().trim());
            NumberOfWirelessIO = Integer.parseInt(br.readLine().trim());
            NumberOfMotorDrivers = Integer.parseInt(br.readLine().trim());
    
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

    public boolean isOccupied(int PortID){
        return Ports.get(PortID).isEmpty();
    }

    public List<Devices> getDevices(){
        return Devices;
    }

    public void printConfig() {
        System.out.println("Ports: " + Ports);
        System.out.println("Devices: " + Devices);
        System.out.println("Number of Sensors: " + NumberOfSensors);
        System.out.println("Number of Displays: " + NumberOfDisplay);
        System.out.println("Number of Wireless IO: " + NumberOfWirelessIO);
        System.out.println("Number of Motor Drivers: " + NumberOfMotorDrivers);
    }

    public int getNumberOfSensor(){
        return NumberOfSensors;
    }

    public int getNumberOfDisplay(){
        return NumberOfDisplay;
    }

    public int getNumberOfWirelessIO(){
        return NumberOfWirelessIO;
    }

    public int getNumberOfMotorDriver(){
        return NumberOfMotorDrivers;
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
        
        Devices device;
        
        switch (devName) {
            case "Bluetooth":
                device = new Bluetooth(Ports.get(portID));
                break;
            case "BME280":
                device = new BME280(Ports.get(portID));
                break;
            case "DHT11":
                device = new DHT11(Ports.get(portID));
                break;
            case "GY951":
                device = new GY_951(Ports.get(portID));
                break;
            case "LCD":
                device = new LCD(Ports.get(portID));
                break;
            case "OLED":
                device = new OLED(Ports.get(portID));
                break;
            case "MPU6050":
                device = new MPU6050(Ports.get(portID));
                break;
            case "PCA9685":
                device = new PCA9685(Ports.get(portID));
                break;
            case "SparkFunMD":
                device = new SparkFunMD(Ports.get(portID));
                break;
            case "Wifi":
                device = new Wifi(Ports.get(portID));
                break;
            default:
                device = new Wifi(Ports.get(portID));
                break;
            }

            String devType;
            devType = device.getDevType();
            if(device.getProtocol() == null){
                System.err.println("Couldn't added Device!");
                return;
            }
            switch (devType) {
                case "WirelessIO":
                    if(Ports.get(portID) == null){
                        System.err.println("Invalid Port! This port is 'null'!");
                        return;
                    }
                    if(Ports.get(portID).isEmpty() && devID < getNumberOfWirelessIO()){
                        Devices.set(portID, device);
                        Ports.get(portID).setEmpty(false);
                        wireless.set(devID, device);
                    }
                    else{
                        System.err.println("Invalid Port! Check values you sent!");
                    }
                    break;
                case "MotorDriver":
                    if(Ports.get(portID) == null){
                        System.err.println("Invalid Port! This port is 'null'!");
                        return;
                    }
                    if(Ports.get(portID).isEmpty() && devID < getNumberOfMotorDriver()){
                        Devices.set(portID, device);
                        Ports.get(portID).setEmpty(false);
                        MotDev.set(devID, device);
                    }
                    else{
                        System.err.println("Invalid Port! Check values you sent!");
                    }
                    break;
                case "Display":
                    if(Ports.get(portID) == null){
                        System.err.println("Invalid Port! This port is 'null'!");
                        return;
                    }
                    if(Ports.get(portID).isEmpty() && devID < getNumberOfDisplay()){
                        Devices.set(portID, device);
                        Ports.get(portID).setEmpty(false);
                        Disp.set(devID, device);
                    }
                    else{
                        System.err.println("Invalid Port! Check values you sent!");
                    }
                    break;
                case "TempSensor Sensor":
                case "IMUSensor Sensor":
                    if(Ports.get(portID) == null){
                        System.err.println("Invalid Port! This port is 'null'!");
                        return;
                    }
                    if(Ports.get(portID).isEmpty() && devID < getNumberOfSensor()){
                        Devices.set(portID, device);
                        Ports.get(portID).setEmpty(false);
                        Sens.set(devID, device);
                    }
                    else{
                        System.err.println("Invalid Port! Check values you sent!");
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

        String temproryDev, tempDevName;
        temproryDev = Devices.get(portID).getDevType();
        tempDevName = Devices.get(portID).getName();

        switch (temproryDev) {
            case "WirelessIO":
                    for(int i = 0; i < wireless.size(); i++){
                        if(wireless.get(i).getName().equals(tempDevName)){
                            wireless.set(i, null);
                            break;
                        }
                    }
                break;
            case "MotorDriver":
                    for(int i = 0; i < MotDev.size(); i++){
                        if(MotDev.get(i).getName().equals(tempDevName)){
                            MotDev.set(i, null);
                            break;
                        }
                    }
                break;
            case "Display":
                    for(int i = 0; i < Disp.size(); i++){
                        if(Disp.get(i).getName().equals(tempDevName)){
                            Disp.set(i, null);
                            break;
                        }
                    }
                break;
            case "TempSensor Sensor":
            for(int i = 0; i < Sens.size(); i++){
                if(Sens.get(i).getName().equals(tempDevName)){
                    Sens.set(i, null);
                    break;
                }
            }
                break;
            case "IMUSensor Sensor":
                for(int i = 0; i < Sens.size(); i++){
                        if(Sens.get(i).getName().equals(tempDevName)){
                            Sens.set(i, null);
                            break;
                        }
                    }
                break; 
            default:
                System.err.println("Invalid device type or portID or devID");
                break;
        }
        Devices.set(portID, null);
        Ports.get(portID).setEmpty(false);
    }

    public void list(){
        System.out.println("List of Ports");
        for(int i = 0; i < Ports.size(); i++){
            System.out.print(i + " " + Ports.get(i).getProtocolName() + " " + Ports.get(i).isEmpty() + "   ");
            if(Devices.get(i) != null){
                System.out.println(Devices.get(i).getName() + " " + Devices.get(i).getDevType()+ " " + i + " " + Devices.get(i).getState());
            }
            else System.out.println();
        }
    }

    public void listDev(String DevTType){

        System.out.println("List of " + DevTType + "s");
        for(int i = 0; i < Ports.size();i++){
            if(Devices.get(i) == null) continue;
            if(Devices.get(i).getDevType().equals(DevTType)){
                switch (DevTType) {
                    case "WirelessIO":
                            for(int j = 0; j < wireless.size(); j++){
                                if(wireless.get(j) == null) continue;
                                if(wireless.get(j) == Ports.get(i)){
                                    System.out.println(wireless.get(j).getName() + " " + j + " " + i + " " + Ports.get(i).getProtocolName());
                                }
                            }
                        break;
                    case "MotorDriver":
                            for(int j = 0; j < MotDev.size(); j++){
                                if(MotDev.get(j) == null) continue;
                                if(MotDev.get(j) == Ports.get(i)){
                                    System.out.println(MotDev.get(j).getName() + " " + j + " " + i + " " + Ports.get(i).getProtocolName());
                                }
                            }
                        break;
                    case "Display":
                            for(int j = 0; j < Disp.size(); j++){
                                if(Disp.get(j) == null) continue;
                                if(Disp.get(j) == Ports.get(i)){
                                    System.out.println(Disp.get(j).getName() + " " + j + " " + i + " " + Ports.get(i).getProtocolName());
                                }
                            }
                        break;
                    case "TempSensor Sensor":
                    case "IMUSensor Sensor":
                        for(int j = 0; j < Sens.size(); j++){
                                if(Sens.get(j) == null) continue;
                                if(Sens.get(j) == Ports.get(i)){
                                    System.out.println(Sens.get(j).getName() + " " + j + " " + i + " " + Ports.get(i).getProtocolName());
                                }
                            }
                        break; 
                    default:
                        System.err.println("Invalid device type or portID or devID");
                        break;
                }
            }
        }
    }

    public void readSensor(int DevID){
        if(Sens.get(DevID).getState() == State.OFF){
            System.out.println("This device is off! Please turn it on to use!");
            return;
        }
        if(DevID < 0 || DevID > Sens.size()){
            System.out.println("Invalid ID!");
            return;
        }
        System.out.println(Sens.get(DevID).getName() + " " + Sens.get(DevID).getDevType() + " " + Sens.get(DevID).data2String());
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


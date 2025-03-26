package HWSystem;

import HWSystem.Devices.*;
import HWSystem.Protocols.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Scanner;
import java.util.Stack;

public class HWSystem{

    private ArrayList<Protocol> Ports;
    private ArrayList<Device> Devices;
    private ArrayList<MotorDriver> MotDev;
    private ArrayList<Sensor> Sens;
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
        this.Sens = new ArrayList<>();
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
        try {
            Scanner scanner = new Scanner(new File(filename));

            // Step 1: Read the first line (port configurations)
            String portLine = null;
            if (scanner.hasNextLine()) {
                portLine = scanner.nextLine();
                if (portLine.startsWith("Port Configuration:")) {
                    portLine = portLine.replace("Port Configuration:", "").trim();
                }
            }

            // Step 2: Read device counts
            String sensorLine = scanner.hasNextLine() ? scanner.nextLine() : "";
            String displayLine = scanner.hasNextLine() ? scanner.nextLine() : "";
            String wirelessLine = scanner.hasNextLine() ? scanner.nextLine() : "";
            String motorDriverLine = scanner.hasNextLine() ? scanner.nextLine() : "";

            this.NumberOfSensors = Integer.parseInt(sensorLine.replaceAll("[^0-9]", "").trim());
            this.NumberOfDisplay = Integer.parseInt(displayLine.replaceAll("[^0-9]", "").trim());
            this.NumberOfWirelessIO = Integer.parseInt(wirelessLine.replaceAll("[^0-9]", "").trim());
            this.NumberOfMotorDrivers = Integer.parseInt(motorDriverLine.replaceAll("[^0-9]", "").trim());

            LinkedList<String> portList = new LinkedList<>();
            if (portLine != null && !portLine.isEmpty()) {
                String[] portArray = portLine.split("\\s*,\\s*");
                for (String port : portArray) {
                    portList.add(port.trim());
                }
            }

            // Step 3: Initialize Ports
            Ports = new ArrayList<>();
            while (!portList.isEmpty()) {
                String portType = portList.poll(); // retrieves and removes the head
                Ports.add(createProtocolInstance(portType));
            }

            scanner.close();
        

            Iterator<Protocol> iterator = Ports.iterator();
            int index = 0;

            while (iterator.hasNext()) {
                Protocol protocol = iterator.next();
                String protocolName = protocol.getProtocolName();

                String fileName;
                
                fileName = protocolName + "_" + index + ".log";

                File logFile = new File(fileName);
                try {
                    logFile.createNewFile();

                    FileWriter writer = new FileWriter(logFile);
                    writer.write("Port Opened.\n");
                    writer.close();
                } catch (IOException e) {
                    System.out.println(fileName + " cannot be created: " + e.getMessage());
                }

                index++;
            }

            

        } catch (FileNotFoundException e) {
            System.err.println("Config file not found: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Invalid number format in config file: " + e.getMessage());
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

    public void PortFileAction(int portIndex, String operation) {
        if (portIndex < 0 || portIndex >= Ports.size()) {
            System.err.println("Error: Invalid port index " + portIndex);
            return;
        }
    
        String protocolLabel = Ports.get(portIndex).getProtocolName();
        String fileName = protocolLabel + "_" + portIndex + ".log";
        File file = new File(fileName);
    
        Stack<String> actionStack = new Stack<>();
        actionStack.push(operation);
    
        if (file.exists()) {
            try (Scanner reader = new Scanner(file)) {
                while (reader.hasNextLine()) {
                    actionStack.push(reader.nextLine());
                }
            } catch (IOException ex) {
                System.err.println("Error reading log file: " + ex.getMessage());
                return;
            }
        }
    
        try (FileWriter output = new FileWriter(file)) {
            Iterator<String> itr = actionStack.iterator();
            while (itr.hasNext()) {
                output.write(itr.next() + "\n");
            }
        } catch (IOException ex) {
            System.err.println("Error writing to log file: " + ex.getMessage());
        }
    }
    
    
    

    public int getPortIndex(Protocol target) {
        Iterator<Protocol> iterator = Ports.iterator();
        int index = 0;
    
        while (iterator.hasNext()) {
            Protocol current = iterator.next();
            if (current == target) { // referans karşılaştırması
                return index;
            }
            index++;
        }
    
        return -1; // Bulunamadıysa
    }

    public void printConfig() {
        System.out.println("Ports: " + this.Ports);
        System.out.println("Devices: " + this.Devices);
        System.out.println("Number of Sensors: " + this.NumberOfSensors);
        System.out.println("Number of Displays: " + this.NumberOfDisplay);
        System.out.println("Number of Wireless IO: " + this.NumberOfWirelessIO);
        System.out.println("Number of Motor Drivers: " + this.NumberOfMotorDrivers);
    }

    public void turnON(int portID){
        if(portID < 0 || Ports.get(portID).isEmpty() == true || Devices.get(portID) == null || portID >= Ports.size()){
            System.err.println("Invalid portID. Port  may be 'null', ID may be less than zero or This index is empty already!");
            return;
        }
        if(Devices.get(portID).getState() == State.ON){
            System.err.println("This device is alread turned ON!");
            return;
        }
        else{
            Devices.get(portID).turnON();
            PortFileAction(portID, "Writing \"" + "turnON\".");
        }
    }

    public void turnOFF(int portID){
        if(portID < 0 || Devices.get(portID) == null || Ports.get(portID).isEmpty() == true || portID >= Ports.size()){
            System.err.println("Invalid portID. Port  may be 'null', ID may be less than zero or This index is empty already!");
            return;
        }
        if(Devices.get(portID).getState() == State.OFF){
            System.err.println("This device is alread turned ON!");
            return;
        }
        else {
            Devices.get(portID).turnOFF();
            PortFileAction(portID, "Writing \"" + "turnOFF\".");
        }
    }

    public void addDev(String devName, int portID, int devID) {
        if(portID >= Ports.size() || portID < 0){
            System.err.println("Invalid portID!");
            return;
        }
        if(devID < 0){
            System.err.println("Invalid devID!");
            return;
        }

        MotorDriver dev1 = null;
        WirelessIO dev2 = null;
        Display dev3 = null;
        Sensor dev4 = null;

        String devType = "";

        
        switch (devName) {
            case "SparkFunMD":
                dev1 = new SparkFunMD(Ports.get(portID));
                devType = "MotorDriver";
                break;

            case "PCA9685":
                dev1 = new PCA9685(Ports.get(portID));
                devType = "MotorDriver";
                break;

            case "Bluetooth":
                dev2 = new Bluetooth(Ports.get(portID));
                devType = "WirelessIO";
                break;

            case "Wifi":
                dev2 = new Wifi(Ports.get(portID));
                devType = "WirelessIO";
                break;

            case "LCD":
                dev3 = new LCD(Ports.get(portID));
                devType = "Display";
                break;

            case "OLED":
                dev3 = new OLED(Ports.get(portID));
                devType = "Display";
                break;

            case "GY951":
                dev4 = new GY_951(Ports.get(portID));
                devType = "Sensor";
                break;

            case "MPU6050":
                dev4 = new MPU6050(Ports.get(portID));
                devType = "Sensor";
                break;

            case "BME280":
                dev4 = new BME280(Ports.get(portID));
                devType = "Sensor";
                break;

            case "DHT11":
                dev4 = new DHT11(Ports.get(portID));
                devType = "Sensor";
                break;

            default:
                System.err.println("Invalid Device Name!");
                break;
            }

        switch (devType) {
            case "WirelessIO":
                if(Ports.get(portID).isEmpty() && dev2.getProtocol() != null && this.NumberOfWirelessIO > 0){
                    {
                        if(devID == wireless.size()) wireless.add(dev2);
                        else if(devID < wireless.size() && wireless.get(devID) == null) wireless.set(devID, dev2);
                        else{
                            System.err.println("Couldn't add device!");
                            return;
                        }
                    }
                    Devices.set(portID, dev2);
                    Ports.get(portID).setEmpty(false);
                    this.NumberOfWirelessIO--;
                    System.out.println("Device added.");
                }
                else{
                    System.err.println("Couldn't add device! Because it may port is not empty or you reached max device # or Invalid devID");
                }
                break;

            case "MotorDriver":
                if(Ports.get(portID).isEmpty() && this.NumberOfMotorDrivers > 0 && dev1.getProtocol() != null){
                    {
                        if(devID == MotDev.size()) MotDev.add(dev1);
                        else if(devID < MotDev.size() && MotDev.get(devID) == null) MotDev.set(devID, dev1);
                        else{
                            System.err.println("Couldn't add device!");
                            return;
                        }
                    }
                    Devices.set(portID, dev1);
                    Ports.get(portID).setEmpty(false);
                    this.NumberOfMotorDrivers--;
                    System.out.println("Device added.");
                }
                else{
                    System.err.println("Couldn't add device! Because it may port is not empty or you reached max device # or Invalid devID");
                }
                break;

            case "Display":
                if(Ports.get(portID).isEmpty() && this.NumberOfDisplay > 0 && devID == Disp.size() && dev3.getProtocol() != null){
                    {
                        if(devID == Disp.size()) Disp.add(dev3);
                        else if(devID < Disp.size() && Disp.get(devID) == null) Disp.set(devID, dev3);
                        else{
                            System.err.println("Couldn't add device!");
                            return;
                        }
                    }
                    Devices.set(portID, dev3);
                    Ports.get(portID).setEmpty(false);
                    this.NumberOfDisplay--;
                    System.out.println("Device added.");
                }
                else{
                    System.err.println("Couldn't add device! Because it may port is not empty or you reached max device # or Invalid devID");
                }
                break;

            case "Sensor":
                    if(Ports.get(portID).isEmpty() && this.NumberOfSensors > 0 && dev4.getProtocol() != null){
                    {
                        if(devID == Sens.size()) Sens.add(dev4);
                        else if(devID < Sens.size() && Sens.get(devID) == null) Sens.set(devID, dev4);
                        else{
                            System.err.println("Couldn't add device!");
                            return;
                        }
                    }
                    Devices.set(portID, dev4);
                    Ports.get(portID).setEmpty(false);
                    this.NumberOfSensors--;
                    System.out.println("Device added.");
                }
                else{
                    System.err.println("Couldn't add device! Because it may port is not empty or you reached max device # or Invalid devID");
                }
                break;
            default:
                System.err.println("Invalid device type or portID or devID");
                break;
            }
    }
    
    public void remDev(int portID){
        if(portID < 0 || Devices.get(portID) == null || Ports.get(portID).isEmpty() == true || portID >= Ports.size()){
            System.err.println("Invalid portID. Port  may be 'null', ID may be less than zero or This index is empty already!");
            return;
        }

        if(Devices.get(portID).getState() == State.ON){
            System.err.println("You can't remove device while it's ON");
            return;
        }

        String temproryDev;
        temproryDev = Devices.get(portID).getDevType();

        switch (temproryDev) {
            case "WirelessIO":
                    ListIterator<WirelessIO> iterator = wireless.listIterator();
                    int index = 0;

                    while (iterator.hasNext()) {
                        WirelessIO current = iterator.next();

                        if (current == null) {
                            index++;
                            continue;
                        }

                        if (current == Devices.get(portID)) {
                            wireless.set(index, null); // index ile erişip null yapıyoruz
                            this.NumberOfWirelessIO++;
                            System.out.println("Device removed.");
                            break;
                        }

                        index++;
                    }
                break;
            case "MotorDriver":
                    ListIterator<MotorDriver> iterator1 = MotDev.listIterator();
                    index = 0;
                    
                    while (iterator1.hasNext()) {
                        MotorDriver current = iterator1.next();
                    
                        if (current == null) {
                            index++;
                            continue;
                        }
                    
                        if (current == Devices.get(portID)) {
                            MotDev.set(index, null);
                            this.NumberOfMotorDrivers++;
                            System.out.println("Device removed.");
                            break;
                        }
                    
                        index++;
                    }
            
                break;
            case "Display":
                    ListIterator<Display> iterator2 = Disp.listIterator();
                    index = 0;
                    
                    while (iterator2.hasNext()) {
                        Display current = iterator2.next();
                    
                        if (current == null) {
                            index++;
                            continue;
                        }
                    
                        if (current == Devices.get(portID)) {
                            Disp.set(index, null);
                            this.NumberOfDisplay++;
                            System.out.println("Device removed.");
                            break;
                        }
                    
                        index++;
                    }
            
                break;
            case "TempSensor Sensor":
            case "IMUSensor Sensor":
                    ListIterator<Sensor> iterator3 = Sens.listIterator();
                    index = 0;
                    
                    while (iterator3.hasNext()) {
                        Sensor current = iterator3.next();
                    
                        if (current == null) {
                            index++;
                            continue;
                        }
                    
                        if (current == Devices.get(portID)) {
                            Sens.set(index, null);
                            this.NumberOfSensors++;
                            System.out.println("Device removed.");
                            break;
                        }
                    
                        index++;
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
        System.out.println("list of ports:");
        ListIterator<Protocol> portIterator = Ports.listIterator();
        int i = 0;

        while (portIterator.hasNext()) {
            Protocol currentPort = portIterator.next();
            System.out.print(i + " " + currentPort.getProtocolName() + " ");

            if (currentPort.isEmpty()) {
                System.out.print("empty ");
            } else {
                System.out.print("occupied ");
            }

            if (Devices.get(i) != null) {
                String tempDevTypeString = Devices.get(i).getDevType();

                switch (tempDevTypeString) {

                    case "WirelessIO": {
                        ListIterator<WirelessIO> wirelessIterator = wireless.listIterator();
                        int j = 0;
                        while (wirelessIterator.hasNext()) {
                            WirelessIO w = wirelessIterator.next();
                            if (w == null) {
                                j++;
                                continue;
                            }
                            if (w == Devices.get(i)) {
                                System.out.println(w.getName() + " " + w.getDevType() + " " + j + " " + w.getState());
                                break;
                            }
                            j++;
                        }
                        break;
                    }

                    case "MotorDriver": {
                        ListIterator<MotorDriver> motorIterator = MotDev.listIterator();
                        int j = 0;
                        while (motorIterator.hasNext()) {
                            MotorDriver m = motorIterator.next();
                            if (m == null) {
                                j++;
                                continue;
                            }
                            if (m == Devices.get(i)) {
                                System.out.println(m.getName() + " " + m.getDevType() + " " + j + " " + m.getState());
                                break;
                            }
                            j++;
                        }
                        break;
                    }

                    case "Display": {
                        ListIterator<Display> dispIterator = Disp.listIterator();
                        int j = 0;
                        while (dispIterator.hasNext()) {
                            Display d = dispIterator.next();
                            if (d == null) {
                                j++;
                                continue;
                            }
                            if (d == Devices.get(i)) {
                                System.out.println(d.getName() + " " + d.getDevType() + " " + j + " " + d.getState());
                                break;
                            }
                            j++;
                        }
                        break;
                    }

                    case "TempSensor Sensor":
                    case "IMUSensor Sensor": {
                        ListIterator<Sensor> sensorIterator = Sens.listIterator();
                        int j = 0;
                        while (sensorIterator.hasNext()) {
                            Sensor s = sensorIterator.next();
                            if (s == null) {
                                j++;
                                continue;
                            }
                            if (s == Devices.get(i)) {
                                System.out.println(s.getName() + " " + s.getDevType() + " " + j + " " + s.getState());
                                break;
                            }
                            j++;
                        }
                        break;
                    }

                    default:
                        System.err.println("Wrong devType!");
                        break;
                }
            } else {
                System.out.println();
            }

            i++;
        }
    }


    public void listDev(String DevTType){

        System.out.println("list of " + DevTType + "s:");
        ListIterator<Protocol> portIterator = Ports.listIterator();
        int i = 0;

        while (portIterator.hasNext()) {
            portIterator.next(); // sadece ilerlemek için, port kendisi bu kodda kullanılmıyor

            if (Devices.get(i) == null) {
                i++;
                continue;
            }

            if (Devices.get(i).getDevType().contains(DevTType)) {

                if (DevTType.contains("WirelessIO")) {
                    ListIterator<WirelessIO> wirelessIterator = wireless.listIterator();
                    int j = 0;
                    while (wirelessIterator.hasNext()) {
                        WirelessIO w = wirelessIterator.next();
                        if (w == null) {
                            j++;
                            continue;
                        }
                        if (Devices.get(i) == w) {
                            System.out.println(w.getName() + " " + j + " " + i + " " + w.getProtocol());
                            break;
                        }
                        j++;
                    }

                } else if (DevTType.contains("MotorDriver")) {
                    ListIterator<MotorDriver> motIterator = MotDev.listIterator();
                    int j = 0;
                    while (motIterator.hasNext()) {
                        MotorDriver m = motIterator.next();
                        if (m == null) {
                            j++;
                            continue;
                        }
                        if (Devices.get(i) == m) {
                            System.out.println(m.getName() + " " + j + " " + i + " " + m.getProtocol());
                            break;
                        }
                        j++;
                    }

                } else if (DevTType.contains("Display")) {
                    ListIterator<Display> dispIterator = Disp.listIterator();
                    int j = 0;
                    while (dispIterator.hasNext()) {
                        Display d = dispIterator.next();
                        if (d == null) {
                            j++;
                            continue;
                        }
                        if (Devices.get(i) == d) {
                            System.out.println(d.getName() + " " + j + " " + i + " " + d.getProtocol());
                            break;
                        }
                        j++;
                    }

                } else if (DevTType.contains("Sensor")) {
                    ListIterator<Sensor> sensIterator = Sens.listIterator();
                    int j = 0;
                    while (sensIterator.hasNext()) {
                        Sensor s = sensIterator.next();
                        if (s == null) {
                            j++;
                            continue;
                        }
                        if (Devices.get(i) == s) {
                            System.out.println(s.getName() + " " + j + " " + i + " " + s.getProtocol());
                            break;
                        }
                        j++;
                    }

                } else {
                    System.err.println("Invalid Device Type please check your type!");
                    return;
                }
            }

            i++;
        }

    }

    public void readSensor(int DevID){
        if(DevID < 0 || DevID >= Sens.size()){
            System.err.println("Invalid DevID! Check it! DevID must be > 0 and < size!");
            return;
        }
        
        if(Sens.get(DevID) == null){
            System.err.println("This DevID index does not have a device!");
            return;
        }else if(Disp.get(DevID).getState() == State.ON){
            System.out.println(Sens.get(DevID).getName() + " " + Sens.get(DevID).getDevType() + ": " + Sens.get(DevID).data2String());
            Protocol tempProtocol = Sens.get(DevID).getProtocol();
            int tempIndex = getPortIndex(tempProtocol);
            PortFileAction(tempIndex, "Reading.");
        }
        else{
            System.err.println("This device is off! Turn it on to use!");
        }
    }

    public void printDisplay(int DevID, String str){
        if(DevID < 0 || DevID >= Disp.size()){
            System.err.println("Invalid ID!");
            return;
        }
        if(Disp.get(DevID).getState() == State.OFF){
            System.err.println("This device is off! Please turn it on to use!");
            return;
        }
        if(Disp.get(DevID) == null){
            System.err.println("This DevID index does not have a device!");
            return;
        }
        
        Disp.get(DevID).printData(str);
        Protocol temProtocol = Disp.get(DevID).getProtocol();
        int tempIndex = getPortIndex(temProtocol);
        PortFileAction(tempIndex, "Writing \"" + str + "\".");
    }

    public void readWireless(int DevID){
        if(DevID < 0 || DevID >= wireless.size() || wireless.get(DevID) == null){
            System.err.println("Invalid ID!");
            return;
        }
        if(wireless.get(DevID).getState() == State.OFF){
            System.err.println("This device is off! Please turn it on to use!");
            return;
        }
        
        System.out.println(wireless.get(DevID).recvData());
        Protocol temProtocol = wireless.get(DevID).getProtocol();
        int tempIndex = getPortIndex(temProtocol);
        PortFileAction(tempIndex, "Reading.");
    }

    public void writeWireless(int DevID, String str){
        if(DevID < 0 || DevID >= wireless.size() || wireless.get(DevID) == null){
            System.err.println("Invalid ID!");
            return;
        }
        if(wireless.get(DevID).getState() == State.OFF){
            System.err.println("This device is off! Please turn it on to use!");
            return;
        }
        
        wireless.get(DevID).sendData(str);
        Protocol temProtocol = wireless.get(DevID).getProtocol();
        int tempIndex = getPortIndex(temProtocol);
        PortFileAction(tempIndex, "Writing \"" + str + "\".");
    }

    public void setMotorSpeed(int DevID, int sp){
        if(DevID < 0 || DevID >= MotDev.size() || MotDev.get(DevID) == null){
            System.err.println("Invalid ID!");
            return;
        }
        if(MotDev.get(DevID).getState() == State.OFF){
            System.err.println("This device is off! Please turn it on to use!");
            return;
        }
        
        MotDev.get(DevID).setMotorSpeed(sp);
        Protocol temProtocol = MotDev.get(DevID).getProtocol();
        int tempIndex = getPortIndex(temProtocol);
        PortFileAction(tempIndex, "Writing \"" + sp + "\".");
    }
}


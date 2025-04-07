package HWSystem;

import HWSystem.Devices.*;
import HWSystem.Protocols.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

/**
 * HWSystem class represents the central controller that manages ports and devices.
 * It allows configuration, adding/removing devices, and communicating with them.
 */
public class HWSystem {

    /** List of communication ports (I2C, SPI, UART, OneWire). */
    private ArrayList<Protocol> Ports;

    /** List of all connected devices. */
    private ArrayList<Device> Devices;
 
    /** List of motor driver devices. */
    private ArrayList<MotorDriver> MotDev;
 
    /** List of sensor devices. */
    private ArrayList<Sensor> Sens;
 
    /** List of wireless I/O devices. */
    private ArrayList<WirelessIO> wireless;
 
    /** List of display devices. */
    private ArrayList<Display> Disp;
 
    /** Number of sensor devices allowed. */
    private int NumberOfSensors;
 
    /** Number of display devices allowed. */
    private int NumberOfDisplay;
 
    /** Number of wireless I/O devices allowed. */
    private int NumberOfWirelessIO;
 
    /** Number of motor drivers allowed. */
    private int NumberOfMotorDrivers;

    
    /**
     * Default constructor for the HWSystem.
     */
    public HWSystem() {
    }

    /**
     * Reads a configuration file and sets up ports and device limits accordingly.
     *
     * @param filename  the path to the configuration file
     * @param Directory the directory for storing log files
     */
    public void readConfigFile(String filename, String Directory) {

        //Initialize lists properly with a loop
        this.Ports = new ArrayList<>();
        this.Devices = new ArrayList<>();
        this.MotDev = new ArrayList<>();
        this.Sens = new ArrayList<>();
        this.wireless = new ArrayList<>();
        this.Disp = new ArrayList<>();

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
                List<String> tempList = Arrays.asList(portArray);
                Iterator<String> iterator = tempList.iterator();
                while (iterator.hasNext()) {
                    String port = iterator.next();
                    portList.add(port.trim());
                }
            }
            
            int counter = 0;
            // Step 3: Initialize Ports
            Ports = new ArrayList<>();
            while (!portList.isEmpty()) {
                String portType = portList.poll(); // retrieves and removes the head
                Ports.add(createProtocolInstance(portType, counter, Directory));
                counter++;
            }

            Iterator<Protocol> portIterator = Ports.iterator();
            while (portIterator.hasNext()) {
                portIterator.next(); // sadece ilerlemek için
                Devices.add(null);
            }

            scanner.close();

            

        } catch (FileNotFoundException e) {
            System.err.println("Config file not found: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Invalid number format in config file: " + e.getMessage());
        }
    }

    /**
     * Creates and returns an instance of the corresponding protocol.
     *
     * @param protocolName the name of the protocol
     * @param CtNum        the port number
     * @param Dir          the directory for logs
     * @return the protocol instance
     */
    public Protocol createProtocolInstance(String protocolName, int CtNum, String Dir) {
        switch (protocolName) {
            case "SPI":
                return new SPI(CtNum, Dir);
            case "UART":
                return new UART(CtNum, Dir);
            case "I2C":
                return new I2C(CtNum, Dir);
            case "OneWire":
                return new OneWire(CtNum, Dir);
            default:
                System.err.println("Unknown Port" + protocolName);
                return null;
        }
    }

    /**
     * Turns on the device at the given port if it's valid and off.
     *
     * @param portID ID of the port
     */
    public void turnON(int portID) {
        if (portID < 0 || Ports.get(portID).isEmpty() == true || Devices.get(portID) == null || portID >= Ports.size()) {
            System.err.println("Invalid portID. Port  may be 'null', ID may be less than zero or This index is empty already!");
            return;
        }
        if (Devices.get(portID).getState() == State.ON) {
            System.err.println("This device is alread turned ON!");
            return;
        } else {
            Devices.get(portID).turnON();
            Ports.get(portID).write("turnON");
        }
    }

    /**
     * Turns off the device at the given port if it's valid and on.
     *
     * @param portID ID of the port
     */
    public void turnOFF(int portID) {
        if (portID < 0 || Devices.get(portID) == null || Ports.get(portID).isEmpty() == true || portID >= Ports.size()) {
            System.err.println("Invalid portID. Port  may be 'null', ID may be less than zero or This index is empty already!");
            return;
        }
        if (Devices.get(portID).getState() == State.OFF) {
            System.err.println("This device is alread turned ON!");
            return;
        } else {
            Devices.get(portID).turnOFF();
            Ports.get(portID).write("turnOFF");
        }
    }

    /**
     * Adds a new device to a given port and updates the related lists.
     *
     * @param devName name/type of the device
     * @param portID  port index where device will be added
     * @param devID   device ID for referencing
     */
    public void addDev(String devName, int portID, int devID) {
        if (portID >= Ports.size() || portID < 0) {
            System.err.println("Invalid portID!");
            return;
        }
        if (devID < 0) {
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
                dev1.setPortID(portID);
                devType = "MotorDriver";
                break;

            case "PCA9685":
                dev1 = new PCA9685(Ports.get(portID));
                dev1.setPortID(portID);
                devType = "MotorDriver";
                break;

            case "Bluetooth":
                dev2 = new Bluetooth(Ports.get(portID));
                dev2.setPortID(portID);
                devType = "WirelessIO";
                break;

            case "Wifi":
                dev2 = new Wifi(Ports.get(portID));
                dev2.setPortID(portID);
                devType = "WirelessIO";
                break;

            case "LCD":
                dev3 = new LCD(Ports.get(portID));
                dev3.setPortID(portID);
                devType = "Display";
                break;

            case "OLED":
                dev3 = new OLED(Ports.get(portID));
                dev3.setPortID(portID);
                devType = "Display";
                break;

            case "GY951":
                dev4 = new GY_951(Ports.get(portID));
                dev4.setPortID(portID);
                devType = "Sensor";
                break;

            case "MPU6050":
                dev4 = new MPU6050(Ports.get(portID));
                dev4.setPortID(portID);
                devType = "Sensor";
                break;

            case "BME280":
                dev4 = new BME280(Ports.get(portID));
                dev4.setPortID(portID);
                devType = "Sensor";
                break;

            case "DHT11":
                dev4 = new DHT11(Ports.get(portID));
                dev4.setPortID(portID);
                devType = "Sensor";
                break;

            default:
                System.err.println("Invalid Device Name!");
                return;
        }

        switch (devType) {
            case "WirelessIO":
                if (Ports.get(portID).isEmpty() && dev2.getProtocol() != null && this.NumberOfWirelessIO > 0) {
                    {
                        if (devID == wireless.size()) {
                            wireless.add(dev2);
                            dev2.setDevID(devID);
                        } else if (devID < wireless.size() && wireless.get(devID) == null) {
                            wireless.set(devID, dev2);
                            dev2.setDevID(devID);
                        } else {
                            System.err.println("Couldn't add device! Check your DevID");
                            return;
                        }
                    }
                    Devices.set(portID, dev2);
                    Ports.get(portID).setEmpty(false);
                    this.NumberOfWirelessIO--;
                    System.out.println("Device added.");
                } else {
                    System.err.println("Couldn't add device! Because it may port is not empty or you reached max device # or Invalid devID or you tried to add Device that it's protocol is null");
                }
                break;

            case "MotorDriver":
                if (Ports.get(portID).isEmpty() && this.NumberOfMotorDrivers > 0 && dev1.getProtocol() != null) {
                    {
                        if (devID == MotDev.size()) {
                            MotDev.add(dev1);
                            dev1.setDevID(devID);
                        } else if (devID < MotDev.size() && MotDev.get(devID) == null) {
                            MotDev.set(devID, dev1);
                            dev1.setDevID(devID);
                        } else {
                            System.err.println("Couldn't add device! Check your DevID");
                            return;
                        }
                    }
                    Devices.set(portID, dev1);
                    Ports.get(portID).setEmpty(false);
                    this.NumberOfMotorDrivers--;
                    System.out.println("Device added.");
                } else {
                    System.err.println("Couldn't add device! Because it may port is not empty or you reached max device # or Invalid devID or you tried to add Device that it's protocol is null");
                }
                break;

            case "Display":
                if (Ports.get(portID).isEmpty() && this.NumberOfDisplay > 0 && dev3.getProtocol() != null) {
                    {
                        if (devID == Disp.size()) {
                            Disp.add(dev3);
                            dev3.setDevID(devID);
                        } else if (devID < Disp.size() && Disp.get(devID) == null) {
                            Disp.set(devID, dev3);
                            dev3.setDevID(devID);
                        } else {
                            System.err.println("Couldn't add device! Check your DevID");
                            return;
                        }
                    }
                    Devices.set(portID, dev3);
                    Ports.get(portID).setEmpty(false);
                    this.NumberOfDisplay--;
                    System.out.println("Device added.");
                } else {
                    System.err.println("Couldn't add device! Because it may port is not empty or you reached max device # or Invalid devID or you tried to add Device that it's protocol is null");
                }
                break;

            case "Sensor":
                if (Ports.get(portID).isEmpty() && this.NumberOfSensors > 0 && dev4.getProtocol() != null) {
                    {
                        if (devID == Sens.size()) {
                            Sens.add(dev4);
                            dev4.setDevID(devID);
                        } else if (devID < Sens.size() && Sens.get(devID) == null) {
                            Sens.set(devID, dev4);
                            dev4.setDevID(devID);
                        } else {
                            System.err.println("Couldn't add device! Check your DevID");
                            return;
                        }
                    }
                    Devices.set(portID, dev4);
                    Ports.get(portID).setEmpty(false);
                    this.NumberOfSensors--;
                    System.out.println("Device added.");
                } else {
                    System.err.println("Couldn't add device! Because it may port is not empty or you reached max device # or Invalid devID or you tried to add Device that it's protocol is null");
                }
                break;
            default:
                System.err.println("Invalid device type or portID or devID");
                break;
        }
    }

    /**
     * Removes a device from a given port if it's valid and turned off.
     *
     * @param portID the port from which the device will be removed
     */
    public void remDev(int portID) {
        if (portID < 0 || Devices.get(portID) == null || Ports.get(portID).isEmpty() == true || portID >= Ports.size()) {
            System.err.println("Invalid portID. Port  may be 'null', ID may be less than zero or This index is empty already!");
            return;
        }

        if (Devices.get(portID).getState() == State.ON) {
            System.err.println("You can't remove device while it's ON");
            return;
        }

        String temproryDev;
        temproryDev = Devices.get(portID).getDevType();

        switch (temproryDev) {
            case "WirelessIO":
                if (wireless.get(Devices.get(portID).getDevID()) == null) {
                    System.err.println("Invalid DevID!");
                    return;
                }
                wireless.set(Devices.get(portID).getDevID(), null);
                System.out.println("Device removed.");

                break;
            case "MotorDriver":
                if (MotDev.get(Devices.get(portID).getDevID()) == null) {
                    System.err.println("Invalid DevID!");
                    return;
                }
                MotDev.set(Devices.get(portID).getDevID(), null);
                System.out.println("Device removed.");

                break;
            case "Display":
                if (Disp.get(Devices.get(portID).getDevID()) == null) {
                    System.err.println("Invalid DevID!");
                    return;
                }
                Disp.set(Devices.get(portID).getDevID(), null);
                System.out.println("Device removed.");

                break;
            case "TempSensor Sensor":
            case "IMUSensor Sensor":
                if (Sens.get(Devices.get(portID).getDevID()) == null) {
                    System.err.println("Invalid DevID!");
                    return;
                }
                Sens.set(Devices.get(portID).getDevID(), null);
                System.out.println("Device removed.");

                break;

            default:
                System.err.println("Invalid device type or portID or devID");
                break;
        }

        Devices.set(portID, null);
        Ports.get(portID).setEmpty(true);
    }

    /**
     * Lists all ports and their status (occupied/empty) along with device info if available.
     */
    public void list() {
        System.out.println("list of ports:");
        Iterator<Protocol> portIterator = Ports.listIterator();
        int i = 0;

        while (portIterator.hasNext()) {
            Protocol currentPort = portIterator.next();
            System.out.print(i + " " + currentPort.getProtocolName() + " ");

            if (currentPort.isEmpty()) {
                System.out.print("empty");
            } else {
                System.out.print("occupied ");
            }

            if (Devices.get(i) != null) {
                System.out.println(Devices.get(i).getName() + " " + Devices.get(i).getDevType() + " " + Devices.get(i).getDevID() + " " + Devices.get(i).getState());
            } else {
                System.out.println();
            }
            i++;
        }
    }

    /**
     * Lists all devices of a given type (e.g., MotorDriver, WirelessIO, Sensor, Display).
     *
     * @param DevTType type of the device
     */
    public void listDev(String DevTType) {

        switch(DevTType){
            case "MotorDriver":
            case "WirelessIO":
            case "Sensor":
            case "Display":
                System.out.println("list of " + DevTType + "s:");
                break;

            default:
                System.err.println("Invalid DevType!");
                return;
        }

        Iterator<Protocol> portIterator = Ports.listIterator();
        int i = 0;

        while (portIterator.hasNext()) {
            portIterator.next(); // sadece ilerlemek için, port kendisi bu kodda kullanılmıyor

            if (Devices.get(i) == null) {
                i++;
                continue;
            }

            if (Devices.get(i).getDevType().contains(DevTType)) {

                System.out.println(Devices.get(i).getName() + " " + Devices.get(i).getDevID() + " " + Devices.get(i).getPortID() + " " + Devices.get(i).getProtocol());
            }
            i++;

        }
    }

    /**
     * Reads sensor data by device ID and prints it.
     *
     * @param DevID device ID of the sensor
     */
    public void readSensor(int DevID) {

        if (DevID < 0 || DevID >= Sens.size()) {
            System.err.println("Invalid DevID! Check it! DevID must be > 0 and < size!");
            return;
        }

        if (Sens.get(DevID) == null) {
            System.err.println("This DevID index does not have a device!");
            return;
        }

        if (Sens.get(DevID).getState() == State.ON) {
            System.out.println(Sens.get(DevID).getName() + " " + Sens.get(DevID).getDevType() + ": " + Sens.get(DevID).data2String());
            Ports.get(Sens.get(DevID).getPortID()).read();
        } else {
            System.err.println("This device is off! Turn it on to use!");
        }
    }

    /**
     * Sends a string to a display device.
     *
     * @param DevID device ID of the display
     * @param str   the string to print
     */
    public void printDisplay(int DevID, String str) {
        if (DevID < 0 || DevID >= Disp.size()) {
            System.err.println("Invalid ID!");
            return;
        }

        if (Disp.get(DevID) == null) {
            System.err.println("This DevID index does not have a device!");
            return;
        }
        
        if (Disp.get(DevID).getState() == State.OFF) {
            System.err.println("This device is off! Please turn it on to use!");
            return;
        }
        

        Disp.get(DevID).printData(str);
        Ports.get(Disp.get(DevID).getPortID()).write(str);
    }

    /**
     * Receives data from a wireless I/O device.
     *
     * @param DevID device ID of the wireless I/O
     */
    public void readWireless(int DevID) {
        if (DevID < 0 || DevID >= wireless.size()) {
            System.err.println("Invalid ID!");
            return;
        }

        if(wireless.get(DevID) == null){
            System.err.println("This DevID index does not have a device!");
            return;
        }

        if (wireless.get(DevID).getState() == State.OFF) {
            System.err.println("This device is off! Please turn it on to use!");
            return;
        }

        System.out.println(wireless.get(DevID).recvData());
        Ports.get(wireless.get(DevID).getPortID()).read();
    }

    /**
     * Sends a string over a wireless I/O device.
     *
     * @param DevID device ID of the wireless I/O
     * @param str   the data to send
     */
    public void writeWireless(int DevID, String str) {
        if (DevID < 0 || DevID >= wireless.size()) {
            System.err.println("Invalid ID!");
            return;
        }

        if(wireless.get(DevID) == null){
            System.err.println("This DevID index does not have a device!");
            return;
        }
        
        if (wireless.get(DevID).getState() == State.OFF) {
            System.err.println("This device is off! Please turn it on to use!");
            return;
        }

        wireless.get(DevID).sendData(str);
        Ports.get(wireless.get(DevID).getPortID()).write(str);
    }

    /**
     * Sets the speed of a motor driver.
     *
     * @param DevID device ID of the motor driver
     * @param sp    speed value
     */
    public void setMotorSpeed(int DevID, int sp) {
        if (DevID < 0 || DevID >= MotDev.size()) {
            System.err.println("Invalid ID!");
            return;
        }

        if(MotDev.get(DevID) == null){
            System.err.println("This DevID index does not have a device!");
            return;
        }
        if (MotDev.get(DevID).getState() == State.OFF) {
            System.err.println("This device is off! Please turn it on to use!");
            return;
        }

        MotDev.get(DevID).setMotorSpeed(sp);
        Ports.get(MotDev.get(DevID).getPortID()).write("" + sp + "");
    }

    /**
     * Closes all ports and writes final actions to their logs.
     */
    public void exit(){
        Iterator<Protocol> iterator = Ports.iterator();

            while (iterator.hasNext()) {
                Protocol protocol = iterator.next();
                protocol.close();
            }
    }
}

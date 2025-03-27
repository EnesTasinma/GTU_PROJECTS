package HWSystem;

import HWSystem.Devices.*;
import HWSystem.Protocols.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Scanner;
import java.util.Stack;

public class HWSystem {

    private ArrayList<Protocol> Ports;
    private ArrayList<Device> Devices;
    private ArrayList<MotorDriver> MotDev;
    private ArrayList<Sensor> Sens;
    private ArrayList<WirelessIO> wireless;
    private ArrayList<Display> Disp;
    private ArrayList<String> PortsFileHelper;

    private int NumberOfSensors;
    private int NumberOfDisplay;
    private int NumberOfWirelessIO;
    private int NumberOfMotorDrivers;

    // Constructor
    public HWSystem() {

    }

    // Method to read configuration file and assign values
    public void readConfigFile(String filename) {

        //Initialize lists properly with a loop
        this.Ports = new ArrayList<>();
        this.Devices = new ArrayList<>();
        this.MotDev = new ArrayList<>();
        this.Sens = new ArrayList<>();
        this.wireless = new ArrayList<>();
        this.Disp = new ArrayList<>();
        this.PortsFileHelper = new ArrayList<>();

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

            // Step 3: Initialize Ports
            Ports = new ArrayList<>();
            while (!portList.isEmpty()) {
                String portType = portList.poll(); // retrieves and removes the head
                Ports.add(createProtocolInstance(portType));
            }

            Iterator<Protocol> portIterator = Ports.iterator();
            while (portIterator.hasNext()) {
                portIterator.next(); // sadece ilerlemek için
                Devices.add(null);
            }

            scanner.close();

            Iterator<Protocol> iterator = Ports.iterator();
            int index = 0;

            while (iterator.hasNext()) {
                Protocol protocol = iterator.next();
                String protocolName = protocol.getProtocolName();

                String fileName;

                fileName = protocolName + "_" + index + ".log";

                File logFile = new File("logs/" + fileName);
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
        File file = new File("logs/" + fileName);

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

    public void WriteToPorts() {
        Iterator<String> iterator = PortsFileHelper.iterator();
        while (iterator.hasNext()) {
            String line = iterator.next();
            int spaceIndex = line.indexOf(' ');
            int index = Integer.parseInt(line.substring(0, spaceIndex).trim());
            String operation = line.substring(spaceIndex + 1).trim();

            PortFileAction(index, operation);
        }
    }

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
            PortsFileHelper.add("" + portID + " " + Devices.get(portID).getProtocol().write("turnON"));
        }
    }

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
            PortsFileHelper.add("" + portID + " " + Devices.get(portID).getProtocol().write("turnOFF"));
        }
    }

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

    public void list() {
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
                System.out.println(Devices.get(i).getName() + " " + Devices.get(i).getDevType() + " " + Devices.get(i).getDevID() + " " + Devices.get(i).getState());
            } else {
                System.out.println();
            }
            i++;
        }
    }

    public void listDev(String DevTType) {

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

                System.out.println(Devices.get(i).getName() + " " + Devices.get(i).getDevID() + " " + Devices.get(i).getPortID() + " " + Devices.get(i).getProtocol());
            }
            i++;

        }
    }

    public void readSensor(int DevID) {

        if (Sens.get(DevID) == null) {
            System.err.println("This DevID index does not have a device!");
            return;
        }

        if (DevID < 0 || DevID >= Sens.size()) {
            System.err.println("Invalid DevID! Check it! DevID must be > 0 and < size!");
            return;
        }

        if (Sens.get(DevID).getState() == State.ON) {
            System.out.println(Sens.get(DevID).getName() + " " + Sens.get(DevID).getDevType() + ": " + Sens.get(DevID).data2String());
            PortsFileHelper.add("" + Sens.get(DevID).getPortID() + " " + Sens.get(DevID).getProtocol().read());

        } else {
            System.err.println("This device is off! Turn it on to use!");
        }
    }

    public void printDisplay(int DevID, String str) {
        if (DevID < 0 || DevID >= Disp.size()) {
            System.err.println("Invalid ID!");
            return;
        }
        if (Disp.get(DevID).getState() == State.OFF) {
            System.err.println("This device is off! Please turn it on to use!");
            return;
        }
        if (Disp.get(DevID) == null) {
            System.err.println("This DevID index does not have a device!");
            return;
        }

        Disp.get(DevID).printData(str);
        PortsFileHelper.add("" + Disp.get(DevID).getPortID() + " " + Disp.get(DevID).getProtocol().write(str));
    }

    public void readWireless(int DevID) {
        if (DevID < 0 || DevID >= wireless.size() || wireless.get(DevID) == null) {
            System.err.println("Invalid ID!");
            return;
        }
        if (wireless.get(DevID).getState() == State.OFF) {
            System.err.println("This device is off! Please turn it on to use!");
            return;
        }

        System.out.println(wireless.get(DevID).recvData());
        PortsFileHelper.add("" + wireless.get(DevID).getPortID() + " " + wireless.get(DevID).getProtocol().read());
    }

    public void writeWireless(int DevID, String str) {
        if (DevID < 0 || DevID >= wireless.size() || wireless.get(DevID) == null) {
            System.err.println("Invalid ID!");
            return;
        }
        if (wireless.get(DevID).getState() == State.OFF) {
            System.err.println("This device is off! Please turn it on to use!");
            return;
        }

        wireless.get(DevID).sendData(str);
        PortsFileHelper.add("" + wireless.get(DevID).getPortID() + " " + wireless.get(DevID).getProtocol().write(str));
    }

    public void setMotorSpeed(int DevID, int sp) {
        if (DevID < 0 || DevID >= MotDev.size() || MotDev.get(DevID) == null) {
            System.err.println("Invalid ID!");
            return;
        }
        if (MotDev.get(DevID).getState() == State.OFF) {
            System.err.println("This device is off! Please turn it on to use!");
            return;
        }

        MotDev.get(DevID).setMotorSpeed(sp);
        PortsFileHelper.add("" + MotDev.get(DevID).getPortID() + " " + MotDev.get(DevID).getProtocol().write("" + sp + ""));
    }
}

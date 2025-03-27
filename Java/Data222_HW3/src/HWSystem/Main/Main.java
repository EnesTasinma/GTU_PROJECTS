package Main;

import HWSystem.HWSystem;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HWSystem sys = new HWSystem();
        sys.readConfigFile(args[0]);

        Queue<String> inputQueue = new LinkedList<>();

        // 1. AŞAMA: KULLANICIDAN KOMUTLARI TOPLA
        while (true) {
            String command = scanner.nextLine().trim();
            if (command.isEmpty()) {
                continue;
            }

            inputQueue.add(command);

            if (command.equals("exit")) {
                break;
            }
        }

        // 2. AŞAMA: ITERATOR İLE KOMUTLARI TEK TEK İŞLE
        Iterator<String> it = inputQueue.iterator();
        while (it.hasNext()) {
            String command = it.next();
            String[] parts = command.split("\\s+");

            switch (parts[0]) {
                case "turnON":
                    if (parts.length == 2) {
                        try {
                            sys.turnON(Integer.parseInt(parts[1]));
                        } catch (NumberFormatException e) {
                            System.out.println("Error: Invalid portID.");
                        }
                    } else {
                        System.err.println("Usage: turnON <portID>");
                    }
                    break;

                case "turnOFF":
                    if (parts.length == 2) {
                        try {
                            sys.turnOFF(Integer.parseInt(parts[1]));
                        } catch (NumberFormatException e) {
                            System.out.println("Error: Invalid portID.");
                        }
                    } else {
                        System.err.println("Usage: turnOFF <portID>");
                    }
                    break;

                case "addDev":
                    if (parts.length == 4) {
                        try {
                            sys.addDev(parts[1], Integer.parseInt(parts[2]), Integer.parseInt(parts[3]));
                        } catch (NumberFormatException e) {
                            System.out.println("Error: Invalid portID or devID.");
                        }
                    } else {
                        System.err.println("Usage: addDev <devName> <portID> <devID>");
                    }
                    break;

                case "rmDev":
                    if (parts.length == 2) {
                        try {
                            sys.remDev(Integer.parseInt(parts[1]));
                        } catch (NumberFormatException e) {
                            System.out.println("Error: Invalid portID.");
                        }
                    } else {
                        System.err.println("Usage: rmDev <portID>");
                    }
                    break;

                case "list":
                    if (parts.length == 2) {
                        if ("ports".equals(parts[1])) {
                            sys.list();
                        } else {
                            sys.listDev(parts[1]);
                        }
                    } else {
                        System.err.println("Usage: list ports or list <devType>");
                    }
                    break;

                case "readSensor":
                    try {
                        sys.readSensor(Integer.parseInt(parts[1]));
                    } catch (Exception e) {
                        System.err.println("Usage: readSensor <devID>");
                    }
                    break;

                case "printDisplay":
                    if (parts.length == 3) {
                        try {
                            sys.printDisplay(Integer.parseInt(parts[1]), parts[2]);
                        } catch (NumberFormatException e) {
                            System.out.println("Error: Invalid devID.");
                        }
                    } else {
                        System.err.println("Usage: printDisplay <devID> <String>");
                    }
                    break;

                case "readWireless":
                    try {
                        sys.readWireless(Integer.parseInt(parts[1]));
                    } catch (Exception e) {
                        System.err.println("Usage: readWireless <devID>");
                    }
                    break;

                case "writeWireless":
                    try {
                        sys.writeWireless(Integer.parseInt(parts[1]), parts[2]);
                    } catch (Exception e) {
                        System.err.println("Usage: writeWireless <devID> <data>");
                    }
                    break;

                case "setMotorSpeed":
                    try {
                        sys.setMotorSpeed(Integer.parseInt(parts[1]), Integer.parseInt(parts[2]));
                    } catch (Exception e) {
                        System.err.println("Usage: setMotorSpeed <devID> <speed>");
                    }
                    break;

                case "exit":
                    System.out.println("Exiting ...");
                    sys.WriteToPorts();
                    break;

                default:
                    System.err.println("Invalid command!");
            }
        }

        scanner.close();

    }
}

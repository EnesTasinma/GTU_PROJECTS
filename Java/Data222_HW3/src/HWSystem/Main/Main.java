package Main;

import HWSystem.HWSystem;
import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        HWSystem sys = new HWSystem();

        try {
            while (true) {
                System.out.println("Commands:");
                String command = scanner.nextLine().trim();

                if (command.isEmpty()) {
                    continue;
                }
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
                            System.out.println("Usage: turnON <portID>");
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
                            System.out.println("Usage: turnOFF <portID>");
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
                            System.out.println("Usage: addDev <devName> <portID> <devID>");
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
                            System.out.println("Usage: rmDev <portID>");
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
                            System.out.println("Usage: list ports or list <devType>");
                        }
                        break;

                        case "readSensor":
                        sys.readSensor(Integer.parseInt(parts[1]));
                        break;
                    case "printDisplay":
                        if (parts.length == 3) {
                            try {
                                sys.printDisplay(Integer.parseInt(parts[1]), parts[2]);
                            } catch (NumberFormatException e) {
                                System.out.println("Error: Invalid devID.");
                            }
                        } else {
                            System.out.println("Usage: printDisplay <devID> <String>");
                        }
                        break;

                    case "readWireless":
                        sys.readWireless(Integer.parseInt(parts[1]));
                        break;
                    case "writeWireless":
                        sys.writeWireless(Integer.parseInt(parts[1]), parts[2]);
                        break;
                    case "setMotorSpeed":
                        sys.setMotorSpeed(Integer.parseInt(parts[1]), Integer.parseInt(parts[2]));
                        break;

                    case "exit":
                        System.out.println("Exiting...");
                        return;

                    default:
                        System.out.println("Invalid command!");
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    
    }
}
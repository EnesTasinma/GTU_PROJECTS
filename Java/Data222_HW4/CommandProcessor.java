import java.util.Scanner;
import java.util.Stack;

/**
 * Processes user commands from the terminal and interacts with the PlanetarySystem.
 * This class handles command parsing and calls the appropriate methods in the system.
 */
public class CommandProcessor {
    private PlanetarySystem system = new PlanetarySystem();

    /**
     * Starts the command loop. Waits for user input and handles supported commands:
     * 
     * Commands:
     * - create system [name] [temp] [pressure] [humidity] [radiation]
     * - addPlanet [name] [parentName] [temp] [pressure] [humidity] [radiation]
     * - addSatellite [name] [parentName] [temp] [pressure] [humidity] [radiation]
     * - findRadiationAnomalies [threshold]
     * - getPathTo [name]
     * - printMissionReport [optionalName]
     * - exit
     */
    public void run() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the Deep Space Planetary System CLI");
        System.out.println("Enter the commands!");

        while (true) {
            System.out.print("> ");
            String line = scanner.nextLine();
            String[] tokens = line.split(" ");

            try {
                switch (tokens[0]) {
                    case "create":
                        system.createPlanetSystem(tokens[2],
                                Double.parseDouble(tokens[3]),
                                Double.parseDouble(tokens[4]),
                                Double.parseDouble(tokens[5]),
                                Double.parseDouble(tokens[6]));
                        break;
                    case "addPlanet":
                        system.addPlanet(tokens[1], tokens[2],
                                Double.parseDouble(tokens[3]),
                                Double.parseDouble(tokens[4]),
                                Double.parseDouble(tokens[5]),
                                Double.parseDouble(tokens[6]));
                        break;
                    case "addSatellite":
                        system.addSatellite(tokens[1], tokens[2],
                                Double.parseDouble(tokens[3]),
                                Double.parseDouble(tokens[4]),
                                Double.parseDouble(tokens[5]),
                                Double.parseDouble(tokens[6]));
                        break;
                    case "findRadiationAnomalies":
                        system.findRadiationAnomalies(Double.parseDouble(tokens[1]));
                        break;
                    case "getPathTo":
                        Stack<String> path = system.getPathTo(tokens[1]);
                        if (path != null) {
                            System.out.println("Path: " + String.join(" -> ", path));
                        }
                        break;
                    case "printMissionReport":
                        if (tokens.length == 1) {
                            system.printMissionReport();
                        } else {
                            system.printMissionReport(tokens[1]);
                        }
                        break;
                    case "exit":
                        System.out.println("Exiting...");
                        return;
                    default:
                        System.err.println("Unknown command.");
                }
            } catch (Exception e) {
                System.err.println("Invalid command or parameters.");
            }
        }
    }
}

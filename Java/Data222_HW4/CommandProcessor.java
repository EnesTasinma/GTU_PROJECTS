import java.util.Scanner;
import java.util.Stack;

/**
 * Handles the command-line interface for interacting with the planetary system.
 */
public class CommandProcessor {
    private PlanetarySystem system = new PlanetarySystem();

    public void run() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the Deep Space Planetary System CLI");

        while (true) {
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
                        System.out.println("Unknown command.");
                }
            } catch (Exception e) {
                System.out.println("Invalid command or parameters.");
            }
        }
    }
}

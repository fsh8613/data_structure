import Train.Station;
import Train.TUI;

import java.util.Scanner;

public class Main {
        public static void main(String[] args) {

                Scanner scanner = new Scanner(System.in);
                System.out.println("Welcome to Train Station Simulator!");
                boolean valid = false;
                int m = 0;
                int W = 0;

                while(!valid){
                        System.out.println("Please enter the station capacities:");
                        System.out.print("Maximum number of wagons (m): ");
                        if (!scanner.hasNext()) {
                                scanner.close();
                                return;
                        }

                        if (!scanner.hasNextInt()) {
                                TUI.YellowColor("Invalid input! Please enter an integer.");
                                scanner.next();
                                continue;
                        }
                        m = scanner.nextInt();
                        System.out.print("Maximum total weight (W): ");
                        if (!scanner.hasNext()) {
                                scanner.close();
                                return;
                        }

                        if (!scanner.hasNextInt()) {
                                TUI.YellowColor("Invalid input! Please enter an integer.");
                                scanner.next();
                                continue;
                        }
                        W = scanner.nextInt();
                        if(m <= 0 || W <= 0) {
                                TUI.YellowColor("Invalid capacity! Both values must be positive.");
                        }
                        else{
                                valid = true;
                        }
                }

                Station station = new Station(m, W);
                System.out.println("\nAvailable Commands:");
                station.help();
                if (scanner.hasNextLine()) {
                        scanner.nextLine();
                }
                String command = "";

                while (true) {
                        System.out.print("Enter command: ");
                        System.out.flush();

                        if (!scanner.hasNextLine()) {
                                break;
                        }

                        command = scanner.nextLine().trim();

                        if (command.isEmpty()) {
                                continue;
                        }
                        String[] parts = command.split("\\s+");
                        String action = parts[0].toUpperCase();

                        switch (action) {

                                case "ENQ":
                                        if (parts.length != 3) {
                                                TUI.YellowColor("Invalid ENQ command!");
                                                station.recordFailure();
                                                break;
                                        }
                                        try {
                                                int id = Integer.parseInt(parts[1]);
                                                int weight = Integer.parseInt(parts[2]);

                                                station.enqueue(id, weight);

                                        } catch (NumberFormatException e) {
                                                TUI.YellowColor("ID and weight must be integers!");
                                                station.recordFailure();
                                        }
                                        break;


                                case "PUSH":
                                        if (parts.length != 1) {
                                                TUI.YellowColor("Invalid PUSH command!");
                                                station.recordFailure();
                                        } else {
                                                station.push();
                                        }
                                        break;


                                case "POP":
                                        if (parts.length != 1) {
                                                TUI.YellowColor("Invalid POP command!");
                                                station.recordFailure();
                                        } else {
                                                station.pop();
                                        }
                                        break;


                                case "BYPASS":
                                        if (parts.length != 1) {
                                                TUI.YellowColor("Invalid BYPASS command!");
                                                station.recordFailure();
                                        } else {
                                                station.bypass();
                                        }
                                        break;


                                case "DEQ":
                                        if (parts.length != 1) {
                                                TUI.YellowColor("Invalid DEQ command!");
                                                station.recordFailure();
                                        } else {
                                                station.dequeue();
                                        }
                                        break;


                                case "FIND":
                                        if (parts.length != 2) {
                                                TUI.YellowColor("Invalid FIND command!");
                                                station.recordFailure();
                                                break;
                                        }
                                        try {
                                                int id = Integer.parseInt(parts[1]);
                                                station.find(id);

                                        } catch (NumberFormatException e) {
                                                TUI.YellowColor("ID must be integers!");
                                                station.recordFailure();
                                        }
                                        break;


                                case "SHOW":
                                        if (parts.length != 1) {
                                                TUI.YellowColor("Invalid SHOW command!");
                                                station.recordFailure();
                                        } else {
                                                station.display();
                                        }
                                        break;


                                case "COMPRESS":
                                        if (parts.length != 1) {
                                                TUI.YellowColor("Invalid COMPRESS command!");
                                                station.recordFailure();
                                        } else {
                                                station.compress();
                                        }
                                        break;

                                case "HELP":
                                        if (parts.length != 1) {
                                                TUI.YellowColor("Invalid HELP command!");
                                                station.recordFailure();
                                        } else {
                                                station.help();
                                        }
                                        break;


                                case "EXIT":
                                        if (parts.length != 1) {
                                                TUI.YellowColor("Invalid EXIT command!");
                                                station.recordFailure();
                                        } else {
                                                station.exit();
                                        }
                                        break;


                                default:
                                        TUI.YellowColor("Unknown command!");
                                        station.recordFailure();
                                        break;
                        }

                        if (action.equals("EXIT") && parts.length == 1) {
                                break;
                        }
                }

                scanner.close();
        }
}


import java.util.Scanner;

public class Game {

    private Tom tom;
    private Jerry jerry;
    private HouseMap houseMap;


    /**
     *Constructor for a new Game instance
     * - Initializes the house map
     * - Initializes Tom's tarting position inside the house
     * - Initializes Jerry's hiding spot
     */
    public Game() {
        houseMap = new HouseMap();
        tom = new Tom(0, 0); // Tom starts at (0,0)
        jerry = new Jerry(houseMap); // Jerry's random hiding spot
    }


    /**
     * Method to start the game.
     * - It displays game instructions and steps the commands.
     */
    public void startGame() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the 'Tom and Jerry' game!");
        System.out.println("Jerry is hiding in one of the furnitures. Find Jerry by investigating the furnitures before Tom runs out of energy.");
        System.out.println("Commands to make Tom move around the house: 'north', 'south', 'east', 'west'.");
        System.out.println("Other necessary commands you might need:'investigate', 'look', 'status', 'exit'.");
        System.out.println("Tom starts at (0,0) with 50 energy.");

        while (!tom.hasFoundJerry() && tom.getEnergyLevel() > 0) {
            System.out.print("\nEnter a command: ");
            String command = scanner.nextLine().toLowerCase();

            if (command.equals("north") || command.equals("south") || command.equals("east") || command.equals("west")) {
                tom.move(command, houseMap);
            } else if (command.equals("investigate")) {
                tom.investigate(houseMap);
            } else if (command.equals("look")) {
                describeRoom();
            } else if (command.equals("status")) {
                showStatus();
            } else if (command.equals("exit")) {
                System.out.println("Exiting the game. Thanks for trying!");
                scanner.close();
                return;
            } else {
                System.out.println("Invalid command. Try again.");
            }
            
        }

        if (tom.hasFoundJerry()) {
            System.out.println("\nCongratulations! Tom found Jerry!");
        } else {
            System.out.println("\nGame over. Tom ran out of energy.");
        }

        scanner.close();
    }


    /**
     * Method to describe the current room Tom is in.
     */
    private void describeRoom() {
        String room = houseMap.getRoom(tom.getxAxis(), tom.getyAxis());
        
        if (room.equals("Living Room")) {
            System.out.println("You are in the Living Room. A cozy space with a comfortable sofa and a table. " + "You might want to investigate the furnitures here to find Jerry!");
        } else if (room.equals("Kitchen")) {
            System.out.println("You are in the Kitchen. It's a functional space with a table, fridge and countertop.");
        } else if (room.equals("Bedroom")) {
            System.out.println("You are in the Bedroom. A calm room with a large bed, a study table and a closet. Jerry might be hiding in one of the furniture pieces here.");
        } else if (room.equals("Bathroom")) {
            System.out.println("You are in the Bathroom. It's small but neat, with a sink, a bathtub, a toilet and a cabinet.");
        } else {
        throw new RuntimeException("You are in an unknown area. This shouldn't happen!");
        }
    }


    /**
     * Method to display the current status of Tom
     * - Includes Tom's position, energy level and Jerry status.
     */
    private void showStatus() {
        System.out.println("\n--- Tom's Status ---");
        System.out.println("Position: (" + tom.getxAxis() + ", " + tom.getyAxis() + ")");
        System.out.println("Energy Level: " + tom.getEnergyLevel());
        System.out.println("Has Jerry: " + (tom.hasFoundJerry() ? "Yes" : "No"));
        //System.out.println("Jerry is at "+jerry.getxAxis() + " , " + jerry.getyAxis());
    }


    /**
     * Main method to run the game.
     * @param args
     */
    public static void main(String[] args) {
        Game game = new Game();
        /*HouseMap house = new HouseMap();
        Jerry j = new Jerry(house);
        System.out.println(j.getxAxis());
        System.out.println(j.getyAxis());*/
        game.startGame();
    }
    
}

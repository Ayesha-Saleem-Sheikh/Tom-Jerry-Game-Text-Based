import java.util.ArrayList;
import java.util.Random;

public class HouseMap {
    private String[][] architecture;
    private ArrayList<int[]> furnitureLocations;

    //Constructor to create a HouseMap instance
    public HouseMap() {
        architecture = new String[10][10];
        furnitureLocations = new ArrayList<>();
        initializeMap();
    }

    /**
     * Method to initialize the layout of the house map.
     * --It defines the rooms, furniture locations, wall positions.
     */
    private void initializeMap() {

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                architecture[i][j] = "Empty"; // Default
            }
        }

        // Setting up the rooms in the house:
        // Living Room
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 4; j++) {
                architecture[i][j] = "Living Room";
            }
        }

        // Kitchen
        for (int i = 6; i < 10; i++) {
            for (int j = 0; j < 4; j++) {
                architecture[i][j] = "Kitchen";
            }
        }

        // Bedroom
        for (int i = 0; i < 5; i++) {
            for (int j = 5; j < 10; j++) {
                architecture[i][j] = "Bedroom";
            }
        }

        // Bathroom
        for (int i = 6; i <9 ; i++) {
            for (int j = 5; j < 10; j++) {
                architecture[i][j] = "Bathroom";
            }
        }


        //Setting up the furnitures:
        // Sofa (Living Room)
        for (int j = 1; j <= 3; j++) {
            architecture[0][j] = "Sofa";
        }

        //Coffee Table (Living Room)
        for (int i = 2; i <= 3; i++) {
            architecture[i][3] = "Coffee Table";
        }

        //Study Table (Bedroom)
        for (int j = 7; j <= 8; j++) {
            architecture[0][j] = "Study Table";
        }

        //Bed (Bedroom)
        for (int i = 2; i <= 3; i++) {
            for (int j = 8; j <= 9; j++) {
                architecture[i][j] = "Bed";
            }
        }

        //Closet (Bedroom)
        for (int j = 5; j <= 6; j++) {
            architecture[4][j] = "Closet";
        }

        //Fridge (Kitchen)
        for (int i = 6; i <= 7; i++) {
            architecture[i][0] = "Fridge";
        }

        //Kitchen Table (Kitchen)
        for (int i = 6; i <= 7; i++) {
            architecture[i][3] = "Kitchen Table";
        }

        //Kitchen Counter (Kitchen)
        for (int j = 1; j <= 3; j++) {
            architecture[9][j] = "Kitchen Counter";
        }

        //Bathroom Cabinet (Bathroom)
            architecture[6][5] = "Bathroom Cabinet";

        //Sink (Bathroom)
        for (int i = 6; i <= 7; i++) {
                architecture[i][9] = "Sink";
        }

        //Toilet (Bathroom)
                architecture[9][9] = "Toilet";

        //Shower Area (Bathroom)
        for (int i = 8; i <= 9; i++) {
            for (int j = 5; j <= 6; j++) {
                architecture[i][j] = "Shower Area";
            }
        }

        //Setting up the doors:
        architecture[1][4] = "Door";
        architecture[5][7] = "Door";
        architecture[5][2] = "Door";
        

        // Collecting all furniture locations
        furnitureLocations.clear(); // Clear any previous data
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (isFurniture(i, j)) {
                    furnitureLocations.add(new int[]{i, j});
                }
            }
        }

        // Randomly placing Jerry at a furniture location
        int[] randomFurnitureLocation = getRandomFurnitureLocation();
        placeJerry(randomFurnitureLocation[0], randomFurnitureLocation[1]);

    }


    /**
     * Method to get the location of any random furniture
     * @return an array containing the X and Y coordinates of the randomly selected furniture
     */
    public int[] getRandomFurnitureLocation() {
        if (furnitureLocations.isEmpty()) {
            throw new RuntimeException("No furniture locations available.");
        }
        Random random = new Random();
        return furnitureLocations.get(random.nextInt(furnitureLocations.size()));
    }

    
    /**
     * Method to place Jerry at the specified x and y coordinates in the house.
     * @param x
     * @param y
     */
    public void placeJerry(int x, int y) {
        architecture[x][y] = "Jerry";
        //System.out.println("Jerry has been placed at (" + x + ", " + y + ").");
    }


    /**
     * Method to retrieve the room type or object at a specific coordinate.
     * @param x-coordinate of the position
     * @param y-coordinate of the position
     * @return the room or object name at the specified coordinates
     */
    public String getRoom(int x, int y) {
        if (x >= 0 && x < 10 && y >= 0 && y < 10) {
            return architecture[x][y];
        } else {
            return "Unknown"; // Out of bounds
        }
    }


    /**
     * Method to check if the given coordinates represent a wall. 
     * @param x, the x coordinate
     * @param y, the y coordinate
     * @return true if wall exists at teh coordinates, false otherwise.
     */
    public boolean isWall(int x, int y) {
        return x >= 0 && x < 10 && y >= 0 && y < 10 &&
            !architecture[x][y].equals("Door") &&
            (x == 5 || y == 4 || architecture[x][y].equals("Wall"));
    }


    /**
     * Method to check if the given coordinates represent a door.
     * @param x, the x coordinate
     * @param y, the y coordinate
     * @return true if door exists at teh coordinates, false otherwise.
     */
    public boolean isDoor(int x, int y) {
        return x >= 0 && x < 10 && y >= 0 && y < 10 && architecture[x][y].equals("Door");
    }


    /**
     * Method to check if the specified coordinates furniture.
     * @param x, the x coordinate
     * @param y, the y coordinate
     * @return true if furniture exists at teh coordinates, false otherwise.
     */
    public boolean isFurniture(int x, int y) {
        return x >= 0 && x < 10 && y >= 0 && y < 10 &&
            (architecture[x][y].equals("Sofa") ||
            architecture[x][y].equals("CoffeeTable") ||
            architecture[x][y].equals("StudyTable") ||
            architecture[x][y].equals("Bed") ||
            architecture[x][y].equals("Closet") ||
            architecture[x][y].equals("Fridge") ||
            architecture[x][y].equals("KitchenTable") ||
            architecture[x][y].equals("KitchenCounter") ||
            architecture[x][y].equals("Bathroom Cabinet") ||
            architecture[x][y].equals("Sink") ||
            architecture[x][y].equals("Toilet") ||
            architecture[x][y].equals("ShowerArea"));
    }

    
    /**
     * Method to check if furniture is adjacent to the given position.
     * @param x
     * @param y
     * @return true if any furniture is adjacent, false otherwise
     */
    public boolean isFurnitureAdjacent(int x, int y) {
        return isFurnitureAdjacent(x - 1, y) || isFurnitureAdjacent(x + 1, y) || isFurnitureAdjacent(x, y - 1) || isFurnitureAdjacent(x, y + 1);
    }


    /**
     * Method to get the name of the furniture at the specified coordinates.
     * @param x
     * @param y
     * @return the name of the furniture, or null if none exists.
     */
    public String getFurnitureAt(int x, int y) {
        if (isFurniture(x, y)) {
            return architecture[x][y]; // Return the name of the furniture
        }
        return null; // No furniture at this position
    }
    

    /**
     * Method to check if Jerry is adjacent to the given position.
     * @param x
     * @param y
     * @return true if any Jerry is adjacent, false otherwise
     */
    public boolean isJerryAdjacent(int x, int y) {
        return isJerryAt(x - 1, y) || isJerryAt(x + 1, y) || isJerryAt(x, y - 1) || isJerryAt(x, y + 1);
    }

    
    /**
     * Method to check if Jerry is at the specified coordinates.
     * @param x
     * @param y
     * @return true if Jerry is at the position, false otherwise.
     */
    private boolean isJerryAt(int x, int y) {
        if (x >= 0 && x < 10 && y >= 0 && y < 10) {
            //System.out.println("Checking for Jerry at (" + x + ", " + y + "): " + architecture[x][y]);
            return architecture[x][y].equals("Jerry");
        }
        return false;
    }
    
}

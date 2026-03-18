public class Tom {

    //Attributes
    private int energyLevel; //Tom's remaining energy
    private int xAxis; //Tom's x-coordinate location
    private int yAxis; //Tom's y-coordinate location
    private boolean hasJerry; //Tom has Jerry or not

    /**
     * Constructor for new Tom instance
     * @param startX, the starting X-coordinate of Tom
     * @param startY, starting Y-coordinate of Tom
     */
    public Tom(int startX, int startY) {
        this.energyLevel = 50;
        this.xAxis = startX;
        this.yAxis = startY;
        this.hasJerry = false;
    }


    /**
    * Getter for the current energy level of the player.
    *
    * @return the current energy level
    */
    public int getEnergyLevel() {
    return energyLevel;
    }


    /**
     * Getter for xAxis
     *
     * @return the xAxis position of the object
     */
    public int getxAxis() {
        return xAxis;
    }


    /**
     * Getter for yAxis
     *
     * @return the yAxis position of the object
     */
    public int getyAxis() {
        return yAxis;
    }


    /**
     * Method telling the status of Jerry, i.e., Tom has found Jerry or not.
     * @return is jerry has been found
     */
    public boolean hasFoundJerry() {
        return hasJerry;
    }


    /**
     * Method to make Tom move towards desired direction
     * - chnages the values of xAxis,yAxis
     * - decrements the energy level
     * - if Tom can't move outputs appropiate message
     * @param direction
     * @param houseMap
     */
    public void move(String direction, HouseMap houseMap) {
        if (energyLevel <= 0) {
            return;
        }
        int newX = xAxis;
        int newY = yAxis;
    
        if (direction.equalsIgnoreCase("north")) {
            newY++;
        } else if (direction.equalsIgnoreCase("south")) {
            newY--;
        } else if (direction.equalsIgnoreCase("east")) {
            newX++;
        } else if (direction.equalsIgnoreCase("west")) {
            newX--;
        } else {
            System.out.println("Invalid direction! Use 'north', 'south', 'east', or 'west'.");
            return;
        }
    
        if (newX < 0 || newX > 9 || newY < 0 || newY > 9) {
            System.out.println("Tom cannot leave the house! Stay within the 10x10 grid.");
            return;
        }
    
        if (houseMap.isWall(newX, newY)) {
            System.out.println("Tom cannot move through walls!");
        } else if (houseMap.isFurniture(newX, newY)) {
            String furnitureName = houseMap.getFurnitureAt(newX, newY);
            System.out.println(furnitureName + " in the way!");
        } else if (houseMap.isDoor(newX, newY)) {
            xAxis = newX;
            yAxis = newY;
            energyLevel--;
            System.out.println("Tom passed through a door to position (" + xAxis + ", " + yAxis + "). Energy: " + energyLevel);
        } else {
            xAxis = newX;
            yAxis = newY;
            energyLevel--; // Lose energy per move
            System.out.println("Tom moved to position (" + xAxis + ", " + yAxis + "). Energy: " + energyLevel + " \n Keep Going!! EXPLORE");
        }
    }

    
    /**
     * Method to check adjacent cells for Jerry
     * @param houseMap
     */
    public void investigate(HouseMap houseMap) {
        if (houseMap.isJerryAdjacent(xAxis, yAxis)) {
            hasJerry = true;
            System.out.println("Congratulations! Tom found Jerry!");
        } else {
            System.out.println("Jerry is not here.");
        }
    }
    
}

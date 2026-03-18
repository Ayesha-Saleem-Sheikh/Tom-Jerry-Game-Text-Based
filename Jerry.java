public class Jerry {

    //Attributes
    private int xAxis; // X-axis location of Jerry
    private int yAxis; // Y-axis location of Jerry

    /**
     * Constructor to create a Jerry instance
     * - It places Jerry at a random furniture location in the house.
     * @param houseMap
     */
    public Jerry(HouseMap houseMap) {
        int[] location = houseMap.getRandomFurnitureLocation();
        this.xAxis = location[0];
        this.yAxis = location[1];
        houseMap.placeJerry(xAxis, yAxis);
        System.out.println("Jerry is hiding somewhere in the house! TRY and FIND him !!");
    }

    /**
     * Getter for the x-coordinate of Jerry's position.
     * @return the x-corordinate of Jerry's hiding location.
     */
    public int getxAxis() {
        return xAxis;

    }

    /**
     * Getter for the y-axis of Jerry's position.
     * @return the y-coordinate of Jerry's hiding location.
     */
    public int getyAxis() {
        return yAxis;
    }

}
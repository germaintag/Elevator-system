package elevator.model;

import java.util.ArrayList;

public class Elevator {
    // --- Attributes ---

    /** List of floors requested by users */
    private ArrayList<Integer> requestedFloors = new ArrayList<>();

    /** Unique identifier for the elevator */
    private final int elevatorId;

    private int currentFloor;

    /** Highest floor reachable*/
    private int maxFloor;

    /** Lowest floor reachable (usually 0) */
    private int minFloor;

    /** Current state: UP, DOWN, or IDLE*/
    private Direction direction;


    // --- Constructor ---
    /**
     * Initializes the elevator at ground floor with default settings.
     * Initialise l'ascenseur au rez-de-chaussée avec les réglages par défaut.
     */
    public Elevator(){
        this.elevatorId = 1001;
        this.maxFloor = 10;
        this.minFloor = 0;
        this.currentFloor = 0;
        this.direction  = Direction.IDLE;
    }

    //--- Getters ---
    /**
     * @return the list of floors that need to be visited
     */
    public ArrayList<Integer> getRequestedFloors(){
           return requestedFloors;
    }

    public int getElevatorId(){
        return elevatorId;
    }

    public int getCurrentFloor(){
            return currentFloor;
    }

    public int getMaxFloor(){
           return maxFloor;
    }
    public int getMinFloor(){
           return minFloor;
    }
    public Direction getDirection(){
           return direction;
    }

    //--- Setters ---
    /**
     * Updates the current floor while ensuring it stays within building boundaries.
     * @param currentFloor the requested floor number.
     */
    public void setCurrentFloor(int currentFloor){
           // Check if the requested floor is above the roof
           if (currentFloor > maxFloor ){
               this.currentFloor = maxFloor;
           }
           // Check if the requested floor is below the ground floor
           else if (currentFloor < minFloor ){
               this.currentFloor = minFloor;
           }
           // Otherwise, the floor is valid, we accept it as it is
           else
           {
               this.currentFloor = currentFloor;
           }
           System.out.println("Elevator #" + elevatorId + " is now at floor: " + this.currentFloor);
    }
    /**
     * Updates the direction of the elevator and logs it.
     * @param direction the new direction (UP, DOWN, IDLE)
     */
    public void setDirection(Direction direction){
           this.direction = direction;
           System.out.println("Elevator status: " + direction);
    }

    // --- Utility Methods ---
    /**
     * Adds a new floor to the request list if it's not already there.
     * @param floor the floor number to add.
     */
    public void addFloorRequest(int floor) {
        if (!requestedFloors.contains(floor)) {
            requestedFloors.add(floor);
        }
    }

    @Override
    public String toString() {
        return "Elevator " + elevatorId + " Floor: " + currentFloor + ", " + "Direction: " + direction + ", " + "Requests: "  + requestedFloors  + "]";
    }
}

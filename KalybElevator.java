
public class Elevator {
    private int currentFloor;

    public Elevator() {
        currentFloor = 1; // Start on the first floor
    }

    public void goUp() {
        if (currentFloor < 3) {
            currentFloor++;
        } else {
            System.out.println("Cannot go up. Already on the top floor.");
        }
    }

    public void goDown() {
        if (currentFloor > 1) {
            currentFloor--;
        } else {
            System.out.println("Cannot go down. Already on the bottom floor.");
        }
    }

    public void displayCurrentFloor() {
        System.out.println("Current floor: " + currentFloor);
    }
}


public class ElevatorTest {
    public static void main(String[] args) {
        Elevator elevator = new Elevator();

        elevator.displayCurrentFloor(); // 1st floor
        elevator.goUp();               // 2nd floor
        elevator.displayCurrentFloor();
        elevator.goUp();               // 3rd floor
        elevator.displayCurrentFloor();
        elevator.goUp();               // attempt to go to 4th floor
        elevator.displayCurrentFloor();
        elevator.goDown();             // 2nd floor
        elevator.displayCurrentFloor();
        elevator.goDown();             // 1st floor
        elevator.displayCurrentFloor();
    }
}

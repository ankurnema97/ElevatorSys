import controller.ElevatorController;
import enums.Direction;
import model.Elevator;
import model.ExternalRequest;
import strategy.NearestElevatorStrategy;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Elevator elevator1 = new Elevator(1, 0);
        Elevator elevator2 = new Elevator(2, 5);

        List<Elevator> elevatorList = Arrays.asList(elevator1, elevator2);

        ElevatorController elevatorController = new ElevatorController(elevatorList, new NearestElevatorStrategy());

        ExternalRequest request = new ExternalRequest(3, Direction.UP);

        elevatorController.submitExternalRequest(request);
    }
}
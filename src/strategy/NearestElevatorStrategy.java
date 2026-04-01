package strategy;

import model.Elevator;
import model.ExternalRequest;

import java.util.List;

public class NearestElevatorStrategy implements ElevatorSchedulingStrategy {


    @Override
    public Elevator selectElevator(List<Elevator> elevators, ExternalRequest request) {
        Elevator bestElevator = null;
        int minDistance = Integer.MAX_VALUE;

        for(Elevator elevator : elevators) {
            int distance = Math.abs(request.getSourceFloor() - elevator.getCurrentFloor());

            if (distance < minDistance) {
                minDistance = distance;
                bestElevator = elevator;
            }
        }

        return bestElevator;
    }
}



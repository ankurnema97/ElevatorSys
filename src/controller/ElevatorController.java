package controller;

import enums.Direction;
import model.Elevator;
import model.ExternalRequest;
import model.InternalRequest;
import strategy.ElevatorSchedulingStrategy;

import java.util.List;

public class ElevatorController {

    private List<Elevator> elevators;
    private ElevatorSchedulingStrategy strategy;

    public ElevatorController(List<Elevator> elevators, ElevatorSchedulingStrategy strategy) {
        this.elevators = elevators;
        this.strategy = strategy;
    }

    public void submitExternalRequest(ExternalRequest request) {
        Elevator elevator = strategy.selectElevator(elevators, request);

        System.out.println("Request assigned to elevator: " + elevator.getId());

        elevator.addRequest(request.getSourceFloor(), request.getDirection());
    }

    public void submitInternalRequest(Elevator elevator, InternalRequest request) {
        Direction direction = request.getDestinationFloor() > elevator.getCurrentFloor() ? Direction.UP : Direction.DOWN;
        elevator.addRequest(request.getDestinationFloor(), direction);
    }
}

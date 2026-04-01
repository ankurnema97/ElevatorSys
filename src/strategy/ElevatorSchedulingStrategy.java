package strategy;

import model.Elevator;
import model.ExternalRequest;

import java.util.List;

public interface ElevatorSchedulingStrategy {

    Elevator selectElevator(List<Elevator> elevators, ExternalRequest request);
}

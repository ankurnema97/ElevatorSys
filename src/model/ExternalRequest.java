package model;

import enums.Direction;

public class ExternalRequest {

    private int sourceFloor;
    private Direction direction;

    public ExternalRequest(int sourceFloor, Direction direction) {
        this.sourceFloor = sourceFloor;
        this.direction = direction;
    }

    public int getSourceFloor() {
        return this.sourceFloor;
    }

    public Direction getDirection() {
        return this.direction;
    }
}

package model;

import enums.Direction;

import java.util.PriorityQueue;

public class Elevator {

    private int id;
    private int currentFloor;
    private Direction direction;

    private PriorityQueue<Integer> upRequest;
    private PriorityQueue<Integer> downRequest;

    public Elevator(int id, int currentFloor) {
        this.id = id;
        this.currentFloor = currentFloor;
        this.direction = Direction.IDLE;

        this.upRequest = new PriorityQueue<>();
        this.downRequest = new PriorityQueue<>((a,b) -> b-a);
    }

    public void addRequest(int floor, Direction direction) {
        if (direction == Direction.UP) {
            upRequest.offer(floor);
        } else {
            downRequest.offer(floor);
        }
    }

    public void move() {

    }

    public int getId() {
        return id;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }
}

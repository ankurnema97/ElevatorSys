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
        while (true) {
            if (direction == Direction.UP) {
                processUpRequests();
            } else if (direction == Direction.DOWN) {
                processDownRequests();
            } else {
                if (!upRequest.isEmpty()) {
                    direction = Direction.UP;
                } else if (!downRequest.isEmpty()) {
                    direction = Direction.DOWN;
                }
            }

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public int getId() {
        return id;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    private void processUpRequests() {

        while (!upRequest.isEmpty()) {

            int nextFloor = upRequest.poll();

            moveFloorByFloor(currentFloor, nextFloor);

            currentFloor = nextFloor;
        }

        // After finishing UP → check DOWN
        if (!downRequest.isEmpty()) {
            direction = Direction.DOWN;
        } else {
            direction = Direction.IDLE;
        }
    }

    private void processDownRequests() {

        while (!downRequest.isEmpty()) {

            int nextFloor = downRequest.poll();

            moveFloorByFloor(currentFloor, nextFloor);

            currentFloor = nextFloor;
        }

        // After finishing DOWN → check UP
        if (!upRequest.isEmpty()) {
            direction = Direction.UP;
        } else {
            direction = Direction.IDLE;
        }
    }

    private void moveFloorByFloor(int start, int end) {

        if (start < end) {
            for (int i = start + 1; i <= end; i++) {
                System.out.println("Elevator " + id + " at floor " + i);
                sleep();
            }
        } else {
            for (int i = start - 1; i >= end; i--) {
                System.out.println("Elevator " + id + " at floor " + i);
                sleep();
            }
        }
    }

    private void sleep() {
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
             Thread.currentThread().interrupt();
        }
    }
}

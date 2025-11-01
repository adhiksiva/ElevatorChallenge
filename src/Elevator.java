import java.util.*;

public class Elevator {
    protected final int totalFloorCount;
    protected int currFloor;
    protected boolean doorClosed;
    Queue<Integer> requests = new LinkedList<>();
    boolean goingUp;
    Queue<Integer> oppositeRequests = new LinkedList<>();
    Queue<Integer> clickUp = new LinkedList<>();
    Queue<Integer> clickDown = new LinkedList<>();

    protected Elevator(int floors){
        if(floors<2){
            throw new IllegalArgumentException("A building must have at least 2 floors for an elevator");
        }
        totalFloorCount = floors;
        this.currFloor = 1;
        this.doorClosed = true;
        this.goingUp = true;
    }

    protected void closeDoor(){
        if(!doorClosed){
            doorClosed = true;
            System.out.println("Door closed");
        }
        else{
            System.out.println("Door already closed");
        }
    }

    protected void openDoor(){
        if(doorClosed){
            doorClosed = false;
            System.out.println("Door's opening");
        }
        else{
            System.out.println("Door's already open");
        }
    }

    protected void addRequest(int goToFloor){
        if(goToFloor <= 0 || goToFloor > totalFloorCount){
            System.out.println("Input a floor number between 1 and " + totalFloorCount + " inclusive");
            return;
        }
        if(!doorClosed){
            System.out.println("Close door before continuing to move floors");
            return;
        }
        if(goToFloor - currFloor == 0){
            System.out.println("Choose a different floor number, since you're already on this floor");
            return;
        }
        boolean whichWay = goToFloor > currFloor;
        if(requests.isEmpty() || whichWay == goingUp){
            requests.add(goToFloor);
            goingUp = whichWay;
            System.out.println("Going to " + goToFloor);

        }
        else{
            oppositeRequests.add(goToFloor);
            System.out.println("Request for floor " + goToFloor+ " added and will be taken care after the elevator finishes " +
                    "its current direction");
        }

    }
    protected void externalCall(int onFloor, boolean up){
        if(onFloor <= 0 || onFloor > totalFloorCount){
            System.out.println("Input a floor number between 1 and " + totalFloorCount + " inclusive");
            return;
        }
        if(onFloor == currFloor){
            System.out.println("You're on this floor already");
            openDoor();
            closeDoor();
            return;

        }
        if(up){
            clickUp.add(onFloor);
        }
        if(!up){
            clickDown.add(onFloor);
        }

    }
    protected void processAndTravel(){

        while(!requests.isEmpty()){
            List<Integer> sortByDir = new ArrayList<>(requests);
            if(goingUp){
                sortByDir.sort(Comparator.naturalOrder());
            }
            if(!goingUp){
                sortByDir.sort(Comparator.reverseOrder());
            }
            for(int stopFloor:sortByDir){
                while(currFloor!=stopFloor){
                    if(goingUp){
                        currFloor++;
                    }
                    else{
                        currFloor--;
                    }
                    if(goingUp && clickUp.contains(currFloor)){
                        System.out.println("Stopped on floor " + currFloor + " and continuing up");
                        openDoor();
                        closeDoor();
                        clickUp.remove(currFloor);
                    }
                    if(!goingUp && clickDown.contains(currFloor)){
                        System.out.println("Stopped on floor " + currFloor + " and continuing down");
                        openDoor();
                        closeDoor();
                        clickDown.remove(currFloor);
                    }
                }
                System.out.println("Desired floor reached: " + currFloor);
                openDoor();
                closeDoor();
            }
            requests.clear();
            if(!oppositeRequests.isEmpty() || (goingUp && !clickDown.isEmpty()) ||
                    (!goingUp && !clickUp.isEmpty())){
                goingUp = !goingUp;
                requests.addAll(oppositeRequests);
                oppositeRequests.clear();
                System.out.println("Processing the opposite direction requests");
                processAndTravel();
            }
        }
    }
}

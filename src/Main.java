public class Main {
        public static void main(String[] args) {
                Elevator elevator = new Elevator(10);
                System.out.println("Test 1: Request to go up");
                elevator.addRequest(5);
                elevator.processAndTravel();
                System.out.println("-------------------");

                System.out.println("Test 2: Request for the opposite direction of elevator");
                elevator.addRequest(3);
                elevator.addRequest(8);
                elevator.processAndTravel();
                System.out.println("--------------------");

                System.out.println("Test 3: Calls from outside the elevator");
                elevator.externalCall(4, true);
                elevator.externalCall(9, false);
                elevator.addRequest(10);
                elevator.processAndTravel();
                System.out.println("--------------------");


                System.out.println("Test 4: Elevator's going up, but external request for elevator to go down");
                elevator.addRequest(4);
                elevator.addRequest(8);
                elevator.externalCall(5, false);
                elevator.processAndTravel();
                System.out.println("--------------------");


                System.out.println("Test 5: Check the lowest and highest floors");
                elevator.addRequest(1);
                elevator.processAndTravel();
                elevator.addRequest(10);
                elevator.processAndTravel();
                System.out.println("Done with all tests");
        }
}

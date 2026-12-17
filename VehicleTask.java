package inheritance_homework;

class Car {
    private int passengerCount;
    private char engineType;

    public Car(int passengerCount, char engineType) {
        setPassengerCount(passengerCount);
        setEngineType(engineType);
    }

    public int getPassengerCount() {
        return passengerCount;
    }

    public void setPassengerCount(int passengerCount) {
        if (passengerCount < 2) {
            this.passengerCount = 2;
        } else {
            this.passengerCount = passengerCount;
        }
    }

    public char getEngineType() {
        return engineType;
    }

    public void setEngineType(char engineType) {
        if ((engineType >= 'a' && engineType <= 'z') || (engineType >= 'A' && engineType <= 'Z')) {
            this.engineType = engineType;
        } else {
            System.out.println("Invalid engineType: " + engineType + ". Expected a letter (a-z, A-Z). Setting default 'A'.");
            this.engineType = 'A';
        }
    }
}

class Truck extends Car {
    private int capacity;

    public Truck(int passengerCount, char engineType) {
        super(passengerCount, engineType);
        this.capacity = 0;
    }

    public Truck(int passengerCount, char engineType, int capacity) {
        super(passengerCount, engineType);
        setCapacity(capacity);
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        if (capacity < 0) {
            this.capacity = 0;
        } else {
            this.capacity = capacity;
        }
    }
}

public class VehicleTask {
    public static void main(String[] args) {
        Car car = new Car(1, 'V'); // passengerCount-ը կդառնա 2, քանի որ < 2 է
        System.out.println("Car -> passengers: " + car.getPassengerCount() + ", engine: " + car.getEngineType());

        Truck truck1 = new Truck(3, 'D'); // capacity-ն լռելյայն 0 է
        System.out.println("Truck 1 -> passengers: " + truck1.getPassengerCount()
                + ", engine: " + truck1.getEngineType()
                + ", capacity: " + truck1.getCapacity());

        Truck truck2 = new Truck(2, 'E', 5000);
        System.out.println("Truck 2 -> passengers: " + truck2.getPassengerCount()
                + ", engine: " + truck2.getEngineType()
                + ", capacity: " + truck2.getCapacity());
    }
}

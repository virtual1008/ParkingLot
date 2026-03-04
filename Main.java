import java.util.Optional;

import entities.ParkingFloor;
import entities.ParkingSpot;
import entities.ParkingTicket;
import strategy.fee.VehicleBasedFeeStrategy;
import vehicle.Bike;
import vehicle.Car;
import vehicle.Truck;
import vehicle.Vehicle;
import vehicle.VehicleSize;

public class Main {
    public static void main(String[] args) {
        ParkingLot parkingLot = ParkingLot.getInstance();

        ParkingFloor floor1 = new ParkingFloor(1);
        floor1.addSpot(new ParkingSpot("F-1-S-1",VehicleSize.LARGE));
        floor1.addSpot(new ParkingSpot("F-1-S-2",VehicleSize.MEDIUM));
        floor1.addSpot(new ParkingSpot("F-1-S-3",VehicleSize.SMALL));

        ParkingFloor floor2 = new ParkingFloor(2);
        floor1.addSpot(new ParkingSpot("F-2-S-1",VehicleSize.LARGE));
        floor1.addSpot(new ParkingSpot("F-2-S-2",VehicleSize.MEDIUM));
        floor1.addSpot(new ParkingSpot("F-2-S-3",VehicleSize.SMALL));

        parkingLot.addFloor(floor1);
        parkingLot.addFloor(floor2);

        parkingLot.setFeeStrategy(new VehicleBasedFeeStrategy());

        System.out.println("\n--- Vehicle Entries ---");
        floor1.displayAvailability();
        floor2.displayAvailability();


        Vehicle bike = new Bike("B-123");
        Vehicle car = new Car("C-456");
        Vehicle truck = new Truck("T-789");

        Optional<ParkingTicket> bikeTickeOptional = parkingLot.parkVehicle(bike);
         Optional<ParkingTicket> carTicketOpt = parkingLot.parkVehicle(car);

        Optional<ParkingTicket> truckTicketOpt = parkingLot.parkVehicle(truck);

        System.out.println("\n--- Availability after parking ---");
        floor1.displayAvailability();
        floor2.displayAvailability();


         Vehicle car2 = new Car("C-999");
        Optional<ParkingTicket> car2TicketOpt = parkingLot.parkVehicle(car2);

        // 4. Simulate a vehicle entry that fails (no available spots)
        Vehicle bike2 = new Bike("B-000");
        Optional<ParkingTicket> failedBikeTicketOpt = parkingLot.parkVehicle(bike2);

        // 5. Simulate vehicle exits and fee calculation
        System.out.println("\n--- Vehicle Exits ---");

        if (carTicketOpt.isPresent()) {
            Optional<Double> feeOpt = parkingLot.unparkVehicle(car.getLicenseNumber());
            feeOpt.ifPresent(fee -> System.out.printf("Car C-456 unparked. Fee: $%.2f\n", fee));
        }

        System.out.println("\n--- Availability after one car leaves ---");
        floor1.displayAvailability();
        floor2.displayAvailability();
    }
}

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ParkingSpot compactSpot = new ParkingSpot("S1", SpotType.COMPACT);
        ParkingSpot secondSpot = new ParkingSpot("S2", SpotType.COMPACT);

        ParkingLot parkingLot =
                new ParkingLot(java.util.List.of(compactSpot, secondSpot));


        Vehicle car = new Vehicle("ABC-123", VehicleType.CAR);

        ParkingSpot parkedAt = parkingLot.parkVehicle(car);

        System.out.println(parkedAt == null ? "No spot available" : "Parked at " + parkedAt.getId());



    }
}
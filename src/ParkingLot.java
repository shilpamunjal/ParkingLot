import java.util.ArrayList;
import java.util.List;

public class ParkingLot {
    private final List<ParkingSpot> spots;

    public ParkingLot(List<ParkingSpot> spots) {
        this.spots = new ArrayList<>(spots);
    }

    public ParkingSpot parkVehicle(Vehicle vehicle) {
        if (isVehicleAlreadyParked(vehicle.getLicensePlate())) {
            return null;
        }
        for (ParkingSpot spot : spots) {
            if (spot.park(vehicle)) {
                return spot;
            }
        }

        return null; // No suitable spot is available
    }

    public boolean isVehicleAlreadyParked(String licensePlate) {
        for (ParkingSpot spot : spots) {
            if (!spot.isFree()
                    && spot.getParkedVehicle().getLicensePlate().equals(licensePlate)) {
                return true;
            }
        }
        return false;
    }
}

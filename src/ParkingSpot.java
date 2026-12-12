public class ParkingSpot {
    private final String id;
    private final SpotType type;
    private Vehicle parkedVehicle;
    public ParkingSpot(String id, SpotType type) {
        this.id = id;
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public Vehicle getParkedVehicle() {
        return parkedVehicle;
    }

    public boolean isFree() {
        return parkedVehicle == null;
    }

    public boolean canFit(Vehicle vehicle) {
        if (!isFree()) {
            return false;
        }

        if (vehicle.getType() == VehicleType.MOTORCYCLE) {
            return true;
        }

        if (vehicle.getType() == VehicleType.CAR) {
            return type == SpotType.COMPACT || type == SpotType.LARGE;
        }

        if (vehicle.getType() == VehicleType.TRUCK) {
            return type == SpotType.LARGE;
        }

        return false;
    }
    // Tries to park the vehicle in this spot.
    // Returns true if it succeeds; false if the spot is occupied or too small.
    public boolean park(Vehicle vehicle) {
        if (!canFit(vehicle)) {
            return false;
        }
        // Store the vehicle in this spot
        parkedVehicle = vehicle;
        return true;
    }
  // Free the Spot when vehicle leaves
    public void removeVehicle() {
        parkedVehicle = null;
    }
}

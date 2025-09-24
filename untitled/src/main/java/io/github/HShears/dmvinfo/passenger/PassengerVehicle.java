package io.github.HShears.dmvinfo.passenger;

import io.github.HShears.dmvinfo.Vehicle;
import io.github.HShears.dmvinfo.VehicleTypes;

public abstract class PassengerVehicle extends Vehicle {
    private final Makes make;

    public PassengerVehicle(String vin, int manufactureYear, Makes make) {
        super(vin, manufactureYear, VehicleTypes.PASSENGER);
        this.make = make;
    }
}

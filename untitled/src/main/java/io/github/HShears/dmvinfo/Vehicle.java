package io.github.HShears.dmvinfo;

public abstract class Vehicle {
    private final String vin;
    private final int manufactureYear;
    private final VehicleTypes vehichleType;

    public Vehicle (String vin, int manufactureYear, VehicleTypes vehicleType) {
        this.vin = vin;
        this.manufactureYear = manufactureYear;
        this.vehichleType = vehicleType;
    }
    public String getVin() {
        return vin;
    }
    public int getManufactureYear() {
        return manufactureYear;
    }
    public VehicleTypes getVehichleType() {
        return vehichleType;
    }
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("vehicle information:\n");
        sb.append("\t").append("VIN: ").append(vin).append("\n");
        sb.append("\t").append("Manufacture Year: ").append(manufactureYear).append("\n");
        sb.append("\t").append("Vehicle Type: ").append(vehichleType).append("\n");
        return sb.toString();
    }
}

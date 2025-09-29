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
        sb.append("VIN: ").append(vin).append("\n");
        sb.append("Manufacture Year: ").append(manufactureYear).append("\n");
        sb.append("Vehicle Type: ").append(vehichleType).append("\n");
        return sb.toString();
    }


    protected int toString(int tabLevel, StringBuilder sb) {
        String tabs = "\t".repeat(tabLevel);
        sb.append(tabs)
                .append("Vehicle information:\n");
        tabLevel++;
        tabs = "\t".repeat(tabLevel);
        sb.append(tabs)
                .append("VIN: ")
                .append(vin)
                .append("\n");
        sb.append(tabs)
                .append("Manufacture Year: ")
                .append(manufactureYear)
                .append("\n");
        sb.append(tabs)
                .append("Vehicle Type: ")
                .append(vehichleType)
                .append("\n");
        return tabLevel+1;

    }
}

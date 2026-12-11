public class Vehicle {
    private String plateNumber;
    private String vehicleType;
    private String size;

    public Vehicle(String plateNumber, String vehicleType, String size) {
        this.plateNumber = plateNumber;
        this.vehicleType = vehicleType;
        this.size = size;
    }

    public String getPlateNumber() { return plateNumber; }
    public String getVehicleType() { return vehicleType; }
    public String getSize() { return size; }
    public void updateVehicleInfo(String vehicleType, String size) {
        this.vehicleType = vehicleType;
        this.size = size;
    }
    public void registerVehicle() { }
}

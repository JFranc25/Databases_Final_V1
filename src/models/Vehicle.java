package models;

public class Vehicle {
    private int vehicleId;
    private String make;
    private String model;
    private String type;
    private double price;
    private String status;

    public Vehicle(int vehicleId, String make, String model, String type, double price, String status) {
        this.vehicleId = vehicleId;
        this.make = make;
        this.model = model;
        this.type = type;
        this.price = price;
        this.status = status;
    }

    public int getVehicleId() { return vehicleId; }
    public String getMake() { return make; }
    public String getModel() { return model; }
    public String getType() { return type; }
    public double getPrice() { return price; }
    public String getStatus() { return status; }
}
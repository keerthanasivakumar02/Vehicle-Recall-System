package model;

public class Recall {
    private int id;
    private Vehicle vehicle;
    private String issue;

    public Recall(int id, Vehicle vehicle, String issue) {
        this.id = id;
        this.vehicle = vehicle;
        this.issue = issue;
    }

    public int getId() {
        return id; }
    public Vehicle getVehicle() {
        return vehicle; }
    public String getIssue() {
        return issue; }

    @Override
    public String toString() {
        return "Recall ID: " + id +
                ", Manufacturer: " + vehicle.getManufacturer().getName() +
                ", Model: " + vehicle.getModel() +
                ", Year: " + vehicle.getYear() +
                ", Issue: " + issue;
    }
}
package model;

public class Vehicle {
    private int id;
    private String model;
    private int year;
    private Manufacturer manufacturer;

    public Vehicle(int id,String model, int year, Manufacturer manufacturer){
        this.id = id;
        this.model = model;
        this.year = year;
        this.manufacturer=manufacturer;
    }

    public int getId() {
        return id;
    }

    public int getYear() {
        return year;
    }

    public Manufacturer getManufacturer() {
        return manufacturer;
    }

    public String getModel() {
        return model;
    }
}

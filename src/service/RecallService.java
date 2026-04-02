package service;

import model.*;
import java.util.*;

public class RecallService {
    private List<Recall> list = new ArrayList<>();

    public void addRecall(Recall r) {
        for (Recall rec : list) {
            if (rec.getVehicle().getModel().equalsIgnoreCase(r.getVehicle().getModel()) &&
                    rec.getVehicle().getManufacturer().getName().equalsIgnoreCase(r.getVehicle().getManufacturer().getName()) &&
                    rec.getVehicle().getYear() == r.getVehicle().getYear() &&
                    rec.getIssue().equalsIgnoreCase(r.getIssue())) {

                System.out.println("Duplicate recall!");
                return;
            }
        }
        list.add(r);
        System.out.println("Added successfully!");
    }

    public void viewAll() {
        if (list.isEmpty()) {
            System.out.println("No data.");
            return;
        }
        for (Recall r : list) {
            System.out.println(r);
        }
    }

    public void searchByManufacturer(String name) {
        for (Recall r : list) {
            if (r.getVehicle().getManufacturer().getName().equalsIgnoreCase(name)) {
                System.out.println(r);
            }
        }
    }

    public void searchByModel(String model) {
        for (Recall r : list) {
            if (r.getVehicle().getModel().equalsIgnoreCase(model)) {
                System.out.println(r);
            }
        }
    }

    public void filterByYear(int year) {
        for (Recall r : list) {
            if (r.getVehicle().getYear() == year) {
                System.out.println(r);
            }
        }
    }
}
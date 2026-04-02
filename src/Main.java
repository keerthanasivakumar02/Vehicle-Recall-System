import model.*;
import service.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RecallService service = new RecallService();

        while (true) {
            System.out.println("\n1.Add 2.View 3.Search Manufacturer 4.Search Model 5.Filter Year 6.Exit");
            int ch = sc.nextInt(); sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Manufacturer ID: ");
                    int mid = sc.nextInt(); sc.nextLine();
                    System.out.print("Name: ");
                    String mname = sc.nextLine();
                    System.out.print("Country: ");
                    String country = sc.nextLine();

                    Manufacturer m = new Manufacturer(mid, mname, country);

                    System.out.print("Vehicle ID: ");
                    int vid = sc.nextInt(); sc.nextLine();
                    System.out.print("Model: ");
                    String model = sc.nextLine();
                    System.out.print("Year: ");
                    int year = sc.nextInt(); sc.nextLine();

                    Vehicle v = new Vehicle(vid, model, year, m);

                    System.out.print("Recall ID: ");
                    int rid = sc.nextInt(); sc.nextLine();
                    System.out.print("Issue: ");
                    String issue = sc.nextLine();

                    Recall r = new Recall(rid, v, issue);
                    service.addRecall(r);
                    break;

                case 2:
                    service.viewAll();
                    break;

                case 3:
                    System.out.print("Enter Manufacturer: ");
                    service.searchByManufacturer(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Enter Model: ");
                    service.searchByModel(sc.nextLine());
                    break;

                case 5:
                    System.out.print("Enter Year: ");
                    service.filterByYear(sc.nextInt());
                    break;

                case 6:
                    return;
            }
        }
    }
}
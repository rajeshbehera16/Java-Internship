// Define a class called Vehicle which will represent name, fueltype, milage and price. Define a class called Showroom and create 3 object of Vehicle class and print the informaton of Vehicle and display on road price of each Vehicle with GST 17%.
class Vehicle {
    String name;
    String fuelType;
    double mileage;
    double price;

    public Vehicle(String name, String fuelType, double mileage, double price) {
        this.name = name;
        this.fuelType = fuelType;
        this.mileage = mileage;
        this.price = price;
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Fuel Type: " + fuelType);
        System.out.println("Mileage: " + mileage + " km/l");
        System.out.println("Price: ₹" + price);
        System.out.println("On Road Price (with 17% GST): ₹" + calculateOnRoadPrice());
        System.out.println("---------------------------");
    }

    public double calculateOnRoadPrice() {
        return price + (price * 0.17);
    }
}
public class Showroom {
    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("Maruti Swift", "Petrol", 21.2, 600000);
        Vehicle v2 = new Vehicle("Hyundai Creta", "Diesel", 19.0, 1000000);
        Vehicle v3 = new Vehicle("Tata Nexon", "Electric", 0, 1500000); 
        v1.displayInfo();
        v2.displayInfo();
        v3.displayInfo();
    }
}   

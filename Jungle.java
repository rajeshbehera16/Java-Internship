
// Define class called Snake to represent name, type, habitat & it's size. Define a class called Jungle to create 3 object of Snake class to display their information.
// Snake class
class Snake {
    // Data members
    String name;
    String type;
    String habitat;
    double size;

    // Constructor
    Snake(String name, String type, String habitat, double size) {
        this.name = name;
        this.type = type;
        this.habitat = habitat;
        this.size = size;
    }

    // Method to display snake information
    void displayInfo() {
        System.out.println("Name     : " + name);
        System.out.println("Type     : " + type);
        System.out.println("Habitat  : " + habitat);
        System.out.println("Size     : " + size + " meters");
        System.out.println("---------------------------");
    }
}

// Jungle class
public class Jungle {
    public static void main(String[] args) {

        // Creating 3 Snake objects
        Snake s1 = new Snake("Cobra", "Venomous", "Forests", 2.5);
        Snake s2 = new Snake("Python", "Non-Venomous", "Rainforest", 5.8);
        Snake s3 = new Snake("Viper", "Venomous", "Grasslands", 1.8);

        // Displaying information
        s1.displayInfo();
        s2.displayInfo();
        s3.displayInfo();
    }
}
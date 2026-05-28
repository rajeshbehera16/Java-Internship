// Represent states of India with state name, cm name, population and covid patient numbers, if number of covid patient is more than 20000 then state in Red Zone,  if it is more than 10000 but less than 20000 then orange zone, else green zone.
import java.util.Scanner;
class State {
    String stateName;
    String cmName;
    int population;
    int covidPatients;
    String zone;
    public State(String stateName, String cmName, int population, int covidPatients) {
        this.stateName = stateName;
        this.cmName = cmName;
        this.population = population;
        this.covidPatients = covidPatients;
        if (covidPatients > 20000) {
            this.zone = "Red Zone";
        } else if (covidPatients > 10000) {
            this.zone = "Orange Zone";
        } else {
            this.zone = "Green Zone";
        }
    }
    public void displayInfo() {
        System.out.println("State Name: " + stateName);
        System.out.println("CM Name: " + cmName);
        System.out.println("Population: " + population);
        System.out.println("Covid Patients: " + covidPatients);
        System.out.println("Zone: " + zone);
        System.out.println("---------------------------");
    }
}
public class StateInfo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter state name: ");
        String stateName = sc.nextLine();
        System.out.print("Enter CM name: ");
        String cmName = sc.nextLine();
        System.out.print("Enter population: ");
        int population = sc.nextInt();
        System.out.print("Enter number of covid patients: ");
        int covidPatients = sc.nextInt();
        State state = new State(stateName, cmName, population, covidPatients);
        System.out.println("\nState Information:");
        state.displayInfo();
        sc.close();
    }
}   

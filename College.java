// // Define student class to define name,regd no,branch,sem , mark of 3 papper . define a class called college to create object of student class and print information of student and print avg mark.
// import java.util.Scanner;
// class Student {
//     String name;
//     String regdNo;
//     String branch;
//     int sem;
//     int mark1;
//     int mark2;
//     int mark3;  
//     public Student(String name, String regdNo, String branch, int sem, int mark1, int mark2, int mark3) {
//         this.name = name;
//         this.regdNo = regdNo;
//         this.branch = branch;
//         this.sem = sem;
//         this.mark1 = mark1;
//         this.mark2 = mark2;
//         this.mark3 = mark3;
//     }
//     public double calculateAverage() {
//         return (mark1 + mark2 + mark3) / 3.0;
//     }
// }
// public class College {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter student name: ");
//         String name = sc.nextLine();
//         System.out.print("Enter registration number: ");
//         String regdNo = sc.nextLine();
//         System.out.print("Enter branch: ");
//         String branch = sc.nextLine();  
//         System.out.print("Enter semester: ");
//         int sem = sc.nextInt();
//         System.out.print("Enter marks for paper 1: ");
//         int mark1 = sc.nextInt();
//         System.out.print("Enter marks for paper 2: ");
//         int mark2 = sc.nextInt();
//         System.out.print("Enter marks for paper 3: ");
//         int mark3 = sc.nextInt();
//         Student student = new Student(name, regdNo, branch, sem, mark1, mark2, mark3);
//         System.out.println("\nStudent Information:");
//         System.out.println("Name: " + student.name);
//         System.out.println("Registration Number: " + student.regdNo);
//         System.out.println("Branch: " + student.branch);
//         System.out.println("Semester: " + student.sem);
//         System.out.println("Marks: " + student.mark1 + ", " + student.mark2 + ", " + student.mark3);
//         System.out.println("Average Marks: " + student.calculateAverage());
//         sc.close();
//     }
// }   
class Student {
    String name;
    String regdNo;
    String branch;
    int sem;
    int mark1;
    int mark2;
    int mark3;  
    public Student(String name, String regdNo, String branch, int sem, int mark1, int mark2, int mark3) {
        this.name = name;
        this.regdNo = regdNo;
        this.branch = branch;
        this.sem = sem;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
        
    }
    public double calculateAverage() {
        return (mark1 + mark2 + mark3) / 3.0;
    }

    public String getRegdNo() {
        return regdNo;
    }

    public String getName() {
        return name;
    }

    public String getBranch() {
        return branch;
    }

    public int getSem() {
        return sem;
    }
}
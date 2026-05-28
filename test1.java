// class  A will perform addition and subtraction of 2 numbers but the numbers must be given from class B.
import java.util.Scanner;
class A {
    int num1;
    int num2;
    public A(int num1, int num2) {
        this.num1 = num1;
        this.num2 = num2;   
    }
    public void performOperations() {
        int sum = num1 + num2;
        int difference = num1 - num2;
        System.out.println("Sum: " + sum);
        System.out.println("Difference: " + difference);
    }
}
public class test1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();
        A a = new A(num1, num2);
        a.performOperations();
        sc.close();
    }   
}
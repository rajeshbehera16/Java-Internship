// Perform  addition of two numbers in class F, but the numbers are stored in class E. using object
class E {
    int num1 =20;
    int num2=30;
};
class F{
    public static void main(String[] args) {
        E obj = new E();
        int sum = obj.num1 + obj.num2;
        System.out.println("The sum of num1 and num2 is: " + sum);
    }
}

   
    


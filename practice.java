// // // WAP to draw your name in a diagonal manner as:
// // // 	R
// // // 		A	
// // // 			J	
// // // 				E
// // // 					S	
// // // 						H
// // // 	Each letter should appear a tab space in the next line.
// // // public class practice {
// // //     public static void main(String[] args) {
// // //         String name = "RAJESH";
// // //         for (int i = 0; i < name.length(); i++) {
// // //             for (int j = 0; j < i; j++) {
// // //                 System.out.print("\t"); // Print a tab space
// // //             }
// // //             System.out.println(name.charAt(i)); // Print the current character
// // //         }
// // //     }
    
// // // }


// // // 2. Draw a multiplcation of table of a number(say numner is 3) given from keyboard and the output should be displayed as given below  :
// // // 3	6	9	.....	30
// // // 1	2	3	.....	10
// // // 3	3	3	.....	3
// // //   a) By using maximun 2 loop
// // //   b) By using maximun 1 loop
// // // import java.util.Scanner;
// // // public class practice {
// // //     public static void main(String[] args) {
// // //         Scanner sc = new Scanner(System.in);
// // //         System.out.print("Enter a number: ");
// // //         int number = sc.nextInt();  
// // //         // a) Using maximum 2 loops
// // //         System.out.println("Using maximum 2 loops:");
// // //         for (int i = 1; i <= 10; i++) {
// // //             for (int j = 1; j <= 3; j++) {
// // //                 System.out.print(number * j * i + "\t");
// // //             }
// // //             System.out.println();
// // //         }   
// // //         // b) Using maximum 1 loop
// // //         System.out.println("Using maximum 1 loop:");
// // //         for (int i = 1; i <= 10; i++) {
// // //             System.out.print((number * 1 * i) + "\t" + (number * 2 * i) + "\t" + (number * 3 * i) + "\t");
// // //             System.out.println();
// // //         }
// // //         sc.close();
// // //     }
// // // }
// // // 3. WAP to add sum of digits of a number given from keyboard.
// // // import java.util.Scanner;
// // // public class practice {
// // //     public static void main(String[] args) {
// // //         Scanner sc = new Scanner(System.in);
// // //         System.out.print("Enter a number: ");
// // //         int number = sc.nextInt();
// // //         int sumOfDigits = 0;
// // //         while (number > 0) {
// // //             int digit = number % 10; // Get the last digit
// // //             sumOfDigits += digit; // Add the digit to the sum
// // //             number /= 10; // Remove the last digit
// // //         }
// // //         System.out.println("The sum of the digits is: " + sumOfDigits);
// // //         sc.close();
// // //     }
// // // }
// // // 4. WAP to reverse a number and find out the number is palindrome or not.

// // // import java.util.Scanner;
// // // public class practice {
// // //     public static void main(String[] args) {
// // //         Scanner sc = new Scanner(System.in);
// // //         System.out.print("Enter a number: ");
// // //         int number = sc.nextInt();
// // //         int originalNumber = number; // Store the original number for palindrome check
// // //         int reversedNumber = 0;
// // //         while (number > 0) {
// // //             int digit = number % 10; // Get the last digit
// // //             reversedNumber = reversedNumber * 10 + digit; // Build the reversed number
// // //             number /= 10; // Remove the last digit
// // //         }
// // //         System.out.println("Reversed number: " + reversedNumber);
// // //         if (originalNumber == reversedNumber) {
// // //             System.out.println("The number is a palindrome.");
// // //         } else {
// // //             System.out.println("The number is not a palindrome.");
// // //         }
// // //         sc.close();
// // //     }
// // // }

// // // 5. WAP to add the elements of 1st and 2nd array and store the value in 3rd array.
// // // 	a) 1st and 2nd array must be of same size.
// // // 	// b) 1st and 2nd array must be of dissimilar size.
// // import java.util.Scanner;
// // public class practice {
// //     public static void main(String[] args) {
// //         Scanner sc = new Scanner(System.in);
// //         System.out.print("Enter the size of the first array: ");
// //         int size1 = sc.nextInt();
// //         int[] array1 = new int[size1];
// //         System.out.println("Enter elements of the first array:");
// //         for (int i = 0; i < size1; i++) {
// //             array1[i] = sc.nextInt();       
// //         }
// //         System.out.print("Enter the size of the second array: ");
// //         int size2 = sc.nextInt();
// //         int[] array2 = new int[size2];
// //         System.out.println("Enter elements of the second array:");
// //         for (int i = 0; i < size2; i++) {
// //             array2[i] = sc.nextInt();
// //         }
// //         int maxSize = Math.max(size1, size2);
// //         int[] resultArray = new int[maxSize];
// //         for (int i = 0; i < maxSize; i++) { 
// //             int value1 = (i < size1) ? array1[i] : 0; // Get value from array1 or 0 if out of bounds
// //             int value2 = (i < size2) ? array2[i] : 0; // Get value from array2 or 0 if out of bounds
// //             resultArray[i] = value1 + value2; // Add the values and store in resultArray
// //         }
// //         System.out.println("Resultant array after addition:");
// //         for (int i = 0; i < maxSize; i++) {
// //             System.out.print(resultArray[i] + "\t");
// //         }
// //         sc.close(); 
// //     }
// // }
// // 6. Find out the largest and smallest value of an array.
// import java.util.Scanner;
// public class practice {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter the size of the array: ");
//         int size = sc.nextInt();
//         int[] array = new int[size];
//         System.out.println("Enter elements of the array:");
//         for (int i = 0; i < size; i++) {
//             array[i] = sc.nextInt();
//         }
//         int largest = array[0]; // Initialize largest to the first element
//         int smallest = array[0]; // Initialize smallest to the first element
//         for (int i = 1; i < size; i++) {
//             if (array[i] > largest) {
//                 largest = array[i]; // Update largest if current element is greater
//             }
//             if (array[i] < smallest) {
//                 smallest = array[i]; // Update smallest if current element is smaller
//             }
//         }
//         System.out.println("Largest value in the array: " + largest);
//         System.out.println("Smallest value in the array: " + smallest);
//         sc.close();
//     }
// }

 
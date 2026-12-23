package dsa_with_babar;
import java.util.Scanner;
public class lecture_2 {
    public static void main(String[] args) {
        // take 2 input multiply them and print
       /*
        System.out.println("Enter 1st number: ");
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        System.out.println("Enter 2nd number: ");
        int n2 = sc.nextInt();
        System.out.println("The multiplication of both number is: " + n1*n2);

        */

        //Print perimeter of a triangle
        /*
        System.out.println("Enter number 1 for scalane triangle 2 for isosceles triangle and 3 for equilateral triangle: ");
        Scanner sc = new Scanner(System.in);
        int type = sc.nextInt();
        if(type==1){
            System.out.println("You want to calculate perimeter of Scalane Triangle: ");
            System.out.println("Enter the length of side a ");
            int a = sc.nextInt();
            System.out.println("Enter the length of side b ");
            int b = sc.nextInt();
            System.out.println("Enter the length of side c ");
            int c = sc.nextInt();
            System.out.println("Perimeter is: " + (a+b+c));
        }
        if(type==2){
            System.out.println("you have choosed isosceles triangle: ");
            System.out.println("Enter the length of side which are equal ");
            int equal_sides = sc.nextInt();
            System.out.println("Enter the length of side which are different ");
            int diff_side = sc.nextInt();
            System.out.println("Perimeter is: " + ((2*equal_sides)+diff_side));
        }
        if(type==3){
            System.out.println("You have chhosed equilateral triangle: ");
            System.out.println("Enter the length of side ");
            int side = sc.nextInt();
            System.out.println("Perimeter is: " + 3*side);
        }
        else{
            System.out.println("You have choosed invalid number for triangle types.");
        }

         */

        /*

        //Find and print simple interest

        System.out.println("Enter the principal amount: ");
        Scanner sc = new Scanner(System.in);
        int p = sc.nextInt();
        int rate = 2;
        System.out.println("Enter how many year you want money: ");
        int time = sc.nextInt();
        System.out.println("The S.I is:" + (p*rate*time)/100 );



        //Find and print compound interest
        //formula of C.I = CI = P(1 + R/100)^t − P
        double amount = Math.pow((1+((double) rate /100)),time)*p;
        System.out.println("The C.I is: " + (amount -p));

         */

        /*

        //Print counting from N to 1
        System.out.println("Enter the number from where you want to print the counting backward to 1: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = n; i > 0 ; i--) {
            System.out.println(i);
        }

         */

        /*
        //Print factorial of a number
        System.out.println("Enter  the number which factorial you want to calculate: ");
        Scanner sc = new Scanner(System.in);
        int  n = sc.nextInt();
        int factorial = 1;
        for(int i = n ; i > 0 ; i--){
            factorial*=i;
        }
        System.out.println("Factorial is: " + factorial);

         */

        /*

        //check the number is prime or not
        System.out.println("Enter the number you want to check that it is prime or not: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count=0;
        if(n==0 || n==1){
            System.out.println("Not a prime number");
            return;
        }

        for(int i =2; i<=(n/2); i++){
            if(n%i==0) {
                count ++;
                break;
            }
        }
        if(count==0){
            System.out.println("This is a prime number.");
        }
        else{
            System.out.println("This is not a prime number.");
        }

         */

        //Print  the max of two number
        System.out.println("Enter the 1st number: ");
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        System.out.println("Enter the number 2nd: ");
        int n2 = sc.nextInt();
        if(n1==n2){
            System.out.println("Both number is equal");
            return;
        }
        if(n1>n2){
            System.out.println("1st Number is greater which is " + n1);
        }
        else{
            System.out.println("2nd number is greater which is " + n2);
        }



    }
}

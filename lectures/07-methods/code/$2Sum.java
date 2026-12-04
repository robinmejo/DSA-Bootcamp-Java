import java.util.Scanner;

public class $2Sum {
    public static void main(String[] args) {
        //sum();

      /*   int sum2=sum2();
        System.out.println("Sum2 is :"+sum2); */

        int sum3=sum3(12,231 );
        System.out.println("Sum 3 is "+sum3);
    }

    //Synthax

    /*

    Access modifier return_type name(arguements){
    // body 

    return statement
    }
    */

    static void sum(){
        Scanner in=new Scanner(System.in);
        System.out.print("Enter the number one: ");
        int num1=in.nextInt();
        System.out.print("Enter the second number: ");
        int num2=in.nextInt();
        int sum=num1+num2;
        System.out.println("The Sum = "+sum); 
    }

    static int sum2(){
        Scanner in=new Scanner(System.in);
        System.out.print("Enter the number one: ");
        int num1=in.nextInt();
        System.out.print("Enter the second number: ");
        int num2=in.nextInt();
        int sum=num1+num2;
        return sum;

        // System.out.println("This will never execute becomes unreachable statement");
    }

    static int sum3(int a, int b){
        int sum=a+b;
        return sum;
    }

    // if u put return it means function ends important point
}       

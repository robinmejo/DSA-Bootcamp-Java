import java.util.Scanner;

public class $12Questions {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        // System.out.print("Enter number to check true or false for prime or not: ");
        // int n = in.nextInt();
        System.out.println(isPrime(12));

       for(int i=100;i<1000;i++){
            if(isArmstrong(i)){
                System.out.print(i+" ");
            }
       }
    }   
    /*
     * 1. What is a prime number?
     * A prime number is a number that:
     * - Is greater than 1.
     * - Is divisible only by 1 and itself.
     */

    static boolean isPrime(int n){
       if(n<=1){
        return false;
       }
       int c=2;
       while(c*c<=n){
            if(n%c==0){
                return false;
            }
            c++;
       }
       return c*c>n;
    }

    //Print all the 3 digit armstrong numbers
    static boolean isArmstrong(int n){
        int original =n;
        int digits = String.valueOf(n).length();
        int sum=0;
        while (n>0) {
            int rem=n%10;
            int power=(int)Math.pow(rem, digits);
            sum+=power;
            n=n/10;
        }
        return sum==original;

    }
}

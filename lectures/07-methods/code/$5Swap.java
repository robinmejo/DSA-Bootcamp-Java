public class $5Swap {
    public static void main(String[] args) {
        int a=10;
        int b=12;
        
        // //Swap numbers code

        // int temp=a;
        // a=b;
        // b=temp;

        swap(a, b);
        
        System.out.println("A: "+a+" ,B: "+b);

        //same thing we will do in function below
    }

    static void swap(int a, int b){
        int temp=a;
        a=b;
        b=temp;
        System.out.println("a is "+a+" b is "+b);
    }

    // Q: wiill it swap or not 

    // it wont swap 
}

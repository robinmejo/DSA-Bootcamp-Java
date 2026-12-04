import java.util.Arrays;

public class $10VarArgs {
    public static void main(String[] args) {
        fun(1,2,1231231,23,12312312,1231231,12311,45,35,5656);
        multiple(323, 342,"Robin","Sijo","Robin","Sijo" ,"Robin","Sijo" ,"Robin","Sijo"  );
        //Ambiguity important thing see it
        // Error: The method demo(int[]) is ambiguous for the type $10VarArgs
        demo();
    }

    static void fun(int ...v){
        System.out.println(Arrays.toString(v));
    }

    static void multiple(int a, int b,String ...v){
        System.out.println("Sum is "+(a+b));
        System.out.println(Arrays.toString(v));
    }

    static void errorCode(int a,String ...v, int b){
        //Error: The variable argument type String of the method errorCode must be the last parameter
        System.out.println(Arrays.toString(v));
    }


  
    
    static void demo(int ...v){
        System.out.println(Arrays.toString(v));
    }

    static void demo(String ...v){
        System.out.println(Arrays.toString(v));
    }




}

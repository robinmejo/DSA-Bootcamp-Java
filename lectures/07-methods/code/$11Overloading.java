public class $11Overloading {
    public static void main(String[] args) {
        fun(12);
        fun("Robin");    
    
    }

    static void fun(int a){
        System.out.println(a);
    }

    
    static void fun(String name){
        System.out.println(name);
    }
}

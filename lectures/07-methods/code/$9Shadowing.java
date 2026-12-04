public class $9Shadowing {
    static int x=10;
    public static void main(String[] args) {
        System.out.println("Global Scope value "+x);
        int x;
        System.out.println(x);
        x=2212;
        System.out.println("Local Scope value: "+x);
        fun();
    }

    static void fun(){
        System.out.println("Global Scope value: "+ x);
    }
}

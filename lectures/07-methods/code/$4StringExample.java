public class $4StringExample {
    public static void main(String[] args) {
        /*String message=greet();
        System.out.println(message);*/


        String personalised=myGreet("Robin");
        System.out.println(personalised);
    }

    static String myGreet(String name) {
        String greet="Hello "+name;
        return greet;
    }

    static String greet(){
        String greeting="How are u ?";
        return greeting;
    }


}

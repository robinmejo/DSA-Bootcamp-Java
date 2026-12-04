public class $8Scope {

    public static void main(String[] args) {
        int a=10;
        int b=21;
        String name="Robin";
        System.out.println(num);// Cannot be used as "num" is having a functional scope 
        {
            a=12;//Already initalised outside the block in the same method so no issues , 
            // but u cannot initialize again, but u can change value
            int c=12231;
            name="Robin Sijo";
        }
        System.out.println(name);

        System.out.println(c);// "c" is in block scope so we cannot use outside

        //Scoping in for loops
        
    }

    //Functional Scope
    static void random(){
        int num=67;
        System.out.println(num);
    }

}

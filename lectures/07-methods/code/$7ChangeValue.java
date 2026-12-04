import java.util.Arrays;

public class $7ChangeValue {
    public static void main(String[] args) {
            //Create an array 

            int[] arr1={1,2,3,3,4};
            System.out.println(Arrays.toString(arr1)); 
            change(arr1);
            System.out.println(arr1[0]);
            System.out.println(Arrays.toString(arr1));
            
     }

     static  void change(int[] nums){
        nums[0]=99;
     } 
}

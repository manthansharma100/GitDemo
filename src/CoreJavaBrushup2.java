import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CoreJavaBrushup2 {

	public static void main(String[] args) {
		 
		int[] arr3 = {1,2,3,4,5,6,7,8,9,10,11,12,13,14};
         for(int i=0; i<arr3.length; i++) {
        	 if(arr3[i] % 2 ==0) {
        		 System.out.println(arr3[i]);
        		 break;
        	 }
        	 else {
        		 System.out.println(arr3[i] + " is not divisible by 2");
        	 }
         }
         
         ArrayList<String> a = new ArrayList();
         a.add("manthan");
         a.add("sharma");
         a.add("selenium");
         a.add("course");
        // a.remove(2);
         System.out.println(a.get(3));
         
         for(int i=0; i<a.size(); i++) {
        	 System.out.println(a.get(i));
         }
         System.out.println("**************");
         
         for(String val : a) {
        	 System.out.println(val);
         }
         //to check whether an arraylist contains a particular item or not
         System.out.println(a.contains("selenium"));
         
         String[] name = {"manthan", "sharma", "selenium", "course"};
         List<String> nameArrayList= Arrays.asList(name);
         nameArrayList.contains("selenium");
	}

}

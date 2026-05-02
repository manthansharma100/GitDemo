
public class CoreJavaBrushup3 {

	public static void main(String[] args) {
		
		//String is an object which represents sequence of characters
		 //two ways of defining strings in java
		 // 1st method--> String literal
		String s = "Manthan Sharma Selenium Course";
		String s1 = "Manthan Sharma Selenium Course";
		//here no new memory allocation is done s1 also points to the same value of string as s because their value is same
		
		
		//2nd method--> Using new Keyword
		String s2 = new String("Welcome");
		String s3 = new String("Welcome");
     // here always new memory is created because each time new object is made which forces java for new memory allocation
		
		String s4 = "Manthan Sharma Selenium Course";
		String[] splittedstring = s4.split("Sharma");
		System.out.println(splittedstring[0]);
		System.out.println(splittedstring[1]);
		System.out.println(splittedstring[1].trim());
		//System.out.println(splittedstring[2]);
		//System.out.println(splittedstring[3]);
	}
	

}

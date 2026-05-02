import java.util.ArrayList;

public class CoreJavaBruship1Again {

	// write a code to fetch the first 2 values from the array that are divisle by 2.'
	
	public static void main(String[] args) {
		int[] arr3 = {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18};
		int j=0;
		for(int i=0; i<arr3.length;i++) {
			if(arr3[i]%2==0) {
				System.out.println(arr3[i]+" is a multiple of 2");
			  j++;
			}
			if(j==2)
			{
			break;
			}
		}
		int[] numbers = {5,10,15,20,25};
		System.out.println(numbers[0]);
		System.out.println(numbers[numbers.length-1]);
		                           
		for(int i=numbers.length-1; i>=0; i--) {
			System.out.println(numbers[i]);
		   }
		
		}
	
	}



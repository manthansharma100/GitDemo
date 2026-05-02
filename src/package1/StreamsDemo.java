package package1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.testng.Assert;

import com.google.common.collect.Streams;

public class StreamsDemo {

	public static void main(String[] args) {
		
	//Count the number of names starting with the latter A
	//Following code shows the method to achieve this by normal java knowledge without using streams
		List<String> names = new ArrayList<String>();
		names.add("Abhijeet");
		names.add("Don");
		names.add("Alekhya");
		names.add("Adam");
		names.add("Ram");
		
		/*int count = 0;
		for(int i=0; i<names.size(); i++)
		{
			String a = names.get(i);
			
			if(a.startsWith("A"))
			{
				count++;
				System.out.println(a);
			}
		}
		System.out.println(count);*/
		
		//Now the following code shows the method to achieve this using streams
		
		//long c = names.stream().filter(s->s.startsWith("A")).count();
		//System.out.println(c);
		
		//Another way of writing stream directly
		/*long d= Stream.of("Abhijeet","Don","Alekhya","Adam","Ram").filter(s->
		{
			 return s.startsWith("A");
		}).count();
		System.out.println(d);*/
		
		
		//print names with letters more than 4 
		//names.stream().filter(s-> s.length()>4).forEach(s->System.out.println(s));
		
		//print only one name with letters more than 4
		//names.stream().filter(s-> s.length()>4).limit(1).forEach(s->System.out.println(s));
		
		//print names which end with letter a and print them in uppercase
	 // Stream.of("Abhijeet","Don","Alekhya","Adam","Rama").filter(s->s.endsWith("a")).map(s->s.toUpperCase()).forEach(s->System.out.println(s));
	  
	  //print names with first letter as a in uppercase and also sort them
	  //We can also convert arrays to streams as shown below:-
		
		//List<String> name = Arrays.asList("Abhijeet","Don","Alekhya","Adam","Ram");
		//name.stream().filter(s->s.startsWith("A")).map(s->s.toUpperCase()).sorted().forEach(s->System.out.println(s));
		
		//merging two different lists using streams
		
		//List<String> name1 = Arrays.asList("man","Don","women");
		
		//Stream<String> newStream = Stream.concat(name.stream(), name1.stream());
		//newStream.sorted().forEach(s->System.out.println(s));
		//boolean flag = newStream.anyMatch(s->s.equalsIgnoreCase("Adam"));
		//System.out.println(flag);
		//Assert.assertTrue(flag);
		
		
		//convert any stream to list by using collect method
		//List<String> ls = Stream.of("Abhijeet","Don","Alekhya","Adam","Rama").filter(s->s.endsWith("a")).map(s->s.toUpperCase()).collect(Collectors.toList());
		//System.out.println(ls.get(0));
		
		List<String> nums = Arrays.asList("3","2","2","7","5","1","9","7");
		//print unique numbers from this array
		//sort this array
		
		nums.stream().distinct().sorted().forEach(s->System.out.println(s));
		
		
		
	}

}

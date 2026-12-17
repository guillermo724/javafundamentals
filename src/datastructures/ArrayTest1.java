package datastructures;

public class ArrayTest1 {

	public static void main(String[] args) {
		//create an array of integer numbers with capacity of 2000
		int[] numbers = new int[2000];
		String[] names = new String[2000];
		//create an array with initial values
		int[] ages = {23, 233, 1, 23};
		//print the number of elements stored in the array
		System.out.print(ages.length);
		//System.out.println(ages[-1]
		System.out.print(ages[0]);
		System.out.print(ages[1]);
		System.out.print(ages[2]);
		System.out.print(ages[3]);
		
//      System.out.println(ages[4]);
		for (int age : ages) {
			System.out.print(age);
			
			System.out.println("-----------");
			int index = 0;
			System.out.println(ages[index]);
			index++;
			System.out.println(ages[index]);
            index++;
			System.out.println(ages[index]);
			index++;
			System.out.println(ages[index]);
			index++;
			//System.out.println(ages[index]);
			//index++;
			
			for (int i = 0; i < ages.length; i++) {
				System.out.println(ages[i]);
                i++;
			}
			
			//access all items of an array using loops
			//Automation of the previous access of array"ages"
		}
	}
}

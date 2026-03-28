package main;

import services.Java;

public class LaunchMain {
	
	public static void main(String[] args) {
		
		
		Nanjunda n = new Nanjunda(new Java());
		
		Boolean status = n.getCourse(1234.56);
		
		if(status) {
			System.out.println("Course buyed successfully!!!");
		}
		else {
   System.out.println("Counrse not buyed due insufficient money!!!");
		}
	}

}

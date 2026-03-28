package services;

public class SpringBoot implements ICourses{
	
	public Boolean getTheCourse(Double amount) {
		
		System.err.println("I got Spring Boot course it's price is : " +amount+"Rs");
		return true ;
	}
   
}

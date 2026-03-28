package services;

public class Java implements ICourses {

	@Override
	public Boolean getTheCourse(Double amount) {
		
		System.out.println("I got Java course for the price: " +amount +"Rs");
		return true ;
	}

}

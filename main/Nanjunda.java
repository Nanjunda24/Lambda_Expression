package main;

import services.ICourses;

public class Nanjunda {
	
   private ICourses course;
   
   public Nanjunda(ICourses course) {  //Constructor injection
	   this.course = course ;
   }
	
      public Boolean getCourse(Double amount) {
    	  
    	  course.getTheCourse(amount);
    	  return true;
      }

}

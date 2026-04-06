package course_management;
import java.util.*;


public class CourseManagement {
  private Map<String, HashSet<String>> courses=new HashMap<>();

  public void addCourse(String cname) {
    if(courses.containsKey(cname)) {
      System.out.println("Course already exists "+cname);
    }
    else {
      courses.put(cname, new HashSet<>());
      System.out.println("Course added "+ cname);
    }
  }

  public void enroll(String sname, String cname) throws CourseNotFoundException {
    if(!courses.containsKey(cname)) {
      throw new CourseNotFoundException("No such course "+ cname);
    }

    if(!courses.get(cname).add(sname)) {
      System.out.println("Student already enrolled in "+ cname);
    }
    else {
      System.out.println("Student enrolled in "+cname);
    }
  }

  public void display(String cname) throws CourseNotFoundException {
    if(!courses.containsKey(cname)) {
      throw new CourseNotFoundException("No such courses");
    }

    System.out.println("Students in course "+cname+" are: ");
    for(String student: courses.get(cname)) {
      System.out.println(student);
    }
  }

  public static void main(String[] args) {
      CourseManagement cm=new CourseManagement();

      try {
        cm.addCourse("Java");
        cm.addCourse("Python");
        cm.addCourse("Python");

        cm.enroll("Ankita", "Java");
        cm.enroll("Rohan", "Python");
        cm.enroll("Ankita", "Java");
        cm.enroll("Sohan", "Python");

        cm.display("Python");

        cm.display("C");
      }
      catch(CourseNotFoundException e) {
        System.out.println("Error: "+ e.getMessage());
      }
  }
}
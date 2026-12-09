public class StudentManagement {

  public static void main(String[] args) {

    String name = "Rahul";
    int age = 21;
    int marks = 85;

    System.out.println("Student Name: " + name);
    System.out.println("Student Age: " + age);
    System.out.println("Student Marks: " + marks);

    if (marks >= 50) {
      System.out.println("Result: PASS");
    } else {
      System.out.println("Result: FAIL");
    }
  }
}
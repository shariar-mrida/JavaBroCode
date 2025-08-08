public class constructor{
    public static void main(String[] args) {
        // constructor = A special method to intialilze objets
        //               you can pass arguments to a constuctor
        //               and set up intial values
        Student student1 =new Student("Spongebob",30,3.2);
        Student student2 =new Student("Patrick",34,1.5);
        // System.out.println(student1.name);
        // System.out.println(student1.age);
        // System.out.println(student1.gpa);
        // System.out.println(student1.isEnrolled);
        // System.out.println(student2.name);
        // System.out.println(student2.age);
        // System.out.println(student2.gpa);
        // System.out.println(student2.isEnrolled);
        student1.study();
        student2.study();
    }
}
public class SuperDemo{
    public static void main(String[] args) {
        // super = Refers to the parent class (subclass <- superclass)
        //         used in constructors and method overriding
        //         Calls the parent contructor to initialize attribute
        Person person = new Person("Tom","Riddle");
        Student student = new Student("Harry","Potter", 3.25);
        person.showName();
        student.showName();
        student.showGPA();
        Employee employee = new Employee("Rubeus", "Hagrid",50000);
    }
}
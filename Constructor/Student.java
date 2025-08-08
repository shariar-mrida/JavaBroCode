public class Student {
    String name="Unknown";
    int age;
    double gpa;
    boolean isEnrolled;
    Student(String n, int a, double g){//Student(String name, int age, double gpa){
        this.name=n;
        this.age=a;
        this.gpa=g;
        this.isEnrolled =true;
        // this.name=name;
        // this.age=age;
        // this.gpa=gpa;
        //this.isEnrolled =true;
    }
    void study(){
        System.out.println(this.name+" is study.");
    }
}

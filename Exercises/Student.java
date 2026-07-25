public class Student {
    String name;
    int age;
    double gpa;


    public void student(String studentName, int age, double gpa){
        name = studentName;
        this.age = age;
        this.gpa = gpa;

        System.out.println(name);
        System.out.println(this.age);
        System.out.println(this.gpa);
    }
}

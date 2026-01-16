public class Constructors {


    public static void main(String[] args) {
        Student x = new Student("Vishwas", 123);
        System.out.println(x.name);
        System.out.println(x.marks);
    }
}

class Student {

    String name;
    int marks;


    Student(String name, int marks) {
        this.name = name;
        this.marks = 92;
        System.out.println("Hii I am Constructor...");

    }

}

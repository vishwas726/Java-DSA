public class Main {
    public static void main(String[] args) {


        B obj = new B();

        System.out.println(obj.marks);

        obj.changemarks();
        System.out.println(obj.marks);
        obj.eat();
        obj.sleep();


    }
}


abstract class A {
    String name = "vishwas";
    int marks;

    A() { //abstract class constructor
        marks = 80;
        System.out.println("Constructor of abstract class A");
    }

    void sleep() {

        System.out.println("I am sleeeping Non Abstract Methad in abstract class");
    }


    abstract void eat();


}

class B extends A {

    @Override
    void eat() {// neccessery to implement
        System.out.println("This is compalsory to implement in derived class Eating");
    }

    void changemarks() {
        marks = 100;
    }

}
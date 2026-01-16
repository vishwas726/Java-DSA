public class MethodOverriding {

    public static void main(String[] args) {
        B obj = new B();
        obj.print();
    }

}


class A {

    void print() {

        System.out.println("This is Parrent class ");
    }
}

class B {

    void print() {

        System.out.println("This is child class "); //function override
    }
}
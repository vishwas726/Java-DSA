public class SingleLevel {

    public static void main(String[] args) {
        B obj = new B();
        obj.make();// B accessing A's method usin inheritance

    }


}



class A {

    void make() {

        System.out.println("This is Parrent class Making food ");
    }
}

class B  extends A {

    void eat() {

        System.out.println("This is child class eating ");
    }
}



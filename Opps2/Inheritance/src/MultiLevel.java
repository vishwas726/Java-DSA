public class MultiLevel {
    public static void main(String[] args) {
        Z obj=new Z();
        obj.make();
        obj.eat();
    }
}
class X {

    void make() {

        System.out.println("This is Parrent class Making food ");
    }
}

class Y  extends X {

    void eat() {

        System.out.println("This is child class eating ");
    }
}
class Z extends Y{

    void sleep(){
        System.out.println("Sleeping In child class Z");
    }
}
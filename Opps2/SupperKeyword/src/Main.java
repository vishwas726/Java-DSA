public class Main {
    public static void main(String[] args) {

        B obj=new B();

    }
}
class A{
   public String name="vishwas";

}

class B extends A{

  B(){

        System.out.println("parent class variable : "+ super.name);
    }
}
public class Main {
    public static void main(String[] args) {
       A obj1=new A();
       obj1.set("Vishwas");
        obj1.get();

        A obj2= new A();
        obj2.set("prakruti");
        obj2.get(); //if name is not satic then it will show empty

        System.out.println(obj1.name);
        System.out.println('c'-'a');
    }

}

class A{

static String name;

void set(String name){
    this.name=name;
    }
void get(){
    System.out.println(this.name);
}
}


public class Hierarchical {
    public static void main(String[] args) {

        Q obj=new Q();
        R obj2=new R();
        obj.play();
        obj2.play();

    }
}

class P{
    void play(){
        System.out.println("Playing in parent class");
    }
}
class Q extends P{
    void haha(){
        System.out.println("Playing in Child Class Q");
    }
}
class R extends P{
    void haha2(){
        System.out.println("Playing in Child class R");
    }
}
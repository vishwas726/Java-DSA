public class Hybrid {
    public static void main(String[] args) {
        I obj= new I();
        obj.hii();
        G obj2= new G();
        obj2.hii();

    }
}
class E{

    void hii(){
        System.out.println("HII I AM PARRENT CLASS");
    }
}
class F extends E{

}
class G extends E{

}
class H extends G{

}
class I extends H{

}

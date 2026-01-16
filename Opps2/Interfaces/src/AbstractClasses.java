public class AbstractClasses {
    public static void main(String[] args) {

        Queen x1=new Queen();
        x1.moves();

        king x2 = new king();
        x2.moves();

        Rook x3= new Rook();
        x3.moves();

        pawn x4= new pawn();
        x4.moves();

        System.out.println("Hello world!");
    }
}
interface chess {

    void moves();
    //by default abstract and public

}
class Queen implements chess {
    public void moves(){

        System.out.println("up , down , left , right , all diagonal ");
    }


}
class Rook implements chess{
    public void moves(){

        System.out.println("up , down, left , right");
    }


}

class pawn implements chess{
  public   void  moves(){
      System.out.println("1 step up");

  }
}
class king implements chess{

    public void moves(){
        System.out.println("1 step anywhere");
    }
}
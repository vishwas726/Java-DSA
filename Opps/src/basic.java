public class basic {

    public static void main(String[] args) {
        Pens p1 = new Pens();
        p1.setcolor("blue");
        p1.setPrice(500);
        System.out.println(p1.color);
        System.out.println(p1.price);
        p1.color = "pink";
        p1.price = 200;
        System.out.println(p1.color);
        System.out.println(p1.price);
    }

}

class Pens {

    String color;
    int price;

    void setcolor(String newCol) {

        color = newCol;

    }

    void setPrice(int newPrice) {

        price = newPrice;

    }


}

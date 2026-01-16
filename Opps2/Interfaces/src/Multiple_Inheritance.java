public class Multiple_Inheritance {

    public static void main(String[] args) {
        Vishwas vishwas = new Vishwas();
        vishwas.eyes();
        vishwas.color();

        vishwas.hair();
        vishwas.face();

        vishwas.thinking();
    }
}

interface Mother {

    void eyes();

    void color();

}

interface Father {

    void hair();

    void face();


}

class Vishwas implements Mother, Father {
    public void eyes() {
        System.out.println("Eyes like Mother");
    }
    public void color() {
        System.out.println("Color like Mother");
    }

    public void face() {
        System.out.println("Face like Father ");
    }
    public void hair() {
        System.out.println("Hair like Father");
    }

    public void thinking() {
        System.out.println("Different Thinking ");
    }

}


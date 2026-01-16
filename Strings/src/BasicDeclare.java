import java.util.Scanner;

public class BasicDeclare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s="Vishwas";
        String s1=new String("Vishwas");
        //Strings Are Immutable

        String name = sc.next(); //Takes only one word {first word}
        String fname= sc.nextLine();//Takes Whole Sentence
        System.out.println(name);
        System.out.println(fname);
        System.out.println(fname.length());//also consider spaces

        String x=name+" "+fname;// concatenation
    }
}

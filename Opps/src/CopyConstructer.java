import java.util.Arrays;

public class CopyConstructer {
    public static void main(String[] args) {

        Info s1 = new Info();
        s1.name = "vishwas";
        s1.roll = 70;
        s1.pass = 123;
       //if forgates pass

        s1.marks[0]=100;
        s1.marks[1]=90;
        s1.marks[2]=80;

        Info s2 = new Info(s1);
        s2.pass = 321;

        System.out.println(s2.name);
        System.out.println(s2.roll);
        System.out.println(s2.pass);
        System.out.println(Arrays.toString(s2.marks));

    }
}

class Info {

    String name;
    int pass;
    int roll;
int marks[]= new int[3];
    Info() {

    }

    Info(Info s1) {

        this.name = s1.name;
        this.roll = s1.roll;
//      this.marks=s1.marks;//shallow copy (Changes reflect ( using reference ))

        for (int i = 0; i <marks.length ; i++) { //Deep Copy (Changes does'nt reflect (using loop))
            this.marks[i]=s1.marks[i];

        }


    }


}
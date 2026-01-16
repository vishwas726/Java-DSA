import java.util.Scanner;

public class BasicArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int []marks = new int[5];
        marks[0] = 89;
        marks[1] = 83;
        marks[2]= sc.nextInt();

        System.out.println("Marks 0 : " + marks[0]);
        marks[0] = marks[0] + 1;
        System.out.println("updated Marks 0 : " + marks[0]);
        System.out.println("Marks 2 : " + marks[2]);

 String[] subject ={"math", "english","marathi","physics"};
        System.out.println("subject : " + subject[0]);

    }
}
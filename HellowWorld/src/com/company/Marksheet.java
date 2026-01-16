package com.company;

import java.util.Scanner;

public class Marksheet {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String str;
        do {
            System.out.println("Enter The Marks of Marathi : ");
            int m1 = sc.nextInt();
            System.out.println("Enter The Marks Of Sanskrit : ");
            int m2 = sc.nextInt();
            System.out.println("Enter The Marks Of Mathematics : ");
            int m3 = sc.nextInt();
            System.out.println("Enter The Marks Of Science : ");
            int m4 = sc.nextInt();
            System.out.println("Enter The Marks Of Social Science : ");
            int m5 = sc.nextInt();
            int t = m1 + m2 + m3 + m4 + m5;

            float p = t / 5.0f;

            if(p<=35)
            {

                System.out.println("------------------------- Result Fail ----------------------------");
            }
            else {
                System.out.println("------------------------- Result Pass ----------------------------");
            }

            System.out.println();
            System.out.println("   TOTAL       :  " + t);
            System.out.println("   PERCENTAGE  :  " + p + " %" );
            System.out.println();

            if(p<=35)
            {

                System.out.println("--------------------- **** BEST OF LUCK FOR THE NEXT TIME **** ----------------------------");
            }
            else
            {
                System.out.println("---------------------- **** CONGRATULATION **** ---------------------------");
            }

            System.out.println("Do You Want To Continue ?? ");
             str = sc.next();
        }
        while (true);


    }
}

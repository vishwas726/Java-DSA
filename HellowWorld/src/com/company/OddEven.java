package com.company;
import java.util.Scanner;

public class OddEven {
    public static void main(String[] args) {
        System.out.println("Enter Any 2 Numbers : ");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        if (a>b)
        {
            System.out.println(a +" is A Greater Number. ");

        }
        else
            System.out.println(b+ "  is A Greater Number. ");

    }
}

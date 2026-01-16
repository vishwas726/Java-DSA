package com.company;

import java.util.Scanner;
public class TableOfN {

    public static void main( String args[]) {

        System.out.println("Enter Any Number : ");
        Scanner sc = new Scanner(System.in);
           int n = sc.nextInt();
        for(int i=1;i<=10;i++)
        {

            System.out.println(n +"*"+ i + ":" + n*i);
        }



    }
}

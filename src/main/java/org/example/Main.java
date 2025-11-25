package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        int [] array = new int[10];
        array[2] = 7;
        array[5] = 100;
        array [9] = 15;

        for (int i = 0; i < array.length; i++){
            System.out.println(array[i]);
        }

    }
}
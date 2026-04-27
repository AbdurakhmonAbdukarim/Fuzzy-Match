package com.example;

import com.example.Interface.Imp.NormalizeImp;
import com.example.Interface.Normalize;

import java.util.Scanner;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) {

        Normalize obj = new NormalizeImp();
        Scanner in = new Scanner(System.in);
        String a = in.nextLine();
        String b = in.nextLine();
        System.out.println(obj.normalize(a));
        System.out.println(obj.normalize(b));
    }
}
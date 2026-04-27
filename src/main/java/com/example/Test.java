package com.example;

import com.example.Interface.Imp.NormalizeImp;
import com.example.Interface.Normalize;

import java.util.Scanner;
import java.util.stream.IntStream;

public class Test {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        String a = in.nextLine();
        String b = in.nextLine();
        System.out.println(match(a,b));
    }
    public static int match(String a, String b){

        int [][] matrix = new int[a.length()+1][b.length()+1];

        matrix[0] = IntStream.range(0,matrix[0].length).toArray();

        IntStream.range(1,matrix.length).forEach(i-> matrix[i][0] = i);

        for(int i = 1; i <= a.length(); i++){
            for(int j =1; j <= b.length();j++){

                if (a.charAt(i-1) != b.charAt(j-1)){
                    int min = Math.min(matrix[i-1][j-1],Math.min(matrix[i][j-1],matrix[i-1][j]));
                    matrix[i][j]= min+1;
                    System.out.printf("%2d ", matrix[i][j]);
                }else if (a.charAt(i-1) == b.charAt(j-1)){
                    matrix[i][j] = matrix[i-1][j-1];
                    System.out.printf("%2d ", matrix[i][j]);

                }
            }
            System.out.println();

        }

        return matrix[matrix.length-1][matrix[0].length-1];
    }
}

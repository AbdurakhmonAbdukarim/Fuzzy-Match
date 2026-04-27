package com.example.Interface.Imp;

import com.example.Interface.TokenAssignment;

import java.util.List;
import java.util.stream.IntStream;

public class TokenAssignmentImp implements TokenAssignment {


    @Override
    public double bestTokenAssignment(List<String> token1, List<String> token2) {
        if (token1.isEmpty() || token2.isEmpty()) return 0.0;

        int sizeA = token1.size();
        int sizeB = token2.size();

        double[][] num = new double[sizeA + 1][sizeB + 1];
        for (int i = 0; i <= sizeA; i++) {
            for (int j = 0; j <= sizeB; j++) {
                num[i][j] = tokenSimilarity(token1.get(i),token2.get(j));
            }
        }

        return 0;
    }

    @Override
    public double tokenSimilarity(String token1, String token2) {
        if(token1.equals(token2)) return 1.0;
        if (token1.isEmpty() || token2.isEmpty()) return 0.0;

        double lev = weightedLevenshteinDistance(token1,token2);
        double

        return 0;
    }

    private double weightedLevenshteinDistance(String token1, String token2) {
        if(token1.equals(token2)) return 1.0;
        if (token1.isEmpty() || token2.isEmpty()) return 0.0;

        int len1 = token1.length();
        int len2 = token2.length();

        double [][] matrix = new double[len1][len2];

        matrix[0] = IntStream.range(0, matrix[0].length)
                .mapToDouble(i -> (double) i)
                .toArray();

        IntStream.range(1, matrix.length)
                .forEach(i -> matrix[i][0] = i);

        for(int i = 1; i <= len1; i++){
            for(int j =1; j <= len2;j++){

                char a = token1.charAt(i - 1);
                char b = token2.charAt(j - 1);

                double min = Math.min
                        (matrix[i-1][j-1],Math.min(matrix[i][j-1],matrix[i-1][j]));

                if (a == b){

                    matrix[i][j] = matrix[i-1][j-1];
                    System.out.printf("%2d ", matrix[i][j]);


                }else if (isNearVowel(a,b)){

                    matrix[i][j]= min+0.3;
                    System.out.printf("%2d ", matrix[i][j]);

                } else if ((a == 'z' && b =='s') || (a == 's' && b == 'z')) {

                    matrix[i][j]= min+0.4;
                    System.out.printf("%2d ", matrix[i][j]);

                } else if ((a == 'j' && b =='y') || (a == 'y' && b == 'j')) {
                    matrix[i][j]= min+0.3;
                }else {
                    matrix[i][j]= min+1;
                }
            }
            System.out.println();

        }

        return matrix[matrix.length-1][matrix[0].length-1];

    }

    private boolean isNearVowel(char c1, char c2) {
        String pair = (c1 < c2) ? "" + c1 + c2 : "" + c2 + c1;
        switch (pair) {
            case "ao": case "ae": case "iy":
            case "iu": case "ou": case "ei":
                return true;
            default:
                return false;
        }
    }

    @Override
    public double stripSuffix() {
        return 0;
    }

    @Override
    public double jaroWinker() {
        return 0;
    }

    @Override
    public double sequenceRatio() {
        return 0;
    }

    @Override
    public double normalizeLevenshteinDistance(String token1, String token2) {
           if (token1.isEmpty() || token2.isEmpty()) return 1.0;
           int maxLen = Math.max(token1.length(), token2.length());
           if (maxLen == 0) return 1.0;
           double ls = weightedLevenshteinDistance()

        return 0;
    }
}

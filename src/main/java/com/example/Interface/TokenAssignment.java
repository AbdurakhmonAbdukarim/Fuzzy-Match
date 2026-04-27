package com.example.Interface;

import java.util.List;

public interface TokenAssignment {
    public double bestTokenAssignment(List<String> token1, List<String> token2);
    public double tokenSimilarity(String token1, String token2);
    public double stripSuffix();
    public double jaroWinker();
    public double sequenceRatio();
    public double normalizeLevenshteinDistance(String token1, String token2);
}

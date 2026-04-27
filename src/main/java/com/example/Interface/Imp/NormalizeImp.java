package com.example.Interface.Imp;

import com.example.Data;
import com.example.Interface.Normalize;

import java.util.ArrayList;
import java.util.List;

public class NormalizeImp implements Normalize {


    public List<String> normalize(String token){

        String[] tokens = token.trim().split("\\s+");
        List<String> result = new ArrayList<String>();

        for (String row : tokens) {
            if (row.isEmpty()) continue;
            String norm = normalizeToken(row);
            if (!norm.isEmpty()) result.add(norm);
        }

        return result;
    }


    private String normalizeToken(String token){
        String t = transliterateCyrillic(token);
        t = t.toLowerCase();
        t = t.replaceAll("[-_\\s]+", "");
        t = collapseDoubles(t);
        t = phoneticSubs(t);
        return t;
    }

    //TODO krillchadan lotinchaga o'girish KRILL TO LATIN
    public String transliterateCyrillic(String token){
        StringBuilder sb = new StringBuilder();
        for (char t: token.toCharArray()) {
            System.out.println(Data.CYRILLIC_TO_LATIN.get(t));
            String mapped = Data.CYRILLIC_TO_LATIN.get(t);
            if (mapped != null) sb.append(mapped);
            else sb.append(t);
        }
        return sb.toString();
    }

    public String phoneticSubs(String text){
        text = text.replace("kh", "x");
        text = text.replace("gh", "g");
        text = text.replace("dzh", "j");
        text = text.replace("dj", "j");
        text = text.replace("q", "k");
        text = text.replace("c", "s");

        return text;
    }


    //Todo qaytarma harflarni unique qilish
    public String collapseDoubles(String text){

        StringBuilder desc = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            if(i==0|| text.charAt(i)!= text.charAt(i-1)) desc.append(text.charAt(i));
        }
        return desc.toString();
    }

}

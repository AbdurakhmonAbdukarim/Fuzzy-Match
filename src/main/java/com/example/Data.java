package com.example;

import java.util.HashMap;
import java.util.Map;

public class Data {
    public static final Map<Character,String> CYRILLIC_TO_LATIN = new HashMap();
    static {
        CYRILLIC_TO_LATIN.put('а', "a");  CYRILLIC_TO_LATIN.put('б', "b");
        CYRILLIC_TO_LATIN.put('в', "v");  CYRILLIC_TO_LATIN.put('г', "g");
        CYRILLIC_TO_LATIN.put('д', "d");  CYRILLIC_TO_LATIN.put('е', "ye");
        CYRILLIC_TO_LATIN.put('ё', "yo"); CYRILLIC_TO_LATIN.put('ж', "j");
        CYRILLIC_TO_LATIN.put('з', "z");  CYRILLIC_TO_LATIN.put('и', "i");
        CYRILLIC_TO_LATIN.put('й', "y");  CYRILLIC_TO_LATIN.put('к', "k");
        CYRILLIC_TO_LATIN.put('л', "l");  CYRILLIC_TO_LATIN.put('м', "m");
        CYRILLIC_TO_LATIN.put('н', "n");  CYRILLIC_TO_LATIN.put('о', "o");
        CYRILLIC_TO_LATIN.put('п', "p");  CYRILLIC_TO_LATIN.put('р', "r");
        CYRILLIC_TO_LATIN.put('с', "s");  CYRILLIC_TO_LATIN.put('т', "t");
        CYRILLIC_TO_LATIN.put('у', "u");  CYRILLIC_TO_LATIN.put('ф', "f");
        CYRILLIC_TO_LATIN.put('х', "x");  CYRILLIC_TO_LATIN.put('ц', "ts");
        CYRILLIC_TO_LATIN.put('ч', "ch"); CYRILLIC_TO_LATIN.put('ш', "sh");
        CYRILLIC_TO_LATIN.put('щ', "sh"); CYRILLIC_TO_LATIN.put('ъ', "");
        CYRILLIC_TO_LATIN.put('ы', "i");  CYRILLIC_TO_LATIN.put('ь', "");
        CYRILLIC_TO_LATIN.put('э', "e");  CYRILLIC_TO_LATIN.put('ю', "yu");
        CYRILLIC_TO_LATIN.put('я', "ya");
        // Uzbek-specific
        CYRILLIC_TO_LATIN.put('ғ', "g");  CYRILLIC_TO_LATIN.put('қ', "q");
        CYRILLIC_TO_LATIN.put('ҳ', "h");  CYRILLIC_TO_LATIN.put('ў', "o");
        CYRILLIC_TO_LATIN.put('ҷ', "j");  CYRILLIC_TO_LATIN.put('ң', "ng");
        // Uppercase — add uppercase versions of all above
        CYRILLIC_TO_LATIN.put('А', "a");  CYRILLIC_TO_LATIN.put('Б', "b");
        CYRILLIC_TO_LATIN.put('В', "v");  CYRILLIC_TO_LATIN.put('Г', "g");
        CYRILLIC_TO_LATIN.put('Д', "d");  CYRILLIC_TO_LATIN.put('Е', "ye");
        CYRILLIC_TO_LATIN.put('Ё', "yo"); CYRILLIC_TO_LATIN.put('Ж', "j");
        CYRILLIC_TO_LATIN.put('З', "z");  CYRILLIC_TO_LATIN.put('И', "i");
        CYRILLIC_TO_LATIN.put('Й', "y");  CYRILLIC_TO_LATIN.put('К', "k");
        CYRILLIC_TO_LATIN.put('Л', "l");  CYRILLIC_TO_LATIN.put('М', "m");
        CYRILLIC_TO_LATIN.put('Н', "n");  CYRILLIC_TO_LATIN.put('О', "o");
        CYRILLIC_TO_LATIN.put('П', "p");  CYRILLIC_TO_LATIN.put('Р', "r");
        CYRILLIC_TO_LATIN.put('С', "s");  CYRILLIC_TO_LATIN.put('Т', "t");
        CYRILLIC_TO_LATIN.put('У', "u");  CYRILLIC_TO_LATIN.put('Ф', "f");
        CYRILLIC_TO_LATIN.put('Х', "x");  CYRILLIC_TO_LATIN.put('Ц', "ts");
        CYRILLIC_TO_LATIN.put('Ч', "ch"); CYRILLIC_TO_LATIN.put('Ш', "sh");
        CYRILLIC_TO_LATIN.put('Щ', "sh"); CYRILLIC_TO_LATIN.put('Ъ', "");
        CYRILLIC_TO_LATIN.put('Ы', "i");  CYRILLIC_TO_LATIN.put('Ь', "");
        CYRILLIC_TO_LATIN.put('Э', "e");  CYRILLIC_TO_LATIN.put('Ю', "yu");
        CYRILLIC_TO_LATIN.put('Я', "ya");
        CYRILLIC_TO_LATIN.put('Ғ', "g");  CYRILLIC_TO_LATIN.put('Қ', "q");
        CYRILLIC_TO_LATIN.put('Ҳ', "h");  CYRILLIC_TO_LATIN.put('Ў', "o");
        CYRILLIC_TO_LATIN.put('Ҷ', "j");  CYRILLIC_TO_LATIN.put('Ң', "ng");
        }
        public static final String[] SUFFIXES = {
                "xonim", "xon", "bonu",
                "jonli", "jon", "jan", "can",
                "bekjon", "bek", "beg",
                "alijon", "ali",
                "oydin", "oy",
                "zoda",
                "ovich", "evich", "ovna", "evna",
                "oyev", "oyeva",
                "ayev", "ayeva",
                "iyev", "iyeva",
                "ov", "ev", "off", "eff",
                "ova", "eva"
        };
    };


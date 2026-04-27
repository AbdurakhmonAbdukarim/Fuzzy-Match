package com.example.Interface;

import java.util.List;

public interface Normalize {
    public List<String> normalize(String str);
    public String transliterateCyrillic(String str);
    public String phoneticSubs(String str);
    public String collapseDoubles(String str);

}

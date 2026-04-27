import java.util.*;

/**
 * UzbekNameMatcher.java
 * =====================
 * Fuzzy matching for Uzbek full names.
 *
 * Usage:
 *   javac UzbekNameMatcher.java
 *   java UzbekNameMatcher "Abdurahmon Yusupov" "Abduraxmon Yusupoff"
 *   java UzbekNameMatcher --test
 *   java UzbekNameMatcher --interactive
 */
public class UzbekNameMatcher {

    // -----------------------------------------------------------------------
    // 1. Cyrillic → Latin transliteration map
    // -----------------------------------------------------------------------
    private static final Map<Character, String> CYRILLIC_TO_LATIN = new HashMap<>();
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

    // -----------------------------------------------------------------------
    // 2. Suffixes — ordered longest first
    // -----------------------------------------------------------------------
    private static final String[] SUFFIXES = {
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

    // -----------------------------------------------------------------------
    // 3. Vowel near-equivalents (pairs treated as low-cost substitutions)
    // -----------------------------------------------------------------------
    private static boolean isNearVowel(char c1, char c2) {
        String pair = (c1 < c2) ? "" + c1 + c2 : "" + c2 + c1;
        switch (pair) {
            case "ao": case "ae": case "iy":
            case "iu": case "ou": case "ei":
                return true;
            default:
                return false;
        }
    }

    // =======================================================================
    // NORMALIZATION PIPELINE
    // =======================================================================

    static String transliterateCyrillic(String text) {
        StringBuilder sb = new StringBuilder();
        for (char c : text.toCharArray()) {
            String mapped = CYRILLIC_TO_LATIN.get(c);
            if (mapped != null) sb.append(mapped);
            else sb.append(c);
        }
        return sb.toString();
    }

    static String applyPhoneticSubs(String text) {
        // Order matters — longest patterns first
        text = text.replace("kh", "x");
        text = text.replace("gh", "g");
        text = text.replace("dzh", "j");
        text = text.replace("dj", "j");
        text = text.replace("q", "k");
        text = text.replace("c", "s");  // soft c → s
        return text;
    }

    static String collapseDoubles(String text) {
        // Replace consecutive identical chars with single char: "ee" → "e"
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            if (i == 0 || text.charAt(i) != text.charAt(i - 1)) {
                sb.append(text.charAt(i));
            }
        }
        return sb.toString();
    }

    static String stripSuffix(String token) {
        // Suffixes already ordered longest-first in array
        String[] sorted = SUFFIXES.clone();
        Arrays.sort(sorted, (a, b) -> b.length() - a.length());
        for (String suffix : sorted) {
            if (token.endsWith(suffix) && token.length() - suffix.length() >= 3) {
                return token.substring(0, token.length() - suffix.length());
            }
        }
        return token;
    }

    static String normalizeToken(String token) {
        String t = transliterateCyrillic(token);
        t = t.toLowerCase();
        t = t.replaceAll("[-_\\s]+", "");   // remove hyphens/spaces
        t = applyPhoneticSubs(t);
        t = collapseDoubles(t);
        t = stripSuffix(t);
        t = collapseDoubles(t);             // second pass after suffix strip
        return t;
    }

    static List<String> normalizeFullName(String fullName) {
        String[] rawTokens = fullName.trim().split("[\\s,]+");
        List<String> result = new ArrayList<>();
        for (String token : rawTokens) {
            if (token.isEmpty()) continue;
            String norm = normalizeToken(token);
            if (!norm.isEmpty()) result.add(norm);
        }
        return result;
    }

    // =======================================================================
    // SIMILARITY METRICS
    // =======================================================================

    /** Weighted Levenshtein — reduced cost for near-vowels and z/s swaps */
    static double weightedLevenshtein(String s1, String s2) {
        if (s1.equals(s2)) return 0.0;
        int len1 = s1.length(), len2 = s2.length();
        if (len1 == 0) return len2;
        if (len2 == 0) return len1;

        double[] prev = new double[len2 + 1];
        double[] curr = new double[len2 + 1];

        for (int j = 0; j <= len2; j++) prev[j] = j;

        for (int i = 1; i <= len1; i++) {
            curr[0] = i;
            for (int j = 1; j <= len2; j++) {
                char c1 = s1.charAt(i - 1);
                char c2 = s2.charAt(j - 1);
                double cost;
                if (c1 == c2) {
                    cost = 0.0;
                } else if (isNearVowel(c1, c2)) {
                    cost = 0.3;
                } else if ((c1 == 'z' && c2 == 's') || (c1 == 's' && c2 == 'z')) {
                    cost = 0.4;
                } else if ((c1 == 'j' && c2 == 'y') || (c1 == 'y' && c2 == 'j')) {
                    cost = 0.3;
                } else {
                    cost = 1.0;
                }
                curr[j] = Math.min(
                    Math.min(curr[j - 1] + 1.0, prev[j] + 1.0),
                    prev[j - 1] + cost
                );
            }
            double[] tmp = prev; prev = curr; curr = tmp;
        }
        return prev[len2];
    }

    static double normalizedLevenshtein(String s1, String s2) {
        if (s1.isEmpty() && s2.isEmpty()) return 1.0;
        int maxLen = Math.max(s1.length(), s2.length());
        if (maxLen == 0) return 1.0;
        double dist = weightedLevenshtein(s1, s2);
        return Math.max(0.0, 1.0 - dist / maxLen);
    }

    /** Jaro similarity */
    static double jaro(String s1, String s2) {
        if (s1.equals(s2)) return 1.0;
        int len1 = s1.length(), len2 = s2.length();
        if (len1 == 0 || len2 == 0) return 0.0;

        int matchDist = Math.max(Math.max(len1, len2) / 2 - 1, 0);
        boolean[] s1Matches = new boolean[len1];
        boolean[] s2Matches = new boolean[len2];
        int matches = 0, transpositions = 0;

        for (int i = 0; i < len1; i++) {
            int start = Math.max(0, i - matchDist);
            int end = Math.min(i + matchDist + 1, len2);
            for (int j = start; j < end; j++) {
                if (s2Matches[j] || s1.charAt(i) != s2.charAt(j)) continue;
                s1Matches[i] = true;
                s2Matches[j] = true;
                matches++;
                break;
            }
        }
        if (matches == 0) return 0.0;

        int k = 0;
        for (int i = 0; i < len1; i++) {
            if (!s1Matches[i]) continue;
            while (!s2Matches[k]) k++;
            if (s1.charAt(i) != s2.charAt(k)) transpositions++;
            k++;
        }
        return ((double) matches / len1
              + (double) matches / len2
              + (double)(matches - transpositions / 2.0) / matches) / 3.0;
    }

    /** Jaro-Winkler similarity */
    static double jaroWinkler(String s1, String s2) {
        double j = jaro(s1, s2);
        int prefix = 0;
        int limit = Math.min(4, Math.min(s1.length(), s2.length()));
        for (int i = 0; i < limit; i++) {
            if (s1.charAt(i) == s2.charAt(i)) prefix++;
            else break;
        }
        return j + prefix * 0.1 * (1 - j);
    }

    /** Simple LCS-based sequence ratio (like Python difflib) */
    static double sequenceRatio(String s1, String s2) {
        if (s1.isEmpty() && s2.isEmpty()) return 1.0;
        int total = s1.length() + s2.length();
        if (total == 0) return 1.0;
        return 2.0 * lcs(s1, s2) / total;
    }

    private static int lcs(String s1, String s2) {
        int m = s1.length(), n = s2.length();
        int[] prev = new int[n + 1], curr = new int[n + 1];
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1))
                    curr[j] = prev[j - 1] + 1;
                else
                    curr[j] = Math.max(curr[j - 1], prev[j]);
            }
            int[] tmp = prev; prev = curr; curr = tmp;
            Arrays.fill(curr, 0);
        }
        return prev[n];
    }

    /** Custom Uzbek Soundex phonetic encoder */
    static String uzbekSoundex(String token) {
        if (token.isEmpty()) return "";
        StringBuilder result = new StringBuilder();
        result.append(Character.toUpperCase(token.charAt(0)));
        char prevCode = soundexCode(token, 0);

        int i = 1;
        while (i < token.length() && result.length() < 4) {
            // check digraph
            String digraph = (i + 1 < token.length()) ? token.substring(i, i + 2) : "";
            char code;
            int step;
            if (digraph.equals("sh") || digraph.equals("ch")) {
                code = '0';
                step = 2;
            } else {
                char ch = token.charAt(i);
                if ("aeiouyj".indexOf(ch) >= 0) { i++; prevCode = 0; continue; }
                code = soundexCode(token, i);
                step = 1;
            }
            if (code != 0 && code != prevCode) result.append(code);
            prevCode = code;
            i += step;
        }
        while (result.length() < 4) result.append('0');
        return result.substring(0, 4);
    }

    private static char soundexCode(String s, int idx) {
        char ch = s.charAt(idx);
        switch (ch) {
            case 'b': case 'p': return '1';
            case 'f': case 'v': case 'w': return '2';
            case 'k': case 'q': case 'g': return '3';
            case 'd': case 't': return '4';
            case 'l': return '5';
            case 'm': case 'n': return '6';
            case 'r': return '7';
            case 's': case 'z': case 'c': return '8';
            case 'x': case 'h': return '9';
            default: return 0;
        }
    }

    static double phoneticSimilarity(String t1, String t2) {
        String sx1 = uzbekSoundex(t1);
        String sx2 = uzbekSoundex(t2);
        if (sx1.equals(sx2)) return 1.0;
        if (!sx1.isEmpty() && !sx2.isEmpty() && sx1.charAt(0) == sx2.charAt(0)) {
            return 0.5 + 0.5 * normalizedLevenshtein(sx1.substring(1), sx2.substring(1));
        }
        return normalizedLevenshtein(sx1, sx2) * 0.5;
    }

    // =======================================================================
    // TOKEN + FULL-NAME MATCHING
    // =======================================================================

    static double tokenSimilarity(String t1, String t2) {
        if (t1.isEmpty() || t2.isEmpty()) return 0.0;
        if (t1.equals(t2)) return 1.0;

        double lev  = normalizedLevenshtein(t1, t2);
        double jw   = jaroWinkler(t1, t2);
        double seq  = sequenceRatio(t1, t2);
        double phon = phoneticSimilarity(t1, t2);

        return Math.min(0.35 * lev + 0.30 * jw + 0.15 * seq + 0.20 * phon, 1.0);
    }

    static double bestTokenAssignment(List<String> tokensA, List<String> tokensB) {
        if (tokensA.isEmpty() || tokensB.isEmpty()) return 0.0;

        int sizeA = tokensA.size(), sizeB = tokensB.size();
        double[][] sim = new double[sizeA][sizeB];
        for (int i = 0; i < sizeA; i++)
            for (int j = 0; j < sizeB; j++)
                sim[i][j] = tokenSimilarity(tokensA.get(i), tokensB.get(j));

        Set<Integer> usedB = new HashSet<>();
        double total = 0.0;
        for (int i = 0; i < sizeA; i++) {
            double best = -1.0;
            int bestJ = -1;
            for (int j = 0; j < sizeB; j++) {
                if (!usedB.contains(j) && sim[i][j] > best) {
                    best = sim[i][j];
                    bestJ = j;
                }
            }
            if (bestJ >= 0) { total += best; usedB.add(bestJ); }
        }
        int totalTokens = Math.max(sizeA, sizeB);
        return total / totalTokens;
    }

    // =======================================================================
    // RESULT MODEL
    // =======================================================================

    static class MatchResult {
        final String nameA, nameB;
        final List<String> normA, normB;
        final double percent;
        final String verdict;

        MatchResult(String nameA, String nameB,
                    List<String> normA, List<String> normB,
                    double percent) {
            this.nameA = nameA; this.nameB = nameB;
            this.normA = normA; this.normB = normB;
            this.percent = percent;
            if      (percent >= 90) verdict = "VERY HIGH — almost certainly the same person";
            else if (percent >= 75) verdict = "HIGH — likely the same person";
            else if (percent >= 55) verdict = "MODERATE — possible match, review recommended";
            else if (percent >= 35) verdict = "LOW — unlikely match";
            else                    verdict = "VERY LOW — different persons";
        }
    }

    static MatchResult matchNames(String nameA, String nameB) {
        List<String> tokA = normalizeFullName(nameA);
        List<String> tokB = normalizeFullName(nameB);
        double score = bestTokenAssignment(tokA, tokB);
        double percent = Math.round(score * 10000.0) / 100.0;
        return new MatchResult(nameA, nameB, tokA, tokB, percent);
    }

    // =======================================================================
    // DISPLAY
    // =======================================================================

    static void printResult(MatchResult r) {
        int barLen = (int)(r.percent / 2);
        StringBuilder bar = new StringBuilder();
        for (int i = 0; i < 50; i++) bar.append(i < barLen ? "█" : "░");

        System.out.println();
        System.out.println("============================================================");
        System.out.printf("  Name A : %s%n", r.nameA);
        System.out.printf("  Name B : %s%n", r.nameB);
        System.out.printf("  Norm A : %s%n", String.join(" | ", r.normA));
        System.out.printf("  Norm B : %s%n", String.join(" | ", r.normB));
        System.out.printf("  Score  : [%s] %.2f%%%n", bar, r.percent);
        System.out.printf("  Verdict: %s%n", r.verdict);
        System.out.println("============================================================");
        System.out.println();
    }

    // =======================================================================
    // BUILT-IN TEST SUITE
    // =======================================================================

    static void runTests() {
        Object[][] cases = {
            {"Abdurahmon Yusupov",  "Abduraxmon Yusupoff",    true},
            {"Jasur Karimov",       "Yosur Karimoff",          true},
            {"Dilnoza Xoliqova",    "Dilnosa Holiqova",        true},
            {"Muhammad Ali",        "Mukhammad Ali",           true},
            {"Komiljon Toshmatov",  "Komil Toshmatov",         true},
            {"Feruza Nazarova",     "Feroza Nazarova",         true},
            {"Sardor Umarov",       "Jasur Karimov",           false},
            {"Malika Yusupova",     "Bobur Karimov",           false},
            {"Sherzod Mirzayev",    "Shyerzod Mirzaev",        true},
            {"Nodira Xolmatova",    "Nodiraxon Holmatova",     true},
        };

        System.out.println("\n  === Built-in Test Suite ===\n");
        int passed = 0;
        for (Object[] tc : cases) {
            String a = (String) tc[0], b = (String) tc[1];
            boolean expectHigh = (boolean) tc[2];
            MatchResult r = matchNames(a, b);
            boolean isHigh = r.percent >= 65;
            boolean ok = isHigh == expectHigh;
            if (ok) passed++;
            System.out.printf("  %s  %5.1f%%  |  %s  ↔  %s%n",
                ok ? "✓ PASS" : "✗ FAIL", r.percent, a, b);
        }
        System.out.printf("%n  Results: %d/%d passed%n%n", passed, cases.length);
    }

    // =======================================================================
    // INTERACTIVE MODE
    // =======================================================================

    static void interactive() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n  Uzbek Name Fuzzy Matcher — Interactive Mode");
        System.out.println("  Type 'quit' to exit.\n");
        while (true) {
            System.out.print("  Enter Name A: ");
            String a = sc.nextLine().trim();
            if (a.equalsIgnoreCase("quit") || a.equalsIgnoreCase("q")) break;
            System.out.print("  Enter Name B: ");
            String b = sc.nextLine().trim();
            if (b.equalsIgnoreCase("quit") || b.equalsIgnoreCase("q")) break;
            printResult(matchNames(a, b));
        }
    }

    // =======================================================================
    // MAIN
    // =======================================================================

    public static void main(String[] args) throws Exception {
        // Force UTF-8 output so Cyrillic names print correctly on all platforms
        System.setOut(new java.io.PrintStream(System.out, true, "UTF-8"));
        if (args.length == 0 || args[0].equals("--interactive") || args[0].equals("-i")) {
            interactive();
            return;
        }
        if (args[0].equals("--test")) {
            runTests();
            return;
        }
        if (args.length < 2) {
            System.err.println("Usage: java UzbekNameMatcher \"Name A\" \"Name B\"");
            System.err.println("       java UzbekNameMatcher --test");
            System.err.println("       java UzbekNameMatcher --interactive");
            System.exit(1);
        }
        printResult(matchNames(args[0], args[1]));
    }
}

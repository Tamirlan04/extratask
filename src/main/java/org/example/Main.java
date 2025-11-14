import java.util.ArrayList;
import java.util.List;

public class Main {
    public static int[] buildLPS(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];
        int len = 0;
        lps[0] = 0;
        int i = 1;

        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }

        return lps;
    }

    public static List<Integer> kmpSearch(String text, String pattern) {
        List<Integer> result = new ArrayList<>();

        if (pattern == null || pattern.length() == 0) {
            return result;
        }

        int n = text.length();
        int m = pattern.length();

        int[] lps = buildLPS(pattern);

        int i = 0;
        int j = 0;

        while (i < n) {
            if (text.charAt(i) == pattern.charAt(j)) {
                i++;
                j++;

                if (j == m) {
                    result.add(i - j);
                    j = lps[j - 1];
                }
            } else {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }

        return result;
    }

    private static void runTest(String testName, String text, String pattern) {
        System.out.println("test: " + testName);
        System.out.println("Text length: " + text.length());
        System.out.println("Pattern length: " + pattern.length());
        System.out.println("Pattern: \"" + pattern + "\"");

        long startTime = System.nanoTime();
        List<Integer> matches = kmpSearch(text, pattern);
        long endTime = System.nanoTime();

        System.out.println("Number of matches: " + matches.size());

        if (matches.isEmpty()) {
            System.out.println("Match positions: (none)");
        } else if (matches.size() <= 30) {
            System.out.println("Match positions (0-based): " + matches);
        } else {
            System.out.print("First 10 positions: ");
            for (int i = 0; i < 10 && i < matches.size(); i++) {
                System.out.print(matches.get(i));
                if (i < 9) System.out.print(", ");
            }
            System.out.println();

            System.out.print("Last 10 positions : ");
            int start = Math.max(0, matches.size() - 10);
            for (int i = start; i < matches.size(); i++) {
                System.out.print(matches.get(i));
                if (i < matches.size() - 1) System.out.print(", ");
            }
            System.out.println();
        }

        double elapsedMs = (endTime - startTime) / 1_000_000.0;
        System.out.println("Elapsed time: " + elapsedMs + " ms");
        System.out.println();
    }

    public static void main(String[] args) {

        String textShort = "ababcabcab";
        String patternShort = "abc";
        runTest("Short example", textShort, patternShort);

        String textMedium = "the quick brown fox jumps over the lazy dog, "
                + "the quick brown fox is very quick and clever";
        String patternMedium = "quick brown fox";
        runTest("Medium example", textMedium, patternMedium);

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 20000; i++) {
            sb.append("abacaba");
        }
        sb.append("xyzxyzxyz");

        String textLong = sb.toString();
        String patternLong = "abacaba";
        runTest("Long example", textLong, patternLong);
    }
}

import java.util.*;

public class Back {

    public static void backtrack(String Str, String ans) {
        if (Str.length() == 0) {
            System.out.println(ans);
            return;
        }

        for (int i = 0; i < Str.length(); i++) {
            char curr = Str.charAt(i);
            String newStr = Str.substring(0, i) + Str.substring(i + 1);
            backtrack(newStr, ans + curr);
        }
    }

    public static void main(String[] args) {
        String Str = "abc";
        String ans = " ";
        backtrack(Str, ans);
    }
}

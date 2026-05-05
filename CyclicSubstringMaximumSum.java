import java.util.*;

public class CyclicMaxSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNext()) return;
        String s = sc.next();
        int n = s.length();
        
        // Double the string to handle cyclic substrings
        String doubled = s + s;
        int maxSum = 0;

        // The maximum unique substring length is 26 (a-z)
        // We iterate through every possible starting position
        for (int i = 0; i < n; i++) {
            boolean[] visited = new boolean[26];
            int currentSum = 0;

            // Expand the window up to 26 characters or until a duplicate is found
            for (int j = 0; j < 26 && (i + j) < doubled.length(); j++) {
                char c = doubled.charAt(i + j);
                int value = c - 'a' + 1; // a=1, b=2, ...

                if (visited[c - 'a']) {
                    break; // Character repeats, stop this substring
                }

                visited[c - 'a'] = true;
                currentSum += value;
                maxSum = Math.max(maxSum, currentSum);
            }
        }

        System.out.println(maxSum);
        sc.close();
    }
}
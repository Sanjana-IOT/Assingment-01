import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();
        
        long[] a = new long[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextLong();
        }
        
        long k = sc.nextLong();
        
        // 1. Check if transformation is possible
        // All elements must have the same remainder when divided by K
        long remainder = a[0] % k;
        // Adjust for negative remainders in Java if A[i] could be negative
        if (remainder < 0) remainder += k; 
        
        for (int i = 1; i < n; i++) {
            long currentRemainder = a[i] % k;
            if (currentRemainder < 0) currentRemainder += k;
            
            if (currentRemainder != remainder) {
                System.out.println("-1");
                return;
            }
        }
        
        // 2. Find the median to minimize operations
        Arrays.sort(a);
        long median = a[n / 2];
        
        // 3. Calculate total operations
        long totalOperations = 0;
        for (int i = 0; i < n; i++) {
            totalOperations += Math.abs(a[i] - median) / k;
        }
        
        System.out.println(totalOperations);
    }
}
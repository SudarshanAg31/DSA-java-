class Solution {
    public int[] closestPrimes(int left, int right) {
        boolean[] prime = new boolean[right + 1];
        Arrays.fill(prime, true);
        if (right >= 0)
            prime[0] = false;
        if (right >= 1)
            prime[1] = false;
        for (int i = 2; i * i <= right; i++) {
            if (prime[i]) {
                for (int j = i * i; j <= right; j += i) {
                    prime[j] = false;
                }
            }
        }
        int min = Integer.MAX_VALUE;
        int[] ans = { -1, -1 };
        int prev = -1;
        for (int i = left; i <= right; i++) {
            if (prime[i]) {
                if (prev != -1) {
                    int diff = i - prev;
                    if (diff < min) {
                        min = diff;
                        ans[0] = prev;
                        ans[1] = i;
                    }
                    if (min == 2) {
                        return ans;
                    }
                }
                prev = i;
            }
        }
        return ans;
    }
}
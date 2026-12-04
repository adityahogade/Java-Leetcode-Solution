
class Solution {
    public int[] sumAndMultiply(String s, int[][] queries) {

        int n = s.length();
        long MOD = 1_000_000_007L;

        long[] prefSum = new long[n];
        long[] prefNum = new long[n];
        int[] prefCount = new int[n];

        long num = 0;
        long sum = 0;
        int count = 0;

        // Step 1: Build prefix arrays
        for (int i = 0; i < n; i++) {

            int digit = s.charAt(i) - '0';

            sum += digit;

            if (digit != 0) {
                num = (num * 10 + digit) % MOD;
                count++;
            }

            prefSum[i] = sum;
            prefNum[i] = num;
            prefCount[i] = count;
        }

        // Step 2: Precompute powers of 10
        long[] pow10 = new long[n + 1];

        pow10[0] = 1;

        for (int i = 1; i <= n; i++) {
            pow10[i] = (pow10[i - 1] * 10) % MOD;
        }

        // Step 3: Process queries
        int[] ans = new int[queries.length];

        for (int i = 0; i < queries.length; i++) {

            int l = queries[i][0];
            int r = queries[i][1];

            // Calculate digit sum
            long digitSum = prefSum[r];

            long prevNum = 0;
            int prevCount = 0;

            if (l > 0) {
                digitSum -= prefSum[l - 1];

                prevNum = prefNum[l - 1];
                prevCount = prefCount[l - 1];
            }

            // Count non-zero digits in range
            int cnt = prefCount[r] - prevCount;

            // Calculate non-zero number
            long x = (prefNum[r]
                    - (prevNum * pow10[cnt]) % MOD
                    + MOD) % MOD;

            // Calculate final answer
            long result = (x * digitSum) % MOD;

            ans[i] = (int) result;
        }

        return ans;
    }
}

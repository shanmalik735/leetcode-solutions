class Solution {
    public int sumOddLengthSubarrays(int[] arr) {
        int ans = 0;
        
        for (int len = 1; len <= arr.length; len += 2) {
            for (int i = 0; i + len <= arr.length; i++) {
                int sum = 0;

                for (int j = i; j < i + len; j++) {
                    sum += arr[j];
                }

                ans += sum;
            }
        }

        return ans;
    }
}

class Solution {
    public int[] findEvenNumbers(int[] digits) {
        TreeSet<Integer> set = new TreeSet<>();

        for(int i = 0; i < digits.length; i++) {
            for(int j = 0; j < digits.length; j++) {
                for(int k = 0; k < digits.length; k++) {

                    if(i != j && j != k && i != k) {
                        int num = digits[i] * 100 +
                                  digits[j] * 10 +
                                  digits[k];

                        if(digits[i] != 0 && digits[k] % 2 == 0) {
                            set.add(num);
                        }
                    }
                }
            }
        }

        int[] ans = new int[set.size()];
        int index = 0;

        for(int num : set) {
            ans[index++] = num;
        }

        return ans;
    }
}

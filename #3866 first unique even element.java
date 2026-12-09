class Solution {
    public int firstUniqueEven(int[] nums) {

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] % 2 == 0) {

                boolean found = false;

                for (int j = 0; j < nums.length; j++) {

                    if (i != j && nums[i] == nums[j]) {
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    return nums[i];
                }
            }
        }

        return -1;
    }
}

class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int[] arr = nums.clone();
        Arrays.sort(arr);

        int[] ans = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            ans[i] = Arrays.binarySearch(arr, nums[i]);
            while (ans[i] > 0 && arr[ans[i]-1] == nums[i])
                ans[i]--;
        }
        return ans;
    }
}

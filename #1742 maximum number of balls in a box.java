class Solution {
    public int countBalls(int lowLimit, int highLimit) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = lowLimit; i <= highLimit; i++) {

            int num = i;
            int sum = 0;

            while (num > 0) {
                sum += num % 10;
                num = num / 10;
            }

            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        int max = 0;

        for (int freq : map.values()) {
            max = Math.max(max, freq);
        }

        return max;
    }
}

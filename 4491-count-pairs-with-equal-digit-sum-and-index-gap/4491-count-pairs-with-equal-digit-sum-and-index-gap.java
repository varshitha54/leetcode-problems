class Solution {
    public long countPairs(int[] nums, int d) {

        long count = 0;
        int[] freq = new int[82];

        for (int i = 0; i < nums.length; i++) {

            int num = nums[i];
            int sum = 0;

            while (num > 0) {
                sum += num % 10;
                num /= 10;
            }

            if (i >= d) {
                int prev = nums[i - d];
                int prevSum = 0;

                while (prev > 0) {
                    prevSum += prev % 10;
                    prev /= 10;
                }

                freq[prevSum]++;
            }

            count += freq[sum];
        }

        return count;
    }
}
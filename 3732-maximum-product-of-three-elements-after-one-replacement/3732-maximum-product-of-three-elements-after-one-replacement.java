class Solution {
    public long maxProduct(int[] nums) {
        Integer[] arr = new Integer[nums.length];
        for (int i = 0; i < nums.length; i++) arr[i] = nums[i];
        Arrays.sort(arr, (a, b) -> Math.abs(b) - Math.abs(a));
        return 100000L * Math.abs((long) arr[0]) * Math.abs((long) arr[1]);
    }
}
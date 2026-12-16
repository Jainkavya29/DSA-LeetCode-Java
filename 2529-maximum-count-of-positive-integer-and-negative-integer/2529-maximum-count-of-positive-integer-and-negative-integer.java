class Solution {
    public int maximumCount(int[] nums) {
        int n = nums.length;
        int neg = firstIndexAtLeast(nums, 0);
        int firstPos = firstIndexAtLeast(nums, 1);
        int pos = n - firstPos;
        return Math.max(neg, pos);
    }
    private int firstIndexAtLeast(int[] nums, int target){
        int left = 0;
        int right = nums.length;
        while(left < right){
            int mid = left + (right - left) / 2;
            if(nums[mid] >= target){
                right = mid;
            }
            else{
                left = mid + 1;
            }
        }
        return left;
    }
}
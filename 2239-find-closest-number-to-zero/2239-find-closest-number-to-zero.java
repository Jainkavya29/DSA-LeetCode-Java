class Solution {
    public int findClosestNumber(int[] nums) {
        int closest = nums[0];
        int closeDist = Math.abs(closest);
        for(int i = 1; i< nums.length; i++){
            int num = nums[i];
            int currDist = Math.abs(num);
            if(currDist < closeDist || (currDist == closeDist && num > closest)){
                closest = num;
                closeDist = currDist;
            }
        }
        return closest;
    }
}
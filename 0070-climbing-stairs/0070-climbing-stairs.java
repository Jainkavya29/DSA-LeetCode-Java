class Solution {
    public int climbStairs(int n) {
       if(n <= 2){
        return n;
       }
       int twostepBack = 1;
       int oneStepBack = 2;
       for(int i = 3; i<= n; i++){
        int curr = oneStepBack + twostepBack;
        twostepBack = oneStepBack;
        oneStepBack = curr;
       }
       return oneStepBack;
    }
}
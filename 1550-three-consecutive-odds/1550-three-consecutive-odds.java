class Solution {
    public boolean threeConsecutiveOdds(int[] arr) {
        int oddcnt = 0;
        for(int num : arr){
            if(num % 2 != 0){
                oddcnt++;
                if(oddcnt == 3){
                    return true;
                }
            }
            else{
                oddcnt = 0;
            }
        }
        return false;
    }
}
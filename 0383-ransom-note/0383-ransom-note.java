class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        if(ransomNote.length() > magazine.length()){
            return false;
        }
        int[] cnt = new int[26];
        for(int i = 0; i< magazine.length(); i++){
            cnt[magazine.charAt(i) - 'a']++;
        }
        for(int i = 0; i< ransomNote.length(); i++){
            int idx = ransomNote.charAt(i) -'a';
            cnt[idx]--;
            if(cnt[idx] < 0){
                return false;
            }
        }
        return true;
    }
}
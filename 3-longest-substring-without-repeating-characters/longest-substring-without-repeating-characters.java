class Solution {
    public int lengthOfLongestSubstring(String s) {
        int j;
        int maxlen = 0;
        int n = s.length();
        if(n==1){
            return 1;
        }
        Set<Character> set = new HashSet<>();
        for(int i=0;i<n-1;i++){
            set.add(s.charAt(i));
            j = i+1;
            while(j<n && !set.contains(s.charAt(j))){
                set.add(s.charAt(j));
                j++;
            }
            maxlen = Math.max(j-i,maxlen);
            set.clear();
        }
        return maxlen;
    }
}
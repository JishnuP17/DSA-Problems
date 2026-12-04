class Solution {
    public int lengthOfLongestSubstring(String s) {
        int j;
        int maxlen = 0;
        int n = s.length();
        if(n==1 || n==0){
            return n;
        }
        HashMap<Character,Integer> hm = new HashMap<>();
        int l = 0;int r= 1;
        hm.put(s.charAt(l),l);
        while(r<n){
            if(!hm.containsKey(s.charAt(r))){
                hm.put(s.charAt(r),r);
                r++;
            }
            else if(hm.get(s.charAt(r))>=l){
                l = hm.get(s.charAt(r))+1;
                hm.put(s.charAt(r),r);
                r++;
            }else{
                hm.put(s.charAt(r), r);
                r++;
            }
            maxlen = Math.max(r-l,maxlen);
        }
        return maxlen;
    }
}
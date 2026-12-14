class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l = 0;
        int r = 0;
        int maxlength =0;
        int n = s.length();
        HashSet <Character> hs = new HashSet<>();

        while(r<n){
            if(hs.contains(s.charAt(r))){
                hs.remove(s.charAt(l));
                l++;
            }else{
                hs.add(s.charAt(r));
                maxlength = Math.max(maxlength, r-l+1);
                r++;
            }

        }
        return maxlength;

    }
}

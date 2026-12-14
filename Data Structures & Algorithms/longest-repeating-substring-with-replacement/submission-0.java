class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int maxfreq= 0;
        int maxlength =0;
        int l=0;
        int r =0;
        int n =s.length();
        while(r<n){
            int index = s.charAt(r)-'A';
            freq[index]++;
            maxfreq = Math.max(maxfreq,freq[index]);
            while(r-l+1 -maxfreq >k){
                freq[s.charAt(l)-'A']--;
                l++;
            }
            maxlength = Math.max(maxlength,r-l+1);
            r++;
        }
        return maxlength;
    }
}

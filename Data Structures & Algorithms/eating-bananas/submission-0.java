class Solution {
    public int calculateTime(int[] piles,int hours){
        int totalhours =0;
        for(int i=0;i<piles.length;i++){
            totalhours += Math.ceil((double)piles[i]/(double)hours);
        }
        return totalhours ;
    }
    public int calculateMax(int[] piles){
        int max=Integer.MIN_VALUE;
        for(int i=0;i<piles.length;i++){
            max = Math.max(max,piles[i]);
        }
        return max;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int start= 1;
        int end = calculateMax(piles);
        while(start<= end){
            int mid = start + (end - start)/2;
            int totalhours = calculateTime(piles,mid);
            if(totalhours <= h){
                end = mid -1;
            }else{
                start = mid +1;
            }
        }
        return start;
        
    }
}

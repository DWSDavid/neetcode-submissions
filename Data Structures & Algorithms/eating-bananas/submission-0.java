class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = 0;
        for(int p: piles){
            if(p>max) max = p;
        }
        int min = 1;
        int minS = Integer.MAX_VALUE;
        while(min<=max){
            int mid = min + (max-min)/2;
            if(canFinish(piles, mid, h)){
                if(mid < minS) minS = mid;
                max = mid-1;
            }
            else{
                min = mid+1; // if can't finish, add one
            }
        }
        return minS;
    }
     
     private boolean canFinish(int[] piles, int k, int h){
        long hours = 0;
        for(int p: piles){
            long ho = p/k;
            if (p % k != 0) ho++;
            hours+=ho;
            ho=0;
        }
        return hours<=h;
     }
}

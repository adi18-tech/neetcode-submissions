class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = 0;

        for (int pile : piles) {
            high = Math.max(high, pile);
        }
       while(low<=high)
       {
         int mid=low+(high-low)/2;
        if(calculate_time(mid,h,piles))
        {
            high=mid-1;
            
        }else{
            low=mid+1;
        }
       } 
       return low;
    
    }

    private boolean calculate_time(int speed,int h,int[] piles)
    {  
          long time=0;
        for(int i=0;i<piles.length;i++)
        {

            time+=Math.ceil((double)piles[i]/speed);

        }
           return(time<=h);
    }

}
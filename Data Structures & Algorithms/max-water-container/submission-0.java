class Solution {
    public int maxArea(int[] heights) {
        int left=0;
        int maxar=Integer.MIN_VALUE;
        int right=heights.length-1;
        while(left<right){
            int height=Math.min(heights[left],heights[right]);
            int width=right-left;
            maxar=Math.max(maxar,height*width);
            if(heights[left]<heights[right]){
                left++;
            }else{
                right--;
            }
        }

        return maxar;
    }
}

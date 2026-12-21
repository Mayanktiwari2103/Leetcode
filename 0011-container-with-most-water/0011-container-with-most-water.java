class Solution {
    public int maxArea(int[] height) {
       int n=height.length;
       int l=0;
       int r=n-1;
       int area=0;
       int maxarea=0;
        while(l<r){
          if(height[l]<=height[r]){
            area=height[l]*(r-l);
            l++;
          }
          else{
            area=height[r]*(r-l);
            r--;
          }
          maxarea=Math.max(area,maxarea);
        }
        return maxarea;
    }
}
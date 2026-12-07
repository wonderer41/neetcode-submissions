class Solution {
    public int maxArea(int[] heights) {
        int left = 0;
        int right = heights.length-1;
        int area = 0;

        while(left < right){
            int height = 0;
            int length = right-left;
            if(heights[left]<heights[right]){
                height = heights[left];
                left++;
            }else if(heights[left]>=heights[right]){
                height = heights[right];
                right--;
            }
            if(area <=length*height){
                area = length*height;
            }
            
        }
        return area;
    }
}

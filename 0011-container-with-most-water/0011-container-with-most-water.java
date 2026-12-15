class Solution {
    public int maxArea(int[] height) {
        // int maxArea =0;
        // for(int i=0;i<height.length;i++){
            
        //     for(int j=0;j<height.length;j++){
        //         int area = Math.min(height[j],height[i])*(j-i);
        //         maxArea=Math.max(area,maxArea);
        //     }
        // }
        // return maxArea;
        int right = height.length-1;
        int left =0;
        int maxArea =0;
        
        while(left<right){
            int area = Math.min(height[left],height[right])*(right-left);

            maxArea = Math.max(area,maxArea);

            if(height[left]<height[right]){
                left++;
            }else{
                right--;
            }
        }
        return maxArea;
    }
}
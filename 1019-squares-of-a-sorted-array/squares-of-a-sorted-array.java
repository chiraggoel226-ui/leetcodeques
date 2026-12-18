class Solution {
    public int[] sortedSquares(int[] nums) {
        int n=nums.length;
        int[] ans=new int[n];
        int left=0;
        int right=n-1;
        int j=n-1;
        while(left<=right || j>=0){
            if(Math.abs(nums[left])>Math.abs(nums[right])){
                ans[j]=nums[left]*nums[left];
                left++;
                }
           

           else{
                ans[j]=nums[right]*nums[right];
                right--;
               

            }
            j--;
            }



        
        return ans;

        
    }
}
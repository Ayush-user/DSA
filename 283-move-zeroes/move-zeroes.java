class Solution {
    public void moveZeroes(int[] nums) {
        int index=0;
        for(int i=0;i<nums.length;i++) {
            if(nums[i]!=0) {
                nums[index]=nums[i];
                index++;
            }
        }
        while(index<nums.length) {
            nums[index]=0;
            index++;
        }




        // for(int i=0;i<nums.length;i++) {
        //     if(nums[i]==0) {
        //         int index=i+1;
        //         while(index<nums.length && nums[index]==0) {
        //             index++;
        //         } if(index<nums.length) {
        //             int temp=nums[i];
        //             nums[i]=nums[index];
        //             nums[index]=temp;
        //         }
        //     }
        // }
    }
}
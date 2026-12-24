package Medium.Arrays;

public class sortColors {
  public void sortColor(int[] nums) {
        int st=0;
        int mid=0;
        int end=nums.length-1;
        while(mid<=end){
            if(nums[mid]==0){
                swap(nums,st,mid);
                st++;
                mid++;
            }else if(nums[mid]==1){
                mid++;
            }else{
                swap(nums,mid,end);
                end--;
            }
        }
    }

    void swap(int[] nums, int st, int end){
        int temp = nums[st];
        nums[st] = nums[end];
        nums[end] = temp;
    }
}

import java.util.*;
  class jump{
    public boolean canJump(int[] nums) {
        int maxlen=0;

        for(int i=0;i<nums.length;i++){
            if(i>maxlen){
                return false;
            }
            maxlen=Math.max(maxlen,i+nums[i]);
            
        }
       return true;
    }
}

// Input: nums = [2,3,1,1,4]
// Output: true
// Explanation: here it is all about i+nums[i] here-> 0+2=2,1+3=4,2+1=3,3+1=4,4+4=8 so maxlen is 8 which is greater than length of array so it will return true


    // public int jump2(int[] nums) {
    //     int near=0,far=0,jump=0;
    //     while(far<nums.length-1){
    //         int farthest=0;
    //         for(int i=near;i<=far;i++){
    //             farthest=Math.max(farthest,i+nums[i]);
    //         }
    //         near=far+1;
    //         far=farthest;
    //         jump++;
    //     }
    //     return jump;
    // }
    //in here near is start index, far is last jump index, jump is total count of jumps
    //near=far+1 means starting to next and far ot end of current jump and increase the countof jump such like that

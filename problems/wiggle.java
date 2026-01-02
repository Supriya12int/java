package problems;
class wiggle {
    public int wiggleMaxLength(int[] nums) {
        if(nums.length<2){
            return nums.length;
        }
        int curr=1;
        int prev=0;
        int count=1;

        for(int i=1;i<nums.length;i++){
            curr=nums[i]-nums[i-1];

            if((curr>0 && prev<=0) || (curr<0 && prev>=0)){
                      count++;
                      prev=curr; 
            }
        }
        return count;
        
    }
}

// Input: nums = [1,7,4,9,2,5]
// Output: 6
// Explanation: The entire sequence is a wiggle sequence with differences (6,-3,5,-7,3)
// Another example is [1,4,2,5,3] with differences (3,-2,3,-2)
//so here we check with prevous and after elements with opposite sign after difference
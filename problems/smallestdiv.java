package problems;
import java.util.*;

class smallestdiv {
    public int smallestDivisor(int[] nums, int threshold) {
       int low=1,high=0;

       for(int i:nums){
        high=Math.max(high,i);
       }
       while(low<high){
        int sum=0;
        int mid=low+(high-low)/2;
        for(int i=0;i<nums.length;i++){
            sum+=(nums[i]+mid-1)/mid;
        }
        if(sum<=threshold){
            high=mid;
        }
        else{
            low=mid+1;
        }
       }
        return low;
    }
}

// Input: nums = [1,2,5,9], threshold = 6
// Output: 5
// Explanation: We can get a sum to 17 (1+2+5+9) if the divisor is 1. 
// If the divisor is 4 we can get a sum of 7 (1+1+2+3) and if the divisor is 5 the sum will be 5 (1+1+1+2). 
//what is the use of 6 here is to limit the sum to be less than or equal to 6
//how to divide with 4 :
//1/4=0.25=>1   
//2/4=0.5=>1
//5/4=1.25=>2
//9/4=2.25=>3
//so total=1+1+2+3=7

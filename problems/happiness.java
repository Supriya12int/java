package problems;
import java.util.*;
class happiness {
    public long maximumHappinessSum(int[] happiness, int k) {
        Arrays.sort(happiness);
        long sum=0;
        int n=happiness.length;
          for(int i=0;i<k;i++){
              int val=happiness[n-1-i]-i;
              if(val>0){
                 sum=sum+val;
              } 
           }
        
        return sum;
    }
}
// Input: happiness = [4,3,2,5,6], k = 3
// Output: 12
// Explanation: We can select the top 3 happiness values: 6, 5, and 4.
// After applying the penalties for selecting 3 items, the total happiness is:
// 6 + (5 - 1) + (4 - 2) = 12.

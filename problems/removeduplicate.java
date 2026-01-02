package problems;
//used if arrays is sorted only

import java.util.*;
class removeduplicate {
     static class solution{
       public int removedup(int [] nums){
           int j=0;
           for(int i=1;i<nums.length;i++){
                 if(nums[j]!=nums[i]){
                     nums[++j]=nums[i];
                 }
                   
               }
           
           return j+1;
       }
     }
    
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
         int num[]=new int[n];
         for(int i=0;i<n;i++){
             num[i]=sc.nextInt();
         }
       solution s=new solution();
       int k=s.removedup(num);
       for(int i=0;i<k;i++){
           System.out.print(num[i]+" ");
       }
      
    }
}

//for single element like
//[1,2,2]->1
//[4,1,2,1,2]->4
class Solution {
    public int singleNumber(int[] nums) {
        int ans = 0;

        for (int num : nums) {
            ans = ans ^ num;
        }

        return ans;
    }
}
//for double element like
//[1,2,3,2,1,4]->3,4        
    public List<Integer> singleNumber(int[] nums) {
        int xor = 0;
        for (int num : nums) {
            xor ^= num;
        }

        // Find a set bit (rightmost set bit)
        int setBit = xor & -xor;

        int num1 = 0, num2 = 0;
        for (int num : nums) {
            if ((num & setBit) != 0) {
                num1 ^= num;
            } else {
                num2 ^= num;
            }
        }

        return Arrays.asList(num1, num2);
    }

package problems;
//how to call and return the list statement


import java.util.*;
class listprob{
      public static List<Integer> method(int[]nums){
          List<Integer> list=new ArrayList<>();
         for(int i=0;i<nums.length;i++){
             if(nums[i]<0){
                 list.add(0);
             }
             else{
                 list.add(nums[i]);
             }
         }
         return list;
       
      }

    public static void main(String[]args){
         int nums[]={10,-5,20,-3};
         List<Integer> res=method(nums);
            System.out.println(res+" "); 
          
        
    }
}
package problems;
import java.util.*;
class removeele {
     static class solution{
       public int remove(int []nums,int val){
           int temp=0;
            for(int i=0;i<nums.length;i++){
                if(nums[i]!=val){
                    nums[temp]=nums[i];
                    temp++;
                }
            }
            return temp;
       }
     }
    
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
         int num[]=new int[n];
         int value=sc.nextInt();
         for(int i=0;i<n;i++){
             num[i]=sc.nextInt();
         }
       solution s=new solution();
       int k=s.remove(num,value);
       for(int i=0;i<k;i++){
           System.out.print(num[i]+" ");
       }
      
    }
}
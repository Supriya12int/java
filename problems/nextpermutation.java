package problems;
import java.util.*;
class nextpermutation {
    public static void main(String[] args) {
       int []num={1,3,2};
       int n=num.length;
       int i=n-2;
       
       while(i>=0 && num[i]>=num[i+1]){
           i--;
       }
       if(i>=0){
           int j=n-1;
           while(num[j]<=num[i]){
               j--;
           }
           int temp=num[j];
           num[j]=num[i];
           num[i]=temp;
       }
       int start=i+1;
       int end=n-1;
       
       while(start<end){
           int temp=num[start];
           num[start]=num[end];
           num[end]=temp;
           
           start++;
           end--;
       }
       
       
      for(int k=0;k<n;k++){
          System.out.print(num[k]+" ");
      }
       
       
     }
}
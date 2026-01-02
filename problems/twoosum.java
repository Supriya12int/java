package problems;
import java.util.*;
class twoosum {
     static class solution{
        public int[] twosum(int arr[],int target){
            int ans[]=new int[2];
            for(int i=0;i<arr.length;i++){
                for(int j=i+1;j<arr.length;j++){
                    if(arr[i]+arr[j]==target){
                        ans[0]=i;
                        ans[1]=j;
                    }
                }
            }
            return ans;
        }
     }
    
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
       int n=sc.nextInt();
       int arr[]=new int[n];
       for(int i=0;i<n;i++){
           arr[i]=sc.nextInt();
       }
       int target=sc.nextInt();
       solution s=new solution();
       int []result=s.twosum(arr,target);
       System.out.println(Arrays.toString(result));
      
    }
}
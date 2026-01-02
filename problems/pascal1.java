package problems;
 
import java.util.*;
class pascal1{
    static List<Integer> generaterow(int row){
         long ans=1;
         List<Integer> ansrow=new ArrayList<>();
         ansrow.add(1);
         for(int col=1;col<row;col++){
             ans=ans*(row-col);
             ans=ans/col;
             ansrow.add((int) ans);
         }
         return ansrow;
     }
     static List<List<Integer>> pascal(int N){
           List<List<Integer>> ans=new ArrayList<>();
           for(int i=1;i<=N;i++){
               ans.add(generaterow(i));
           }
           return ans;
     }

    public static void main(String[]args){
         int n=6;
         List<List<Integer>> list=pascal(n);
         for(List<Integer> res:list){
             for(int val:res){
                 System.out.print(val+" ");
             }
             System.out.println();
         }
    }
}
//input=5
//output: what is output? 
//1
//1 1
//1 2 1
//1 3 3 1
//1 4 6 4 1

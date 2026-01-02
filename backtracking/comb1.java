import java.util.*;

class comb1 {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result=new ArrayList<>();
         backtrack(candidates,0,target,new ArrayList(),result);
         return result;
    }
       
   private void backtrack(int []cand,int start,int target, List<Integer> list,List<List<Integer>> res){
           if(target<0){
              return;
           }
           if(target==0){
               res.add(new ArrayList(list));
           }

           for(int i=start;i<cand.length;i++){
               list.add(cand[i]);
               backtrack(cand,i,target-cand[i],list,res);
               list.remove(list.size()-1);
           }
   }

}
//combination sum2 40
class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Set<List<Integer>> res=new HashSet();
        Arrays.sort(candidates);
        backtrack(candidates,0,target,new ArrayList(),res);
        return new ArrayList(res);
    }
    private void backtrack(int[]cand,int start,int target,List<Integer> list,Set<List<Integer>> res){
        if(target<0){
            return;
        }
        if(target==0){
            res.add(new ArrayList(list));
        }
        for(int i=start;i<cand.length;i++){
            list.add(cand[i]);
            backtrack(cand,i+1,target-cand[i],list,res);
            list.remove(list.size()-1);
        }
    }
}
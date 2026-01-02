package problems;
import java.util.*;
class intersection1 {
    public int[] intersection(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        HashSet<Integer> set1=new HashSet<>();
        HashSet<Integer> res=new HashSet<>();

        for(int num:nums1){
            set1.add(num);
        }
        for(int num:nums2){
            if(set1.contains(num)){
                res.add(num);
            }
        }

        int [] ans=new int[res.size()];
        int i=0;
        for(int num:res){
            ans[i++]=num;
        }
      
      return ans;
    }
}
//input: nums1 = [1,2,2,1], nums2 = [2,2]
//output: [2]



//intersection wiht duplicates-350

    public int[] intersect(int[] nums1, int[] nums2) {

        // STEP 1: Create map to store count
        HashMap<Integer, Integer> map = new HashMap<>();

        // STEP 2: Count numbers in nums1
        for (int num : nums1) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // STEP 3: Store result here
        List<Integer> list = new ArrayList<>();

        // STEP 4: Check nums2
        for (int num : nums2) {
            if (map.containsKey(num) && map.get(num) > 0) {
                list.add(num);                // add to answer
                map.put(num, map.get(num) - 1); // reduce count
            }
        }

        // STEP 5: Convert list to array
        int[] ans = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            ans[i] = list.get(i);
        }

        return ans;
    }

//input: nums1 = [4,9,5], nums2 = [9,4,9,8,4]
//output: [4,9]
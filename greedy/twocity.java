import java.util.*;

class twocity {
    public int twoCitySchedCost(int[][] costs) {
        
        Arrays.sort(costs,(a,b)->(a[0]-a[1])-(b[0]-b[1]));

        int total=0;
        int n=costs.length/2;
        for(int i=0;i<n;i++){
            total+=costs[i][0];
        }
        for(int i=n;i<2*n;i++){
            total+=costs[i][1];
        }
       return total;
    }
}

// Input: costs = [[10,20],[30,200],[400,50],[30,20]]
// Output: 110
// Explanation:
// The first person goes to city A for a cost of 10./
//so here for grid always do like that sort and them we didvded into 2 srrays first hals of city a and second half of city b
// The second person goes to city A for a cost of 30.
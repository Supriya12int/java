import java.util.*;
class truck {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        Arrays.sort(boxTypes,(a,b)->b[1]-a[1]);
        int total=0;

        for(int []box:boxTypes){
            if(truckSize==0){
                break;
            }
       

        int boxcount=Math.min(box[0],truckSize);
        total+=boxcount*box[1];
        truckSize-=boxcount;
      }
      return total;
    }
}
// Input: boxTypes = [[1,3],[2,2],[3,1]], truckSize = 4
// Output: 8
// Explanation: You can take all boxes of type 1 (1 box, 3 units) and all boxes of type 2 (2 boxes, 2 units each) and one box of type 3 (1 box, 1 unit).
//so here for boxcount we need min(1,4)=1 then total=1*3=3 and trucksize=4-1=3
//then for second box min(2,3)=2 total=3+2*2    
//trucksize=3-2=1
//then for third box min(3,1)=1 total=7+1*1 
//trucksize=1-1=0
//so final total=8      
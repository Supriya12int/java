
class placeflow {
    
    public static boolean place(int[]arr,int n){
        
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                int left=(i==0)?0:arr[i-1];
                int right=(i==arr.length-1)?0:arr[i+1];
                if(left==0 && right==0){
                    arr[i]=1;
                    n--;
                
                if(n==0){
                    return true;
                }
              }    
            }
        }    
            return n<=0;
        }
    
    
    public static void main(String[] args) {
       int []arr={1,0,0,0,1};
       int n=1;
       if(place(arr,n)){
           System.out.println("true");
       }
       else{
           System.out.println("false");
       }
    }
}

// Input: flowerbed = [1,0,0,0,1], n = 1
// Output: true
// Explanation: You can place a flower at position 2 (0-indexed) without violating the no-adjacent-flowers rule.
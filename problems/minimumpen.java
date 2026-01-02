package problems;
class min {
    public int bestClosingTime(String customers) {
      int pen=0;
      int n=customers.length();
      for(int i=0;i<n;i++){
        if(customers.charAt(i)=='Y'){
            pen++;
        }
      }
      int min=pen;
      int  best=0;

      for(int i=0;i<n;i++){
        if(customers.charAt(i)=='Y') {
             pen--;
         } 
        else{
             pen++;
         }
        if(pen<min){
              min=pen;
              best=i+1;
          }
      }
     
      return best;

    }
}
// Input: customers = "YYNY"
// Output: 2
// Explanation:
// If the shop closes at hour 0, the penalty is 3.
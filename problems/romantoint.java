package problems;
import java.util.*;
class romantoint {
     static class solution{
       public int rtoint(String str){
           Map<Character,Integer> map=Map.of(
             'I',1,'V',5,'X',10,'L',50,'C',100,'D',500,'M',1000);
             
             int res=0;
             
             for(int i=0;i<str.length();i++){
                 int curr=map.get(str.charAt(i));
                 if(i+1<str.length() && curr<map.get(str.charAt(i+1))){
                        res-=curr;
                 } 
                 else{
                     res+=curr;
                 }
             }
             return res;
       }
     }
    
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         String st=sc.next();
       solution s=new solution();
       System.out.println(s.rtoint(st));
      
    }
}

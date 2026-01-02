package problems;
// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;
class plusone {
    public static void main(String[] args) {
        int arr[]={1,2,3};
         String s="";
         for(int i=0;i<arr.length;i++){
             s=s+arr[i];
         }
         int res=Integer.parseInt(s);
          res=res+1;
         String str=Integer.toString(res);
        
         int arr1[]=new int[str.length()];
         for (int i = 0; i < str.length(); i++) {
                arr1[i] = str.charAt(i) - '0';
               }
             System.out.println(Arrays.toString(arr1));
    }
}
class Solution {
    public int[] plusOne(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] + 1 != 10) {
                digits[i] += 1;
                return digits;
            }
            digits[i] = 0;
        }
        
        int[] newDigits = new int[digits.length + 1];
        newDigits[0] = 1;
        return newDigits;        
    }
}

//input: digits = [1,2,3]
//output: [1,2,4]
import java.util.*;
class cookie {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int n=g.length,m=s.length,i=0,j=0;
        while(i<m && j<n){
            if(g[j]<=s[i]) j++;
            i++;
        }
        return j;
    }
}
// Example 1:
// Input: g = [1,2,3], s = [1,1]
// Output: 1
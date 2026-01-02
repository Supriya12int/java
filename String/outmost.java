class outmost {
    public String removeOuterParentheses(String s) {

        StringBuilder res =new StringBuilder();
        int depth=0;
        for(char ch:s.toCharArray()){
            if(ch=='('){
                if(depth>0){
                    res.append(ch);
                }
                depth++;
            }
            else {
                depth--;
                if(depth>0){
                    res.append(ch);
                }
               
            }

        }
        return res.toString();
    }
}

// Input: s = "(()())(())"
// Output: "()()()"
// Explanation: 
// The input string is "(()())(())", with primitive decomposition "(()())" + "(())".
// After removing outer parentheses of each part, this is "()()" + "()" = "()()()".
// so here it is all about  if='('then d++ else d--
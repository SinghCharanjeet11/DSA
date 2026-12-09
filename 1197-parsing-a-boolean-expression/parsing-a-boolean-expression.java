class Solution {
    public boolean parseBoolExpr(String expression) {
        Stack<Character> st= new Stack<>();
        for(char ch: expression.toCharArray()){
            if(ch=='(' || ch==','){
                continue;
            }
            if(ch==')'){
                boolean tr= false;
                boolean fa= false;

                while(st.peek()=='t' || st.peek()=='f' ){
                    char top= st.pop();
                    if(top=='t'){
                        tr= true;
                    }
                    else{
                        fa= true;
                    }
                }
                char op= st.pop();
                if(op=='!'){
                    st.push(tr? 'f' : 't');
                }
                else if(op=='&'){
                    st.push( fa ? 'f': 't');
                }
                else if(op=='|'){
                    st.push( tr ? 't' : 'f');
                }
            }
            else{
                st.push(ch);
            }
        }
        return st.peek()=='t';
    }
}
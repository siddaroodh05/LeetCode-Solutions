class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> pairs=new ArrayList<>();
        backtrack(0,0,n,new StringBuilder(),pairs);
        return pairs;
    }
    void backtrack(int left,int right,int n,StringBuilder str,List<String> pairs){
        if(str.length()== 2*n ){
           pairs.add(str.toString()) ;
           return;
        } 

        if(left <n){
               str.append("(");
               backtrack(left+1,right,n,str,pairs);
               str.deleteCharAt(str.length() - 1); 
        }

        if(right<left){
            str.append(")");
            backtrack(left,right+1,n,str,pairs);
            str.deleteCharAt(str.length() - 1); 
        }
        



    }
}

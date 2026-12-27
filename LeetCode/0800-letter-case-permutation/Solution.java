class Solution {
    public List<String> letterCasePermutation(String s) {
        List<String> ans=new ArrayList<>();
        StringBuilder str=new StringBuilder(s);

        solve(str,ans,0);
        return ans;
        
    }
    void solve(StringBuilder str,List<String> ans,int idx){

        ans.add(str.toString());

        for(int i=idx;i<str.length();i++){

            char ch=str.charAt(i);
            char temp=ch;
            if(Character.isDigit(ch))continue;

            if(Character.isLowerCase(ch)){
                ch=Character.toUpperCase(ch);
            }
            else{
                ch=Character.toLowerCase(ch);
            }

            str.setCharAt(i,ch);
            solve(str,ans,i+1);
            str.setCharAt(i,temp);
           
            
        }
    }
}
class Solution {
    public List<List<String>> partition(String s) {

        List<List<String>> ans=new ArrayList<>();
        backtrack(0,s,new ArrayList<>(),ans);
        return ans;

        
    }
    void backtrack(int start,String s,List<String> palindromelist,List<List<String>> ans){
        if(start == s.length()){
            ans.add(new ArrayList<>(palindromelist));
            return;
        }

        for(int i=start;i<s.length();i++){
            if(!ispalindrome(start,i,s))continue;
            String part=s.substring(start,i+1);
            palindromelist.add(part);
            backtrack(i+1,s,palindromelist,ans);
            palindromelist.remove(palindromelist.size()-1);
        }
    }
    boolean ispalindrome(int start,int i,String s){

        while(start<i){
            if(s.charAt(start)!=s.charAt(i))return false;
            start++;
            i--;
        }
        return true;
    }
}


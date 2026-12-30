class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans=new ArrayList<>();

        solve(s,0,ans,new ArrayList<>());
        return ans;
        
    }
    void solve(String s,int start, List<List<String>> ans,List<String> curr){

        if(start==s.length()){
            ans.add(new ArrayList<>(curr));
            return;
        }

        for(int i = start; i < s.length(); i++){

            if(!ispal(start,i,s))continue;
            String part=s.substring(start,i+1);
            curr.add(part);
            solve(s,i+1,ans,curr);
            curr.remove(curr.size()-1);   
        }

    }

    boolean ispal(int start,int end,String s){

        while(start<end){
            if(s.charAt(start)!=s.charAt(end))return false;
            start++;
            end--;
        }
        return true;
    }
}
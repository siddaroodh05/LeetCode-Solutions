class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> ans=new ArrayList<>();
        solve(s,ans,0,new StringBuilder(),0);
        return ans;
    }

    void solve(String s,List<String> ans,int count,StringBuilder currIP,int idx){

        if(idx==s.length() && count==4){
            ans.add(currIP.toString());
            return;
        }
        if(count==4 && idx<s.length())return;

        for(int i=idx;i<s.length();i++){

            String IPpart=s.substring(idx,i+1);
            if(!isValidIPpart(IPpart))break;
            currIP.append(IPpart);
            count+=1;
            if(count<=3)currIP.append(".");
            solve(s,ans,count,currIP,i+1);

            if(count<=3)currIP.delete(currIP.length()-IPpart.length()-1,currIP.length());
            else  currIP.delete(currIP.length()-IPpart.length(),currIP.length());
            count-=1;
                
        }
    }

    boolean isValidIPpart(String ippart){
        int idx=0;
        boolean isvalid=true;
        if(ippart.length()>1 && ippart.charAt(0)=='0')return false;

        int num=0;
        for(int i=0;i<ippart.length();i++){
            num=num*10+ (ippart.charAt(i)-'0');
        }

        

        

        return num>=0 && num<=255;
    }
}
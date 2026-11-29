class Solution {
    public int lengthOfLastWord(String s) {
        List<String> li=new ArrayList<>();
        StringBuilder ns=new StringBuilder();
        for(int i=s.length()-1;i>=0;i--){
            if(s.charAt(i)!=' '){
                ns.append(s.charAt(i));
            }
            else{
                if(ns.length()>0){
                li.add(ns.toString());
                ns.setLength(0);
                }
            }
        }
        if(ns.length()>0){
            li.add(ns.toString());
        }
        String a=li.get(0);
        return a.length();
    }
}
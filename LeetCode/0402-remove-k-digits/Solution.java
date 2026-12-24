class Solution {
    public String removeKdigits(String num, int k) {
        
        Stack<Character> stack=new Stack<>();

        for(int i=0;i<num.length();i++){
            char digit=num.charAt(i);;
            while(!stack.isEmpty() && stack.peek()>digit && k>0 ){
                stack.pop();
                k--;
            }
            stack.push(digit);
        }

        while(k>0 && !stack.isEmpty()){
            stack.pop();
            k--;
        }

        StringBuilder str=new StringBuilder();
        for(char ch:stack){

            str.append(ch);
        }

        int i=0;

        while(i<str.length() && str.charAt(i)=='0'){
            i++;
        }
        str=new StringBuilder(str.substring(i));
        return str.isEmpty()? "0" :str.toString();

    
    }
}
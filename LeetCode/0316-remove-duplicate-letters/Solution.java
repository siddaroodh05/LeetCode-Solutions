class Solution {
    public String removeDuplicateLetters(String s) {
        Set<Character> set=new HashSet<>();
        Stack<Character> stack=new Stack<>();
        int[] freq=new int[26];
        for(char ch :s.toCharArray()){
            freq[ch-'a']++;
        }

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            freq[ch-'a']--;
            if(set.contains(ch))continue;
            while(!stack.isEmpty() && freq[stack.peek()-'a'] > 0 && ch < stack.peek()){
                  set.remove(stack.peek());
                  stack.pop();
                 
            }
          
            stack.push(ch);
            set.add(ch);
          
        
        }

        StringBuilder str=new StringBuilder();
        while(!stack.isEmpty()){
            str.append(stack.peek());
            stack.pop();
        }
        str.reverse();
        return str.toString();


    }
} 
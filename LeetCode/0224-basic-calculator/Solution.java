class Solution {
    public int calculate(String s) {

        int n=s.length();

        Stack<Integer> stack=new Stack<>();

        int num=0;
        int sum=0;
        int sign=1;


        for( int i = 0 ; i < n ; i++ ) {

            char ch=s.charAt(i);

            if(ch == ' ')continue;

            if(Character.isDigit(ch)) {
                num=num * 10 + (ch-'0');
            }
            
            if(ch =='+'){
                sum += num*sign;
                num=0;
                sign=1;
            }
            else  if(ch =='-'){
                sum+=num*sign;
                num=0;
                sign=-1;
            }

            else if( ch=='('){
                stack.push(sum);
                stack.push(sign);
                num=0;
                sum=0;
                sign=1;
            }
            else if( ch == ')') {
                sum+=num*sign;
                num=0;
                sum =stack.pop() * sum + stack.pop();
                
            }


        }

        sum += num*sign;

        return sum;

        
    }
}
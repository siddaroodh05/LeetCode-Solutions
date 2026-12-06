class Solution {
    public int evalRPN(String[] tokens) {

        Stack<Integer> stack=new Stack<>();
        for(String token:tokens){
            if(token.equals("+") ||token.equals("-") || token.equals("*")|| token.equals("/")){
                int num1=stack.pop();
                int num2=stack.pop();
                int ans=calculate(token,num2,num1);
                stack.push(ans);
            }
            else {
                stack.push(Integer.parseInt(token));
            }
        }

        return stack.isEmpty() ? 0: stack.pop();      
    }
    int calculate(String token,int num1,int num2){

        switch(token){
            case "+" :return num1+num2;
            case "-":return num1-num2;
            case "*":return num1*num2;
            case "/":return num1/num2;
        }
        return 0;
    }
}
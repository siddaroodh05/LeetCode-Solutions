class Solution {
    public String simplifyPath(String path) {

        Stack<String> stack=new Stack<>();
        StringBuilder currpath=new StringBuilder();
        for(int i=0;i<path.length();i++){

            char ch=path.charAt(i);

           if (ch == '/') {

                if (!currpath.isEmpty()) {

                    String dir = currpath.toString();

                    if (dir.equals("..")) {
                        if (!stack.isEmpty()) {
                            stack.pop();
                        }
                    }
                    else if (!dir.equals(".")) {
                        stack.push(dir);
                    }

                    currpath.setLength(0);
                }
            }
            else {
                currpath.append(ch);
            }

        }

        if (!currpath.isEmpty()) {

            String dir = currpath.toString();

            if (dir.equals("..")) {
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            }
            else if (!dir.equals(".")) {
                stack.push(dir);
            }
        }


        StringBuilder ans = new StringBuilder();

        for (String dir : stack) {
            ans.append("/").append(dir);
        }

        return ans.length()==0 ? "/" :ans.toString();
        
    }
}
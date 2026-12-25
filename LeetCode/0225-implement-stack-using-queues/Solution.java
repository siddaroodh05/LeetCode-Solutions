class MyStack {
    Queue<Integer> queue1;
    Queue<Integer> queue2;

    public MyStack() {
        queue1 = new LinkedList<>();
        queue2 = new LinkedList<>();
    }

    public void push(int x) {

        if (queue1.isEmpty()) {
            queue2.offer(x);
        } else {
            queue1.offer(x);
        }

    }

    public int pop() {

        if(queue1.isEmpty()){
            int size=queue2.size();
            while(size>1){
                queue1.offer(queue2.poll());
                size--;
            }
            return queue2.poll();
        }

        int size=queue1.size();
         while(size>1){
                queue2.offer(queue1.poll());
                size--;
            }
            return queue1.poll();

        
    }

    public int top() {

         if(queue1.isEmpty()){
            int size=queue2.size();
            while(size>1){
                queue1.offer(queue2.poll());
                size--;
            }
            int peek= queue2.poll();
            queue1.offer(peek);
            return peek;
        }

        int size=queue1.size();
         while(size>1){
                queue2.offer(queue1.poll());
                size--;
            }
        int peek= queue1.poll();
        queue2.offer(peek);
        return peek;
        
    }

    public boolean empty() {
        if (queue1.isEmpty() && queue2.isEmpty())
            return true;
        return false;
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */
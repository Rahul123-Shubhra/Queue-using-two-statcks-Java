import java.util.LinkedList;
import java.util.Stack;

public class MyQueue {
    Stack <Integer> s1 = new Stack<>();
    Stack <Integer> s2 = new Stack<>();
    public void enqueue(int x){
        while(!s1.isEmpty()){
            s2.push(s1.peek());
            s1.pop();
        }

        s1.add(x);

        while(!s2.isEmpty()){
            s1.push(s2.peek());
            s2.pop();
        }
    }

    public int dequeue(){
        int ans = s1.peek();
        s1.pop();
        return ans;
    }

    public int front(){
        int ans  = s1.peek();
        return ans;
    }

    public boolean isEmpty(){
        return s1.isEmpty();
    }

    public static void main(String args []){
        MyQueue mq = new MyQueue();
        mq.enqueue(12);
        mq.enqueue(17);
        mq.enqueue(23);
        mq.enqueue(45);

        System.out.println(mq.front());
        System.out.println(mq.isEmpty());
        mq.dequeue();
        System.out.println(mq.front());
    }
}

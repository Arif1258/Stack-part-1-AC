import java.util.*;
// //stack using ArrayList
public class Arif {
    static class stack{
        static ArrayList<Integer> list = new ArrayList<>();
        public static boolean isEmpty(){
            return list.size() == 0;
        }
        public static void push(int data){
            list.add(data);
        }
        public static int pop(){
            if(isEmpty()){
                return -1;
            }
            int top = list.get(list.size()-1);
            list.remove(list.size()-1);
            return top; 
        }
        public static int peek(){
            if(isEmpty()){
                return -1;
            }
            int top = list.get(list.size()-1);
            return top;
        }
    }

    //stack using linkedlist
    public class stackB{
        static class Node{
            int data;
            int next;
            Node(int data){
                this.data=data;
                this.next=null;
            }
        }
        static class stack{
            static Node head = null;
            public static boolean isEmpty(){
                return head==null;
            }
            public static void push(int data){
                Node newNode = new Node(data);
                if(isEmpty()){
                    head=newNode;
                    return;
                }
                newNode.next=head;
                head=newNode;
            }
            public static int pop(){
                if(isEmpty()){
                    return -1;
                }
                int top = head.data;
                head = head.next;
                return top;
            }
            public static int peek (){
                if(isEmpty()){
                    return -1;
                }
                return head.data;
            }
        }
    }

    public static void main(String[] args) {
        //using collection frameworks
        Stack<Integer> s = new Stack<>();

        // Stack s = new Stack();
        s.add(1);
        s.add(2);
        s.add(3);
        while(!s.isEmpty()){
            System.out.println(s.peek());
            s.pop();
        }
    }
}


// push at the bottom of the stack
import java.util.Stack;
class Arif{
    public static void pushAtBottom(Stack<Integer> s, int data){
        if(s.isEmpty()){
            s.push(data);
            return;
        }
        int top = s.pop();
        pushAtBottom(s, data);
        s.push(top);
    }

    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);

        pushAtBottom(s, 4);
        while(!isEmpty()){
            System.out.println(s.pop());
        }
        
    }
}

// Reverse a string using a stack
class Arif{
    public static void reverseString(String str){
        Stack<Character> s = new Stack<>();
        int idx = 0;
        while(idx<str.length()){
            s.push(str.CharAt(idx));
            idx++;
        }
        StringBuilder result = new StringBuilder("");
        while(!s.isEmpty()){
            Char curr = s.pop();
            result.append(curr);
        }
        return result.toString();

    }

    public static void main(String args []){
        String str = "abc";
        String result = reverseString(str);
        System.out.println(result);
    }
}

// reverse a stack
class Arif{
    public static void pushAtBottom(Stack<Integer> s, int data){
        if(s.isEmpty()){
            s.push(data);
            return;
        }
        int top = s.pop();
        pushAtBottom(s, data);
        s.push(top);
    }
    public static void reverseStack(Stack<Integer> s){
        if(isEmpty()){
            return;
        }
        int top = s.pop();
        reverseStack(s);
        pushAtBottom(s,top);
    }
    public static void printStack(Stack<Integer> s){
        if(!isEmpty()){
            System.out.println(s.pop());
        }
    }

    public static void main(String args []){
        Stack s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        reverseStack(s);
        printStack(s);

    }

}

// stock span problem ---- stack
class Arif{
    public static void stockSpan(int stocks[] ,int span []){
        Stack<integer> s= new Stack<>();
        span[0] = 1;
        s.push(0);
        for(int i=1;i<stocks.length;i++){
            int currPrice = stocks[i];
            while(!isEmpty() && currPrice > stocks[s.peek]){
                s.pop();
            }
            if(s.isEmpty()){
                span[i] = i+1;
            }else{
                int prevHigh = s.peek();
                span[i] = i-prevHigh;
            }
            s.push(i);
        }
    }
    public static void main(String args []){
        int stocks[] = {100,80,60,70,60,85,100};
        int span[] = new int [stocks.length]
        stockSpan(stocks,span);
        for(int i = 0;i<span.length;i++){
            System.out.println(span[i] + " ");
        }
    }
}

// next greater element ----- stack
// 1. next greater right
// 2. next greater left---only change loop --line 215
// 3. next smaller right---reverse the condition --line 217 --arr[s.peek() >= arr[i]]
// 4. next smaller left----reverse the condition and reverse the the loop both
class Arif{

    public static void main(String args []){
        int arr [] = {6,8,0,1,3};
        Stack<Integer> s = new Stack<>();
        int nxtGreater[] = new int[arr.length];

        for(int i = arr.length-1;i>=0;i++){
            while(!isEmpty() && arr[s.peek() <= arr[i]]){
                s.pop();
            }
            if(s.isEmpty()){
                nxtGreater[i] = -1;
            }else{
                nxtGreater[i] = arr[s.peek()];
            }
            s.push(i);
        }
        for(int i=0;i<nxtGreater.length;i++){
            System.out.print(nxtGreater[i] + " ");
        }
        System.out.println();
    }
}
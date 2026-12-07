import java.util.ArrayList;
import java.util.Stack;

public class ArrayStack {
   static ArrayList<Integer> list = new ArrayList<>();
        public static boolean isEmpty(){
           return list.isEmpty();
        }
        public static void push(int data){
            list.add(data);
        }
        public static int pop(){
            int top = list.getLast();
            list.removeLast();
            return  top;
        }
        public static int peak(){
            return list.getLast();
        }

    static void main(String[] args) {
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        s.push(5);
        s.push(6);

        while (!s.isEmpty()){
            System.out.println(s.peek());
            s.pop();
        }

    }
}

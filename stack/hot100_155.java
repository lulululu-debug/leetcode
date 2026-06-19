package stack;

import java.util.*;
/*最小栈
MinStack
push 5
push 3
push 7
getMin
pop
top
getMin
 */
public class hot100_155 {
    static class MinStack{
        Stack<Integer> data;
        Stack<Integer> min;
        
        public MinStack(){
            data = new Stack<>();
            min = new Stack<>();
        }

        public void push(int x){
            data.push(x);
            if(min.isEmpty()){
                min.push(x);
            }else{
                min.push(Math.min(x, min.peek()));
            }
        }
        public void pop(){
            if(!data.isEmpty()){
               data.pop();
            min.pop(); 
            }
        }

        public int top(){
            return data.peek();
        }

        public int getMin(){
            return min.peek();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        MinStack stack = new MinStack();
        for(int i = 0; i < n; i++) {
            String line = sc.nextLine().trim();
            if(line.length()==0)
                continue;
            String[] parts = line.split("\\s+");
            String op = parts[0];
            switch (op) {
                case "push":
                    stack.push(Integer.parseInt(parts[1])); 
                    break;
                case "pop":
                    stack.pop();
                    break;
                case "top":
                    System.out.println(stack.top());
                    break;
                case "getMin":
                    System.out.println(stack.getMin());
                    break;
            }
        }
    }
}

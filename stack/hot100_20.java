package stack;

import java.util.Scanner;
import java.util.Stack;

/*有效的括号:遇到左括号把期望的右括号压入栈中，遇到右括号开始匹配是否和栈中的一致，
最后栈空就为true
输入：(()) 输出：true
 */
public class hot100_20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        Stack<Character> stack = new Stack<>();
        for(char c: s.toCharArray()){
            if(c=='('){
                stack.push(')');
            }else if(c=='['){
                stack.push(']');
            }else if (c=='{') {
                stack.push('}');    
            }else{
                if (stack.isEmpty()||stack.pop()!=c) {
                    System.out.println(false);
                    return;
                }
            }
        }
        System.out.println(stack.isEmpty());
    }
}

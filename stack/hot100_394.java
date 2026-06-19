package stack;
import java.util.*;
/*字符串解码:
3[a2[c]] 输出：accaccacc
 */
class hot100_394 {
    public static String decodeString(String s){
        Stack<Integer> numStack = new Stack<>();
        Stack<StringBuilder> strStack = new Stack<>();

        StringBuilder curr = new StringBuilder();
        int num = 0;

        for(char c:s.toCharArray()){
            //数字有可能是两位数
            if(Character.isDigit(c)){
                num = num*10 + (c-'0');
            }else if(c=='['){
                numStack.push(num);
                strStack.push(curr);
                num = 0;
                curr = new StringBuilder();
            }else if(c==']'){
                int repeat = numStack.pop();
                StringBuilder prev = strStack.pop();
                for(int i = 0; i<repeat; i++){
                    prev.append(curr);
                }
                curr = prev;
            }else{
                curr.append(c);
            }
        }
        return curr.toString();
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(decodeString(s));
    }
}
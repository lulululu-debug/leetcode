package stack;
import java.util.*;

/*每日温度 单调栈
73 74 75 71 69 72 76 73
1 1 4 2 1 1 0 0
 */
public class hot100_739 {
    public static int[] dailyTemperatures(int[] temperatures){
        int n = temperatures.length;
        int[] ans = new int[n];
        //栈里面保存还没有找到答案的，从栈底到栈顶越来越小
        Stack<Integer> stack = new Stack<>();

        for(int i = 0; i<n ;i++){
            //如果此时温度大看是否可以帮助栈顶找到答案
            while(!stack.isEmpty()&&temperatures[i]>temperatures[stack.peek()]){
                int idx = stack.pop();
                ans[idx] = i - idx;
            }
            stack.push(i);
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] arr= sc.nextLine().split("\\s+");
        int n = arr.length;
        int[] temperatures = new int[n];
        for(int i = 0; i < n; i++){
            temperatures[i] = Integer.parseInt(arr[i]);
        }
        int[] ans = dailyTemperatures(temperatures);
        for(int i = 0 ;i < n ;i++){
            System.out.print(ans[i]);

            if(i != n-1){
                System.out.print(" ");
            }
        }
    }
    
}
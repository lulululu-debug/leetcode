package stack;
import java.util.*;
/*柱状图中最大的矩形
输入：heights = [2,1,5,6,2,3] 
输出：10
 */
public class hot100_84 {
 public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] arr = sc.nextLine().split("\\s+");

        int n = arr.length;

        int[] heights = new int[n];

        for (int i = 0; i < n; i++) {
            heights[i] = Integer.parseInt(arr[i]);
        }

        System.out.println(largestRectangleArea(heights));
    }

    public static int largestRectangleArea(int[] heights) {

        int n = heights.length;

        int[] h = new int[n + 2];

        for (int i = 0; i < n; i++) {
            h[i + 1] = heights[i];
        }

        Stack<Integer> stack = new Stack<>();

        stack.push(0);

        int ans = 0;
        for (int i = 1; i < h.length; i++) {
            //维持栈的单调递增性，当遇到非单调递增说明找到栈内，即未处理元素，的第一个更小的元素，
            // 此时这个元素i就是栈顶元素的右边第一个更小元素，而栈顶元素弹出之后的peek就是mid的左边第一个更小元素
            while (h[i] < h[stack.peek()]) {

                int mid = stack.pop();
                //left是左边第一个更小元素
                int left = stack.peek();
                //i是右边第一个更小元素
                int width = i - left - 1;

                int area = h[mid] * width;

                ans = Math.max(ans, area);
            }

            stack.push(i);
        }

        return ans;
    }
}

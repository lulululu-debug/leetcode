import java.util.*;
/*乘积最大子数组
必须同时维护最大乘积和最小乘积：maxDP，minDP
maxDP[i]:以nums[i]结尾的最大乘积
nums[i],可能来自于：自己单独开始；接在之前最大值后面；接在之前最小值后面
 */
public class hot100_152 {
    public static int maxProduct(int[]nums){
        int n = nums.length;
        int[] maxDP = new int[n];
        int[] minDP = new int[n];
        maxDP[0] = nums[0];
        minDP[0] = nums[0];
        int res = nums[0];
        for (int i = 1; i < n; i++) {
            int a = nums[i];
            int b = maxDP[i-1]*nums[i];
            int c = minDP[i-1]*nums[i];
            maxDP[i] = Math.max(a, Math.max(b, c));
            minDP[i] = Math.max(a, Math.max(b, c));
            res = Math.max(res, maxDP[i]);
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        System.out.println(maxProduct(nums));
    }
}

import java.util.*;
/*爬楼梯(动态规划)
dp[i]=dp[i−1]+dp[i−2]
*/
public class hot100_70 {
    public static int climbStair(int n){
        if(n==1){
            return 1;
        }
        int[] dp = new int[n+1];
        dp[1] = 1;
        dp[2] = 2;
        for (int i = 3; i <= n; i++) {
            dp[i] = dp[i-1]+dp[i-2];
        }
        return dp[n];
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(climbStair(n));
    }
}

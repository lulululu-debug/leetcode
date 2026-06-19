package mldp;
import java.util.*;
/*最小路径和
dp[i][j]表示从左上角走到i，j的最小路径和；
第一行，只能一直向右，dp[0][j]=dp[0][j-1]+grid[0][j]
第一列，只能一直向下，dp[i][0]=dp[i-1][0]+grid[i][0]
*/
public class hot100_64 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int[][] grid = new int[m][n];

        for(int i = 0; i < m ; i++){
            for(int j = 0; j < n; j++){
                grid[i][j] = sc.nextInt();
            }
        }

        int[][] dp = new int[m][n];

        dp[0][0] = grid[0][0];

        for(int i = 1; i < m; i++){
            dp[i][0] = dp[i-1][0]+grid[i][0];
        }

        for(int j = 1; j < n; j++){
            dp[0][j] = dp[0][j-1]+grid[0][j];
        }

        for(int i = 1; i < m; i++){
            for(int j = 1; j < n; j++){
                dp[i][j] = Math.min(dp[i-1][j], dp[i][j-1])+grid[i][j];
            }
        }

        System.out.println(dp[m-1][n-1]);
    }
}

package mldp;
import java.util.*;
/*编辑距离
dp[i][j]表示word1[0..i-1]和word2[0..j-1]的编辑距离，word1前i个字符变成word2前j个字符所需最少操作数
如果word1[i-1]==word2[j-1]，则dp[i][j]=dp[i-1][j-1]
否则，dp[i][j]=min(dp[i-1][j]+1, dp[i][j-1]+1, dp[i-1][j-1]+1)
输入示例：
horse
ros
输出：3
*/
public class hot100_72 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String word1 = sc.nextLine();
        String word2 = sc.nextLine();

        int m = word1.length();
        int n = word2.length();

        int[][] dp = new int[m+1][n+1];

        for(int i = 0; i <= m; i++){
            dp[i][0] = i;
        }
        for(int j = 0; j <= n; j++){
            dp[0][j] = j;
        }
        for(int i = 1; i <= m; i++){
            for(int j = 1; j <= n; j++){
                if(word1.charAt(i-1)==word2.charAt(j-1)){
                    dp[i][j]=dp[i-1][j-1];
                }else{
                    dp[i][j] = Math.min(dp[i-1][j]+1, Math.min(dp[i][j-1]+1, dp[i-1][j-1]+1));
                }
            }
        }
        System.out.println(dp[m][n]);
    }
}

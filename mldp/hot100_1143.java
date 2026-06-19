package mldp;
import java.util.*;
/*最长公共子序列
dp[i][j]表示text1[0..i-1]和text2[0..j-1]的最长公共子序列长度
如果text1[i-1]==text2[j-1]，则dp[i][j]=dp[i-1][j-1]+1
否则，dp[i][j]=max(dp[i-1][j], dp[i][j-1])
输入示例：
abcde   
ace
输出：3 

 */
public class hot100_1143 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text1 = sc.nextLine();
        String text2 = sc.nextLine();

        int m = text1.length();
        int n = text2.length();

        int[][] dp = new int[m+1][n+1];

        for(int i = 1; i <= m; i++){
            for(int j = 1; j <= n; j++){
                if(text1.charAt(i-1)==text2.charAt(j-1)){
                    dp[i][j] = dp[i-1][j-1]+1;
                }else{
                    dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
                }
            }
        }
        System.out.println(dp[m][n]);
    }
    
}
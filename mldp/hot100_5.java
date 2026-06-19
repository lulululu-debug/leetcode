package mldp;

import java.util.Scanner;

/*最长回文子串
给你一个字符串 s，找到 s 中最长的回文子串。 
示例 1：
输入：s = "babad"
输出："aba"
定义dp[i][j]表示s[i..j]是否是回文串
状态转移方程：dp[i][j] = (s[i] == s[j]) && dp[i+1][j-1]
边界条件：dp[i][i] = true, dp[i][i+1] = (s[i] == s[i+1])
 */
public class hot100_5 {
    public static String longestParlindrom(String s){
        int n = s.length();
        boolean[][] dp = new boolean[n][n];

        int start = 0;
        int maxLen = 1;

        for(int i = n-1; i >=0; i--){
            for(int j = i; j < n; j++){
                if(s.charAt(i)==s.charAt(j)){
                    if(j-i<=2){
                        dp[i][j]=true;
                    }else{
                        dp[i][j] = dp[i+1][j-1];
                    }
                }
                if(dp[i][j]&&j-i+1>maxLen){
                    maxLen = j - i +1;
                    start = i;
                }
            }
        }
        return s.substring(start,start+maxLen);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(longestParlindrom(s));
    }
    
}
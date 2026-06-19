import java.util.*;
/**
 * 32. 最长有效括号
 * 给你一个只包含 '(' 和 ')' 的字符串，找出最长有效（格式正确且连续）括号子串的长度。
()(())  输出6 
*/
public class hot100_32 {
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int n = s.length();
        int[] dp = new int[n];
        int ans = 0;
        for(int i = 1; i<n; i++){
            if(s.charAt(i)==')'){
                if(s.charAt(i-1)=='('){
                    dp[i] = 2;
                    if(i>=2){
                        dp[i]+=dp[i-2];
                    }
                }else{
                    int pre = i - dp[i-1] -1;
                    if(pre>0&&s.charAt(pre)=='('){
                        dp[i] = dp[i-1]+2;
                        if(pre>0){
                            dp[i]+=dp[pre-1];
                        }
                    }
                    ans = Math.max(ans, dp[i]);
                }
            }
            
        }
        System.out.println(ans);
    }
}

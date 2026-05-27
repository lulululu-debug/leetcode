import java.util.*;
/*单词拆分
leetcode
2
leet
code
输出true
*/
public class hot100_139 {
    public static boolean wordBreak(String s, List<String> wordDict) {

        // 转成HashSet，加快查找
        Set<String> set = new HashSet<>(wordDict);

        int n = s.length();

        // dp[i]：前i个字符是否可以拆分
        boolean[] dp = new boolean[n + 1];

        // 空字符串
        dp[0] = true;

        // 枚举终点
        for (int i = 1; i <= n; i++) {

            // 枚举切分点
            for (int j = 0; j < i; j++) {

                // 前半部分可拆分
                // 后半部分在字典中
                if (dp[j] &&
                        set.contains(s.substring(j, i))) {

                    dp[i] = true;

                    // 已经找到一种方案
                    break;
                }
            }
        }

        return dp[n];
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        int n = Integer.parseInt(sc.nextLine());

        List<String> wordDict = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            wordDict.add(sc.nextLine());
        }

        System.out.println(wordBreak(s, wordDict));
    }
}

import java.util.*;
/*划分字母区间
ababcbacadefegdehijhklij
输出9 7 8 
*/
public class hot100_763 {
     public static List<Integer> partitionLabels(String s) {

        // last[c] 表示字符 c 最后一次出现的位置
        int[] last = new int[26];

        // 记录每个字符最后出现位置
        for (int i = 0; i < s.length(); i++) {
            last[s.charAt(i) - 'a'] = i;
        }

        List<Integer> res = new ArrayList<>();

        // start：当前区间起点
        int start = 0;

        // end：当前区间终点
        int end = 0;

        for (int i = 0; i < s.length(); i++) {

            // 更新当前区间最远边界
            end = Math.max(end, last[s.charAt(i) - 'a']);

            // 到达区间右边界
            if (i == end) {

                // 区间长度
                res.add(end - start + 1);

                // 下一个区间开始
                start = i + 1;
            }
        }

        return res;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        List<Integer> ans = partitionLabels(s);

        for (int num : ans) {
            System.out.print(num + " ");
        }
    }
}

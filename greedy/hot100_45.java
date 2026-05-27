import java.util.*;
/*跳跃游戏Ⅱ
5
2 3 1 1 4
输出2
*/
public class hot100_45 {
    public static int jump(int[] nums){
         // step：跳跃次数
        int step = 0;

        // end：当前这一跳的最远边界
        int end = 0;

        // farthest：下一跳能够到达的最远位置
        int farthest = 0;

        // 最后一个位置不用再跳
        for (int i = 0; i < nums.length - 1; i++) {

            // 更新下一步最远距离
            farthest = Math.max(farthest, i + nums[i]);

            // 到达当前跳跃边界
            // 必须进行下一次跳跃
            if (i == end) {

                step++;

                // 更新新的边界
                end = farthest;
            }
        }
        return step;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        System.out.println(jump(nums));
    }
}

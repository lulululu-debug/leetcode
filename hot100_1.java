import java.util.*;
/**
 * 输入示例：
4
2 7 11 15
9
输出：0 1
 */
public class hot100_1 {

    public static int[] twoSum(int[] nums, int target) {

        // key: 数值
        // value: 下标
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            int need = target - nums[i];

            // 如果之前出现过 need
            if (map.containsKey(need)) {
                return new int[]{map.get(need), i};
            }

            // 存当前数字
            map.put(nums[i], i);
        }

        return new int[]{-1, -1};
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 输入数组长度
        int n = sc.nextInt();

        int[] nums = new int[n];

        // 输入数组
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        // 输入 target
        int target = sc.nextInt();

        int[] ans = twoSum(nums, target);

        System.out.println(ans[0] + " " + ans[1]);
    }
}
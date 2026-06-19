import java.util.*;
/*前k个高频元素
输入示例：
 * 6 2
 * 1 1 1 2 2 3
 *
 * 输出：
 * 1 2
*/
public class hot100_347 {
    public static int[] topKFrequent(int[] nums, int k) {

        // 统计频率
        Map<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // 小根堆：频率小的在前
        PriorityQueue<int[]> heap =
                new PriorityQueue<>((a, b) -> a[1] - b[1]);

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            int num = entry.getKey();
            int freq = entry.getValue();

            heap.offer(new int[]{num, freq});

            // 堆大小超过k，弹出最小频率
            if (heap.size() > k) {
                heap.poll();
            }
        }

        int[] res = new int[k];

        // 从后往前填
        for (int i = k - 1; i >= 0; i--) {
            res[i] = heap.poll()[0];
        }

        return res;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        int[] ans = topKFrequent(nums, k);

        for (int i = 0; i < ans.length; i++) {

            if (i > 0) {
                System.out.print(" ");
            }

            System.out.print(ans[i]);
        }

        sc.close();
    }
}

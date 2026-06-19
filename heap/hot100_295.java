/*数据流中的中位数
["MedianFinder","addNum","addNum","findMedian","addNum","findMedian"]
[[],[1],[2],[],[3],[]]
输出：[null,null,null,1.5,null,2.0]
*/
import java.util.*;
public class hot100_295 {

    static class MedianFinder {

        // 大根堆
        PriorityQueue<Integer> maxHeap;

        // 小根堆
        PriorityQueue<Integer> minHeap;

        public MedianFinder() {

            maxHeap = new PriorityQueue<>((a, b) -> b - a);

            minHeap = new PriorityQueue<>();
        }

        public void addNum(int num) {
            //保存较小的一半
            maxHeap.offer(num);
            //保存较大的一半
            minHeap.offer(maxHeap.poll());

            if (minHeap.size() > maxHeap.size()) {
                maxHeap.offer(minHeap.poll());
            }
        }

        public double findMedian() {

            if (maxHeap.size() > minHeap.size()) {
                return maxHeap.peek();
            }

            return (maxHeap.peek() + minHeap.peek()) / 2.0;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 输入方法名数组
        String methodsLine = sc.nextLine();

        // 输入参数数组
        String paramsLine = sc.nextLine();

        // 去掉最外层 []
        methodsLine = methodsLine.substring(1, methodsLine.length() - 1);

        // 分割方法名
        String[] methods = methodsLine.split(",");

        // 去掉双引号
        for (int i = 0; i < methods.length; i++) {
            methods[i] = methods[i].replace("\"", "").trim();
        }

        // 解析参数
        List<List<Integer>> params = parseParams(paramsLine);

        List<String> ans = new ArrayList<>();

        MedianFinder mf = null;

        for (int i = 0; i < methods.length; i++) {

            String method = methods[i];

            if (method.equals("MedianFinder")) {

                mf = new MedianFinder();

                ans.add("null");

            } else if (method.equals("addNum")) {
                //获得List<Integer>里面的第一个参数
                int num = params.get(i).get(0);

                mf.addNum(num);

                ans.add("null");

            } else if (method.equals("findMedian")) {
                ans.add(String.valueOf(mf.findMedian()));
            }
        }

        System.out.println("[" + String.join(",", ans) + "]");

        sc.close();
    }

    // 解析参数数组
    public static List<List<Integer>> parseParams(String s) {

        List<List<Integer>> res = new ArrayList<>();

        int i = 0;

        while (i < s.length()) {

            if (s.charAt(i) == '[') {

                i++;

                List<Integer> cur = new ArrayList<>();

                StringBuilder num = new StringBuilder();

                while (i < s.length() && s.charAt(i) != ']') {

                    char c = s.charAt(i);

                    if (Character.isDigit(c) || c == '-') {

                        num.append(c);

                    } else if (c == ',') {

                        if (num.length() > 0) {
                            cur.add(Integer.parseInt(num.toString()));
                            num.setLength(0);
                        }
                    }

                    i++;
                }

                if (num.length() > 0) {
                    cur.add(Integer.parseInt(num.toString()));
                }

                res.add(cur);
            }

            i++;
        }

        return res;
    }
}

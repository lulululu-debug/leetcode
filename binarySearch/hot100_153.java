package binarySearch;
import java.util.*;
/*寻找旋转排序数组中的最小值
思想：二分查找方法，首先找到旋转点，然后根据旋转点的位置判断target在左边还是右边，再进行二分查找
二分查找方法
输入：7
4 5 6 7 0 1 2
输出：0
*/
public class hot100_153 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for(int i = 0; i<n; i++){
            nums[i] = sc.nextInt();
        }
        int left = 0;
        int right = n-1;
        while (left<right) {
            int mid = left + (right-left)/2;
            if (nums[right]<nums[mid]) {
                left = mid + 1;
            }else{
                right = mid;
            }
        }
        System.out.println(nums[left]);
    }
}

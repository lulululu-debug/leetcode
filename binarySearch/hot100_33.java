package binarySearch;
import java.util.*;
/*搜索旋转排序数组
思想：二分查找方法，首先找到旋转点，然后根据旋转点的位置判断target在左边还是右边，再进行二分查找
二分查找方法
输入：7
4 5 6 7 0 1 2
0
输出：4
*/
public class hot100_33 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for(int i = 0; i<n; i++){
            nums[i]=sc.nextInt();
        }
        int left = 0;
        int right = n-1;
        int target = sc.nextInt();
        while(left<=right){
            int mid = left + (right-left)/2;
            if(nums[mid]==target){
                System.out.println(mid);
                return;
            }
            //左半部分有序
            if(nums[left]<=nums[mid]){
                if(nums[left]<=target&&target<=nums[mid]){
                    right = mid-1;
                }else{
                    left = mid+1;
                }
            }
            //右半部分有序
            else{
                if(nums[mid]<=target&&target<=nums[right]){
                    left = mid+1;
                }else{
                    right = mid-1;
                }
            }
        }
        System.out.println(-1);
    }
}

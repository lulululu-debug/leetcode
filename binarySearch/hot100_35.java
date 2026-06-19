package binarySearch;
import java.util.*;
/*搜索插入位置
二分查找方法
输入：4
1 3 5 6
2
输出：1
*/
public class hot100_35 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for(int i = 0; i<n; i++){
            nums[i] = sc.nextInt();
        }
        int target = sc.nextInt();
        int left = 0;
        int right = n-1;
        while(left<=right){
            int mid = left+(right-left)/2;
            if(nums[mid]==target){
                System.out.println(mid);
                return;
            }else if(nums[mid]<target){
                left = mid+1;
            }else{
                right = mid-1;
            }
        }
        System.out.println(left);
    }
}

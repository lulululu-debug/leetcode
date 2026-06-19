package binarySearch;

import java.util.Scanner;

/*在排序数组中查找元素的第一个和最后一个位置
思路：使用两次二分查找，第一次查找第一个大于等于target的位置，第二次查找第一个大于target的位置
输入：6
5 7 7 8 8 10
8
输出：3 4
 */
public class hot100_34 {
    public static int lowerBound(int[] nums, int target){
        int left = 0;
        int right = nums.length-1;
        while(left<=right){
            int mid = left + (right-left)/2;
            if(nums[mid]<target){
                left = mid+1;
            }else{
                right = mid-1;
            }
        }
        return left;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for(int i = 0; i<n; i++){
            nums[i] = sc.nextInt();
        }
        int target = sc.nextInt();
        int left = lowerBound(nums, target);
        if(left==n || nums[left]!=target){
            System.out.println("-1 -1");
            return;
        }
        int right = lowerBound(nums, target+1)-1;
        System.out.println(left + " "+ right);
    }
}

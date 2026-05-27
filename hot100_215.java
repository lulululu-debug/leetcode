import java.util.*;
/**数组中第k个最大元素
输入：
6
3 2 1 5 6 4
2
输出： 5
*/
public class hot100_215 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for(int i = 0; i<n; i++){
            nums[i] = sc.nextInt();
        }
        int k = sc.nextInt();
        System.out.println(findkthLargest(nums, k));
    }
    //快速选择
    public static int findkthLargest(int[] nums,int k) {
        int target = nums.length - k;
        int left = 0;
        int right = nums.length-1;
        while (true) { 
            int pivotIndex = partition(nums, left, right);
            if(pivotIndex==target){
                return nums[pivotIndex];
            }else if(pivotIndex<target){
                left = pivotIndex+1;
            }else{
                right = pivotIndex-1;
            }
        }
    }
    /*
    j负责寻找比基准值小的的元素；i标记小于基准值区域的末尾边界
    */
    public static int partition(int[]nums,int left,int right){
        int pivot = nums[right];
        int i = left;
        for(int j=left; j<right;j++){
            if(nums[i]<pivot){
                swap(nums,i,j);
                i++;
            }
        }
        swap(nums, i, right);
        return i;
    }
    public static void swap(int[] nums,int i,int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    } 
}

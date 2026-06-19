package binarySearch;
import java.util.*;
/*
寻找两个正序数组的中位数
思想：二分查找,每次将两个数组分成两部分，
保证左边部分的元素个数等于右边部分的元素个数（如果总元素个数为奇数，则左边部分比右边部分多一个元素）。
然后比较左边部分的最大值和右边部分的最小值，如果满足条件则找到了中位数，否则调整分割位置继续二分查找。
输入：
2
1 3
1
2
输出：2.0
*/ 
public class hot100_4 {
    public static double findMedianSortedArrays(int[] nums1, int[] nums2){
        if (nums1.length>nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }
        int m = nums1.length;
        int n = nums2.length;
        int left = 0;
        int right = m;
        while (left<=right) {
            int i = left + (right-left)/2;
            int j = (m+n+1)/2 - i;
            int Aleft = (i==0)?Integer.MIN_VALUE:nums1[i-1];
            int Aright = (i==m)?Integer.MAX_VALUE:nums1[i];
            int Bleft = (j==0)?Integer.MIN_VALUE:nums2[j-1];
            int Bright = (j==n)?Integer.MAX_VALUE:nums2[j];
            if(Aleft<=Bright&&Bleft<=Aright){
                if((m+n)%2==1){
                    return Math.max(Aleft, Bleft);
                }else{
                    return (Math.max(Aleft, Bleft)+Math.min(Aright, Bright))/2.0;
                }
            }else if (Aleft>Bright) {
                right = i-1;
            }
            else{
                left = i+1;
            }         
        }
        return 0;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int[] nums1 = new int[m];
        for(int i = 0; i<m; i++){
            nums1[i]=sc.nextInt();
        }
        int n = sc.nextInt();
        int[] nums2 = new int[n];
        for(int j = 0; j<n; j++){
            nums2[j]=sc.nextInt();
        }
        System.out.println(findMedianSortedArrays(nums1, nums2));
    }
}

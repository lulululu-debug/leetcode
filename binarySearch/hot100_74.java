package binarySearch;
import java.util.*;
/*
搜索二维矩阵
二分查找方法
输入：3 4
1 3 5 7
10 11 16 20
23 30 34 60
3
输出：true
 */
public class hot100_74 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int[][] matrix = new int[m][n];
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                matrix[i][j] = sc.nextInt();
            }
        }
        int target = sc.nextInt();
        int left = 0;
        int right = m*n-1;
        while(left<=right){
            int mid = left + (right-left)/2;
            int row = mid/n;
            int col = mid%n;
            int value = matrix[row][col];
            if(value==target){
                System.out.println("true");
                return;
            }else if(value<target){
                left = mid+1;
            }else{
                right = mid-1;
            }
        }
        System.out.println("false");
    }
}

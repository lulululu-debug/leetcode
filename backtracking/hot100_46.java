package backtracking;
import java.util.*;
/*
全排列
思路：回溯法
输入：3
输出：
[[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
 */
public class hot100_46 {
    static List<List<Integer>> res = new ArrayList<>();
    static List<Integer> path = new ArrayList<>();
    static boolean[] used;
    public static void dfs(int[] nums){
        if(path.size()==nums.length){
            res.add(new ArrayList<>(path));
            return;
        }
        for(int i = 0; i<nums.length; i++){
            if(used[i]){
                continue;
            }
            used[i]=true;
            path.add(nums[i]);
            dfs(nums);
            path.remove(path.size()-1);
            used[i]=false;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for(int i = 0; i<n; i++){
            nums[i] = sc.nextInt();
        }
        used = new boolean[n];
        dfs(nums);
        for(List<Integer> list:res){
            for(int num:list){
                System.out.print(num+" ");
            }
            System.out.println();
        }
    }
}

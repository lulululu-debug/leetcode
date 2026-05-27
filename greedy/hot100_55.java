import java.util.*; 
/*跳跃游戏：本质上是维护当前所有可达位置能覆盖到哪里
5
2 3 1 1 4
输出true
*/
public class hot100_55 {
    public static boolean canJump(int[] nums){
        // farthest 表示当前能够到达的最远位置
        int farthest = 0;

        for (int i = 0; i < nums.length; i++) {
            // 如果当前位置都到不了
            // 说明后面更不可能到达
            if(i>farthest){
                return false;
            }
            farthest = Math.max(farthest, i+nums[i]);
            if(farthest>=nums.length-1){
                return true;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        System.out.println(canJump(nums));
    }
}

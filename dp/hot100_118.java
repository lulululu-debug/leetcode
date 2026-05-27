import java.util.*;
/*杨辉三角
输入5
1 
1 1 
1 2 1 
1 3 3 1 
1 4 6 4 1
规律：每一行的第一个和最后一个数都是 1
中间位置：dp[i][j] = dp[i-1][j-1]+dp[i-1][j]
 */
public class hot100_118 {
    public static List<List<Integer>> generate(int numRows){
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < numRows; i++) {
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j <= i; j++) {
                if(j==0||j==i){
                    row.add(1);
                }else{
                    int val = res.get(i-1).get(j-1)+res.get(i-1).get(j);
                    row.add(val);
                }
            }
            res.add(row);
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numRows = sc.nextInt();
        List<List<Integer>> ans = generate(numRows);
        for(List<Integer> row:ans){
            for(int num:row){
                System.out.print(num+" ");
            }
            System.out.println();
        }
    }
}

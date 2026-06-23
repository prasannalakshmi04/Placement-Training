//DYNAMIC PROGRAMMING-To calculate any sub problem only once in life time
import java.util.*;

import javax.swing.tree.TreeNode;
public class Main {
    //Fibanocci Series
    static int fiboRecFunCallCount = 0, fiboMemoFunCallCount = 0;
    static int dp[];
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        dp = new int[n+1];
        System.out.println(nthTerm(n));
        System.out.println(fiboRec(n)+" Recursion Count: "+fiboRecFunCallCount);
        System.out.println(fiboMemo(n)+ " DP Count: "+ fiboMemoFunCallCount);
    }
    static int nthTerm(int n){
        int a = 0, b = 1,c = 0;
        for(int i = 2;i<=n;i++){
            c = a+b;
            a = b;
            b = c;
        }
        return c;
    }
    static int fiboRec(int n){
        fiboRecFunCallCount++;
        if(n<=1) return n;
        return fiboRec(n-1)+fiboRec(n-2);
    }
    static int fiboMemo(int n){
        fiboMemoFunCallCount++;
        if(n<=1) return dp[n] = n;
        if(dp[n]!=0) return dp[n];
        return dp[n] = fiboMemo(n-1)+fiboMemo(n-2);
    }
    //PROBLEM-108 (House Robber)-Linear DP
    public int rob(int[] nums) {
        if(nums.length == 0) return 0;
        if(nums.length == 1) return nums[0];
        if(nums.length == 2) return Math.max(nums[0],nums[1]);
        int[] loot = new int[nums.length];
        loot[0] = nums[0];
        loot[1] = Math.max(nums[0],nums[1]);
        for(int i = 2;i<nums.length;i++){
            loot[i] = Math.max(loot[i-1],loot[i-2]+nums[i]);
        }
        return loot[nums.length-1];
    }

    //PROBLEM-213 (House Robber-2)
    public int rob(int[] nums) {
        if(nums.length == 0) return 0;
        if(nums.length == 1) return nums[0];
        if(nums.length == 2) return Math.max(nums[0],nums[1]);
        int[] loot = new int[nums.length];
        int[] lootlast = new int[nums.length];
        loot[0] = nums[0];
        lootlast[1] = nums[1];
        lootlast[2] = Math.max(nums[1],nums[2]); 
        loot[1] = Math.max(nums[0],nums[1]);
        for(int i = 2;i<nums.length-1;i++){
            loot[i] = Math.max(loot[i-1],loot[i-2]+nums[i]);
        }
        for(int i = 3;i<nums.length;i++){
            lootlast[i] = Math.max(lootlast[i-1],lootlast[i-2]+nums[i]);
        }
        return Math.max(loot[nums.length-2],lootlast[nums.length-1]);
    }
    //PROBLEM-337 (House Robber-3)
        public int rob(TreeNode root) {
        int[] result = dfs(root);
        return Math.max(result[0],result[1]);
    }
    static int[] dfs(TreeNode curr){
        if(curr == null) return new int[]{0,0};
        int left[] = dfs(curr.left);
        int right[] = dfs(curr.right);
        int notrob = Math.max(left[0],left[1])+Math.max(right[0],right[1]);
        int rob = curr.val+left[0]+right[0];
        return new int[]{notrob,rob};
    }

    //PROBLEM-300 (Longest Increasing Subsequence)
    //error

    //PROBLEM-322 (Coin Change)
 
    
}

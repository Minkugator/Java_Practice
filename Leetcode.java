import java.util.*;

class Leetcode {
    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;

        int[] pos = new int[n / 2 + 1];
        int[] neg = new int[n / 2 + 1];

        int x = 0, y = 0;

        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                pos[x++] = nums[i];
            } else {
                neg[y++] = nums[i];
            }
        }

        int a = 0, b = 0;

        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                nums[i] = pos[a++];
            } else {
                nums[i] = neg[b++];
            }
        }

        return nums;
    }

    public static void main(String[] args) {
        Leetcode obj = new Leetcode();

        int[] nums = { 3, 1, -2, -5, 2, -4 };

        int[] ans = obj.rearrangeArray(nums);

        System.out.println(Arrays.toString(ans));
    }
}
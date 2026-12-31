class Solution {
    public int[] findErrorNums(int[] nums) {
        int n = nums.length;
        int[] cnt = new int[n + 1];          // index 0 unused, boxes 1..n

        for (int x : nums) cnt[x]++;

        int rep = -1, miss = -1;
        for (int v = 1; v <= n; v++) {
            if (cnt[v] == 2) rep = v;
            if (cnt[v] == 0) miss = v;
        }
        return new int[]{rep, miss};
    }
}
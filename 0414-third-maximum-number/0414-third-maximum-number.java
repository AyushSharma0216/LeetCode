class Solution {
    public int thirdMax(int[] nums) {
        long fl = Long.MIN_VALUE, sl = Long.MIN_VALUE, tl = Long.MIN_VALUE;

        for (int x : nums) {
            if (x == fl || x == sl || x == tl) continue;   // skip duplicates

            if (x > fl) {
                tl = sl;
                sl = fl;
                fl = x;
            } else if (x > sl) {
                tl = sl;
                sl = x;
            } else if (x > tl) {
                tl = x;
            }
        }

        return tl == Long.MIN_VALUE ? (int) fl : (int) tl;   // no third → return max
    }
}
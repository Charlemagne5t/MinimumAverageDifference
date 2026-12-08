class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] ps = new long[n];
        ps[0] = nums[0];
        for (int i = 1; i < n; i++) {
            ps[i] = ps[i - 1] + nums[i];
        }

        long dif = Integer.MAX_VALUE;
        int res = -1;

        for (int i = 0; i < n; i++) {
            long l = ps[i] / (i + 1);
            long r;
            if (i != n - 1) {
                r = (ps[n - 1] - ps[i]) / (n - 1 - i);
            } else r = 0;
            if (Math.abs(l - r) < dif) {
                dif = Math.abs(l - r);
                res = i;
            }
        }

        return res;
    }
}
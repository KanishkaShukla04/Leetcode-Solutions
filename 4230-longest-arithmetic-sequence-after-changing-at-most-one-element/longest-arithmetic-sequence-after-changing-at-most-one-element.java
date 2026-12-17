class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        left[1] = 2;

        for(int i=2; i<n; i++)
        {
            if(nums[i] - nums[i-1] == nums[i-1] - nums[i-2]) {
                left[i] = left[i-1] + 1;
            }
            else
            {
                left[i] = 2;
            }
        }

        right[n-1] = 1;
        right[n-2] = 2;

        for(int i=n-3; i>=0; i--) {
            if(nums[i+1] - nums[i] == nums[i+2] - nums[i+1]) {
                right[i] = right[i+1] + 1;
            }
            else
            {
                right[i] = 2;
            }
        }

        int ans = Math.max(left[n-1], right[0]);

        ans = Math.max(ans, 1 + right[1]);
        ans = Math.max(ans, 1 + left[n-2]);

        for(int i=1; i<n-1; i++) {
            ans = Math.max(ans, Math.max(left[i], right[i]));

            if(i == 0)
            {
                ans = Math.max(ans, 1 + right[i+1]);
            }
            else if(i == n-1)
            {
                ans = Math.max(ans, 1+left[i-1]);
            }
            else
            {
                ans = Math.max(ans, 1+left[i-1]);
                ans = Math.max(ans, 1+right[i+1]);
                int diff = nums[i+1] - nums[i-1];

                if(diff%2 != 0)
                {
                    continue;
                }

                diff /= 2;

                int leftLen = 1;
                int rightLen = 1;

                if(i>=2 && nums[i-1] - nums[i-2] == diff) {
                    leftLen = left[i-1];
                }

                if(i+2 < n && nums[i+2] - nums[i+1] == diff) {
                    rightLen = right[i+1];
                }

                ans = Math.max(ans, leftLen + 1 + rightLen);

            }
            
        }

        return Math.min(ans, n);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
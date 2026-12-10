class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n * 2];
        
        for (int i = 0; i < n ; i++){
            ans[i] = nums[i];
            ans[i + n] = nums[i];
        }

        return ans;
    }
}

///// 10 Dec | Concatenation of Array | Arrays | ALONE (syntax lookups) | 2 min | Time O(n), Space O(n), | Lesson: % wraps an index; Java syntax rusty

// technically quicker because no % is performed although it says that on the speed test same space tho.


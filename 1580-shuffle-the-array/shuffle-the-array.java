class Solution {
    public int[] shuffle(int[] nums, int n) {
        int i =0;
        int j =n;
        int k = 0;
        int[] ans = new int[nums.length];
        while(i<n && j<nums.length && k<nums.length){
            ans[k] = nums[i++];
            ans[k+1] = nums[j++];
           k = k+2;
        }
        return ans;
    }
}
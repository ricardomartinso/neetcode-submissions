class Solution {
    public boolean hasDuplicate(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int selectedValue = nums[i];
            for (int j = i + 1; j < nums.length; j++) {
                if (selectedValue == nums[j]) {
                    return true;
                }
            }
        }
        return false;
    }
}
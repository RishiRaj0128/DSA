class Solution {
    public void sortColors(int[] nums) {

        int left = 0;
        int right = nums.length - 1;

        // Move all 0s to the beginning
        while (left < nums.length) {
            if (nums[left] == 0) {
                left++;
            } else {
                break;
            }
        }

        for (int i = left + 1; i < nums.length; i++) {
            if (nums[i] == 0) {
                int temp = nums[left];
                nums[left] = nums[i];
                nums[i] = temp;
                left++;
            }
        }

        // Move all 2s to the end
        while (right >= 0) {
            if (nums[right] == 2) {
                right--;
            } else {
                break;
            }
        }

        for (int i = right - 1; i >= 0; i--) {
            if (nums[i] == 2) {
                int temp = nums[right];
                nums[right] = nums[i];
                nums[i] = temp;
                right--;
            }
        }
    }
}
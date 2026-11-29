package y2006;

public class findMin {
    public int findMin(int[] nums) {
        int left = 0, right = nums.length - 1;
        while (left < right) {// 如果区间里只有1个元素 直接返回
            int mid = left + (right - left) / 2;
            if (nums[mid] > nums[right]) {
                // min在右半段
                left = mid + 1;
            } else {
                // mid可能是最小值也可能不是
                right = mid;
            }
        }
        return nums[left];
    }

    public static void main(String[] args) {
        findMin findMin = new findMin();
        System.out.println(findMin.findMin(new int[]{3, 4, 5, 1, 2}));
        System.out.println(findMin.findMin(new int[]{4, 5, 6, 7, 0, 1, 2}));
        System.out.println(findMin.findMin(new int[]{1, 2, 3, 4, 5}));
    }
}

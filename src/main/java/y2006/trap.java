package y2006;

public class trap {
    public int trap(int[] height) {

        int result = 0;
        int leftMax = 0, rightMax = 0;
        int left = 0, right = height.length - 1;
        while (left < right) {
            leftMax = Math.max(leftMax, height[left]);
            rightMax = Math.max(rightMax, height[right]);
            if (leftMax < rightMax) {
                result += (leftMax - height[left++]);
            } else {
                result += (rightMax - height[right--]);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        trap trap = new trap();
        System.out.println(trap.trap(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}));
        System.out.println(trap.trap(new int[]{4, 2, 0, 3, 2, 5}));
    }
}

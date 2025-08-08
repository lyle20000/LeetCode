public class MaxArea {
    /**
     * 题目：盛最多水的容器
     * 描述：给定一个长度为 n 的整数数组 height 。有 n 条垂线，第 i 条线的两个端点是 (i, 0) 和 (i, height[i]) 。
     * 找出其中的两条线，使得它们与 x 轴共同构成的容器可以容纳最多的水。返回容器可以储存的最大水量。
     * 说明：不能倾斜容器。
     * <p>
     * 示例 1：
     * 输入：[1,8,6,2,5,4,8,3,7]
     * 输出：49
     * 解释：容器能够容纳水的最大值为 49（由高度为8和7的垂线，间距7组成）。
     * <p>
     * 示例 2：
     * 输入：height = [1,1]
     * 输出：1
     */
    public int maxArea(int[] height) {
        // 步骤1：初始化双指针，分别指向数组的最左端和最右端
        int left = 0; // 左指针，起始位置为数组第一个元素
        int right = height.length - 1; // 右指针，起始位置为数组最后一个元素

        // 步骤2：初始化变量，记录最大水量
        int maxWater = 0;

        // 步骤3：使用双指针遍历，直到两指针相遇
        while (left < right) {
            // 步骤4：计算当前容器的宽度（左右指针之间的距离）
            int width = right - left;

            // 步骤5：计算当前容器的高度（取两条垂线中较矮的那条，因为水会从矮的一侧溢出）
            int currentHeight = Math.min(height[left], height[right]);

            // 步骤6：计算当前容器的水量（宽度 × 高度），并更新最大水量
            int currentWater = width * currentHeight;
            maxWater = Math.max(maxWater, currentWater);

            // 步骤7：移动指针，寻找可能更大的水量
            // 关键逻辑：移动较矮的指针，因为移动较高的指针只会使宽度减小，水量必然减少
            if (height[left] < height[right]) {
                left++; // 左指针右移（尝试找到更高的垂线）
            } else {
                right--; // 右指针左移（尝试找到更高的垂线）
            }
        }

        // 步骤8：返回最大水量
        return maxWater;
    }
}
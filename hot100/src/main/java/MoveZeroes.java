
/**
 * 题目：移动零
 * 描述：给定一个数组 nums，编写一个函数将所有 0 移动到数组的末尾，同时保持非零元素的相对顺序。
 * 要求：必须在不复制数组的情况下原地对数组进行操作。
 *
 * 示例 1:
 * 输入: nums = [0,1,0,3,12]
 * 输出: [1,3,12,0,0]
 *
 * 示例 2:
 * 输入: nums = [0]
 * 输出: [0]
 */
public class MoveZeroes {
    public void moveZeroes(int[] nums) {
        // 步骤1：处理边界情况：如果数组为空或长度为0，直接返回
        if (nums == null || nums.length == 0) {
            return;
        }

        // 步骤2：定义一个指针，记录非零元素应该存放的位置（初始为0）
        int nonZeroIndex = 0;

        // 步骤3：第一次遍历数组，将所有非零元素移到数组前端
        for (int i = 0; i < nums.length; i++) {
            // 若当前元素是非零值
            if (nums[i] != 0) {
                // 将非零元素放到nonZeroIndex指向的位置
                nums[nonZeroIndex] = nums[i];
                // 指针后移，为下一个非零元素预留位置
                nonZeroIndex++;
            }
            // 若当前元素是0，不做处理，继续遍历
        }

        // 步骤4：第二次遍历数组，从nonZeroIndex位置开始填充0
        // 此时nonZeroIndex之前的位置已放满非零元素，之后的位置需要全部置为0
        for (int i = nonZeroIndex; i < nums.length; i++) {
            nums[i] = 0;
        }
    }
}
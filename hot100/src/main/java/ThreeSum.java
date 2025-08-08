import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 题目：三数之和
 * 描述：给你一个整数数组 nums ，判断是否存在三元组 [nums[i], nums[j], nums[k]] 满足 i != j、i != k 且 j != k，
 * 同时还满足 nums[i] + nums[j] + nums[k] == 0 。请返回所有和为 0 且不重复的三元组。
 * 注意：答案中不可以包含重复的三元组。
 *
 * 示例 1：
 * 输入：nums = [-1,0,1,2,-1,-4]
 * 输出：[[-1,-1,2],[-1,0,1]]
 *
 * 示例 2：
 * 输入：nums = [0,1,1]
 * 输出：[]
 *
 * 示例 3：
 * 输入：nums = [0,0,0]
 * 输出：[[0,0,0]]
 */
public class ThreeSum {
    public List<List<Integer>> threeSum(int[] nums) {
        // 步骤1：创建结果列表，用于存储所有符合条件的三元组
        List<List<Integer>> result = new ArrayList<>();

        // 步骤2：处理边界情况：数组长度小于3时，不可能存在三元组，返回空列表
        if (nums == null || nums.length < 3) {
            return result;
        }

        // 步骤3：对数组进行排序
        // 排序的作用：1.方便跳过重复元素 2.便于使用双指针查找
        Arrays.sort(nums);

        // 步骤4：遍历数组，固定第一个数（i为三元组的第一个元素索引）
        // 遍历到倒数第三个元素即可（保证后面有两个元素）
        for (int i = 0; i < nums.length - 2; i++) {
            // 优化：如果当前数大于0，由于数组已排序，后面的数都更大，三数之和不可能为0，直接结束循环
            if (nums[i] > 0) {
                break;
            }

            // 步骤5：跳过重复的第一个元素，避免出现重复三元组
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            // 步骤6：初始化双指针，寻找另外两个元素
            int left = i + 1; // 左指针，指向第一个元素右侧的第一个元素
            int right = nums.length - 1; // 右指针，指向数组最后一个元素

            // 步骤7：双指针遍历，寻找满足条件的另外两个元素
            while (left < right) {
                // 计算当前三数之和
                int sum = nums[i] + nums[left] + nums[right];

                if (sum == 0) {
                    // 步骤8：找到符合条件的三元组，加入结果列表
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));

                    // 步骤9：跳过重复的左指针元素，避免重复三元组
                    while (left < right && nums[left] == nums[left + 1]) {
                        left++;
                    }
                    // 步骤10：跳过重复的右指针元素，避免重复三元组
                    while (left < right && nums[right] == nums[right - 1]) {
                        right--;
                    }

                    // 步骤11：移动双指针，继续寻找其他可能的组合
                    left++;
                    right--;
                } else if (sum < 0) {
                    // 步骤12：总和小于0，需要增大总和，左指针右移（指向更大的数）
                    left++;
                } else {
                    // 步骤13：总和大于0，需要减小总和，右指针左移（指向更小的数）
                    right--;
                }
            }
        }

        // 步骤14：返回所有符合条件的三元组
        return result;
    }
}


import java.util.HashSet;
import java.util.Set;

/**
 * 题目：最长连续序列
 * 描述：给定一个未排序的整数数组 nums ，找出数字连续的最长序列（不要求序列元素在原数组中连续）的长度。
 * 要求设计并实现时间复杂度为 O(n) 的算法。
 *
 * 示例 1：
 * 输入：nums = [100,4,200,1,3,2]
 * 输出：4
 * 解释：最长数字连续序列是 [1, 2, 3, 4]，长度为 4。
 *
 * 示例 2：
 * 输入：nums = [0,3,7,2,5,8,4,6,0,1]
 * 输出：9
 *
 * 示例 3：
 * 输入：nums = [1,0,1,2]
 * 输出：3
 */
public class LongestConsecutive {
    public int longestConsecutive(int[] nums) {
        // 步骤1：处理边界情况：如果数组为空，直接返回0
        if (nums == null || nums.length == 0) {
            return 0;
        }

        // 步骤2：构建哈希集合，存储所有数字
        // 作用1：去重（重复数字不影响结果，避免重复处理）
        // 作用2：实现O(1)时间的存在性查询
        Set<Integer> numSet = new HashSet<>();
        for (int num : nums) {
            numSet.add(num);
        }

        // 步骤3：初始化变量，记录最长连续序列的长度
        int maxLength = 0;

        // 步骤4：遍历集合中的每个数字，寻找可能的序列起点
        for (int num : numSet) {
            // 步骤5：判断当前数字是否为序列的起点
            // 只有当num-1不在集合中时，num才是序列的起点（否则它属于某个序列的中间部分）
            if (!numSet.contains(num - 1)) {
                int currentNum = num; // 当前序列的起点数字
                int currentLength = 1; // 当前序列的长度（至少包含起点本身）

                // 步骤6：从起点开始，向后查询连续数字，扩展序列
                // 只要currentNum+1存在于集合中，就继续扩展
                while (numSet.contains(currentNum + 1)) {
                    currentNum++; // 移动到下一个连续数字
                    currentLength++; // 序列长度加1
                }

                // 步骤7：更新最长序列长度
                maxLength = Math.max(maxLength, currentLength);
            }
        }

        // 步骤8：返回最长连续序列的长度
        return maxLength;
    }
}
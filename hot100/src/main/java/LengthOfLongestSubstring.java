import java.util.HashSet;
import java.util.Set;

/**
 * 题目：无重复字符的最长子串
 * 描述：给定一个字符串 s ，请你找出其中不含有重复字符的 最长 子串 的长度。
 * 子串是指字符串中连续的字符序列。
 *
 * 示例 1:
 * 输入: s = "abcabcbb"
 * 输出: 3
 * 解释: 无重复字符的最长子串是 "abc"，长度为 3。
 *
 * 示例 2:
 * 输入: s = "bbbbb"
 * 输出: 1
 * 解释: 无重复字符的最长子串是 "b"，长度为 1。
 *
 * 示例 3:
 * 输入: s = "pwwkew"
 * 输出: 3
 * 解释: 无重复字符的最长子串是 "wke"，长度为 3。
 */
public class LengthOfLongestSubstring {
    public int lengthOfLongestSubstring(String s) {
        // 步骤1：创建哈希集合，用于记录当前窗口中已出现的字符（实现O(1)时间的重复检查）
        Set<Character> charSet = new HashSet<>();
        // 步骤2：初始化变量
        int maxLength = 0; // 记录最长无重复子串的长度
        int left = 0; // 左指针，代表当前窗口的左边界

        // 步骤3：右指针遍历字符串，不断扩展窗口右边界
        for (int right = 0; right < s.length(); right++) {
            // 当前要加入窗口的字符
            char currentChar = s.charAt(right);

            // 步骤4：如果当前字符已在窗口中（出现重复），需要移动左指针缩小窗口
            // 直到窗口中不再包含当前字符
            while (charSet.contains(currentChar)) {
                // 移除左指针指向的字符（从窗口中排除）
                charSet.remove(s.charAt(left));
                // 左指针右移，缩小窗口范围
                left++;
            }

            // 步骤5：将当前字符加入窗口（此时窗口中无重复）
            charSet.add(currentChar);

            // 步骤6：计算当前窗口长度（right - left + 1），更新最大长度
            maxLength = Math.max(maxLength, right - left + 1);
        }

        // 步骤7：返回最长无重复子串的长度
        return maxLength;
    }
}

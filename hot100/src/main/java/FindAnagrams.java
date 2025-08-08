import java.util.ArrayList;
import java.util.List;

/**
 * 题目：找到字符串中所有字母异位词
 * 描述：给定两个字符串 s 和 p，找到 s 中所有 p 的异位词的子串，返回这些子串的起始索引。
 * 异位词指由相同字母重新排列形成的字符串（字符种类和数量相同，顺序不同）。
 *
 * 示例 1:
 * 输入: s = "cbaebabacd", p = "abc"
 * 输出: [0,6]
 * 解释: 起始索引 0 的子串 "cba" 和索引 6 的子串 "bac" 是 "abc" 的异位词。
 *
 * 示例 2:
 * 输入: s = "abab", p = "ab"
 * 输出: [0,1,2]
 */
public class FindAnagrams {
    public List<Integer> findAnagrams(String s, String p) {
        // 步骤1：创建结果列表，用于存储符合条件的起始索引
        List<Integer> result = new ArrayList<>();
        int sLen = s.length();  // 字符串s的长度
        int pLen = p.length();  // 字符串p的长度

        // 步骤2：处理边界情况：如果s的长度小于p，不可能存在符合条件的子串，直接返回空列表
        if (sLen < pLen) {
            return result;
        }

        // 步骤3：创建频率数组，记录26个小写字母的出现次数（a-z对应索引0-25）
        // pFreq：存储p中每个字符的频率
        // sFreq：存储s中当前滑动窗口内每个字符的频率
        int[] pFreq = new int[26];
        int[] sFreq = new int[26];

        // 步骤4：初始化频率数组
        // 遍历p的每个字符，记录其频率
        // 同时遍历s的前pLen个字符（初始窗口），记录其频率
        for (int i = 0; i < pLen; i++) {
            pFreq[p.charAt(i) - 'a']++;  // p中字符频率+1
            sFreq[s.charAt(i) - 'a']++;  // s初始窗口中字符频率+1
        }

        // 步骤5：检查初始窗口（s的前pLen个字符）是否是p的异位词
        if (isEqual(pFreq, sFreq)) {
            result.add(0);  // 起始索引0符合条件，加入结果
        }

        // 步骤6：滑动窗口移动，继续检查后续可能的子串
        // 窗口从索引1开始，直到sLen - pLen（保证窗口长度为pLen）
        for (int i = 1; i <= sLen - pLen; i++) {
            // 移除窗口左侧离开的字符（即i-1位置的字符），频率-1
            sFreq[s.charAt(i - 1) - 'a']--;
            // 加入窗口右侧新进入的字符（即i + pLen - 1位置的字符），频率+1
            sFreq[s.charAt(i + pLen - 1) - 'a']++;

            // 检查当前窗口是否是p的异位词
            if (isEqual(pFreq, sFreq)) {
                result.add(i);  // 当前起始索引i符合条件，加入结果
            }
        }

        // 步骤7：返回所有符合条件的起始索引
        return result;
    }

    // 辅助方法：判断两个频率数组是否完全相同（即两个字符串是否为异位词）
    private boolean isEqual(int[] arr1, int[] arr2) {
        for (int i = 0; i < 26; i++) {
            if (arr1[i] != arr2[i]) {
                return false;  // 有一个字符频率不同，不是异位词
            }
        }
        return true;  // 所有字符频率相同，是异位词
    }
}
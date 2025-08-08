import java.util.*;

/**
 * 题目：字母异位词分组
 * 描述：给定一个字符串数组，将字母异位词组合在一起。可以按任意顺序返回结果列表。
 * 异位词指由相同字母重新排列形成的字符串（字符种类和数量相同，顺序不同）。
 *
 * 示例 1:
 * 输入: strs = ["eat", "tea", "tan", "ate", "nat", "bat"]
 * 输出: [["bat"],["nat","tan"],["ate","eat","tea"]]
 *
 * 示例 2:
 * 输入: strs = [""]
 * 输出: [[""]]
 *
 * 示例 3:
 * 输入: strs = ["a"]
 * 输出: [["a"]]
 */
public class GroupAnagrams {
    public List<List<String>> groupAnagrams(String[] strs) {
        // 步骤1：创建哈希表，用于存储分组结果
        // 键(key)：排序后的字符串（作为异位词的统一标识）
        // 值(value)：属于该组的所有异位词列表
        Map<String, List<String>> groupMap = new HashMap<>();

        // 步骤2：遍历字符串数组中的每个字符串
        for (String str : strs) {
            // 步骤3：将当前字符串转换为字符数组（方便排序）
            char[] charArray = str.toCharArray();

            // 步骤4：对字符数组排序（排序后，异位词会得到相同的字符序列）
            Arrays.sort(charArray);

            // 步骤5：将排序后的字符数组转回字符串，作为哈希表的键
            String key = new String(charArray);

            // 步骤6：检查哈希表中是否已存在该键
            // 如果不存在，创建一个新的列表并放入哈希表
            if (!groupMap.containsKey(key)) {
                groupMap.put(key, new ArrayList<>());
            }

            // 步骤7：将当前字符串加入对应键的列表中（完成分组）
            groupMap.get(key).add(str);
        }

        // 步骤8：将哈希表中所有的值（分组后的列表）转换为结果列表并返回
        return new ArrayList<>(groupMap.values());
    }
}

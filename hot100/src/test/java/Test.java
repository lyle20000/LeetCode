import java.util.Arrays;
import java.util.List;


//测试GroupAnagrams
public class Test {
    public static void main(String[] args) {
    }

    @org.junit.Test
    public void GroupAnagramsTest() {
        GroupAnagrams solution = new GroupAnagrams();

        // 示例测试
        String[] strs1 = {"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.println(solution.groupAnagrams(strs1)); // 输出 [["bat"],["nat","tan"],["ate","eat","tea"]]

        String[] strs2 = {""};
        System.out.println(solution.groupAnagrams(strs2)); // 输出 [[""]]

        String[] strs3 = {"a"};
        System.out.println(solution.groupAnagrams(strs3)); // 输出 [["a"]]
    }

    @org.junit.Test
    public void LongestConsecutiveTest() {
        LongestConsecutive solution = new LongestConsecutive();

        // 测试示例
        int[] nums1 = {100, 4, 200, 1, 3, 2};
        System.out.println(solution.longestConsecutive(nums1)); // 输出：4

        int[] nums2 = {0, 3, 7, 2, 5, 8, 4, 6, 0, 1};
        System.out.println(solution.longestConsecutive(nums2)); // 输出：9

        int[] nums3 = {1, 0, 1, 2};
        System.out.println(solution.longestConsecutive(nums3)); // 输出：3
    }

    @org.junit.Test
    public void MoveZeroesTest() {
        MoveZeroes solution = new MoveZeroes();

        // 测试示例
        int[] nums1 = {0, 1, 0, 3, 12};
        solution.moveZeroes(nums1);
        System.out.println(Arrays.toString(nums1)); // 输出：[1, 3, 12, 0, 0]

        int[] nums2 = {0};
        solution.moveZeroes(nums2);
        System.out.println(Arrays.toString(nums2)); // 输出：[0]
    }

    @org.junit.Test
    public void MaxAreaTest() {
        MaxArea solution = new MaxArea();

        // 测试示例
        int[] height1 = {1,8,6,2,5,4,8,3,7};
        System.out.println(solution.maxArea(height1)); // 输出：49

        int[] height2 = {1,1};
        System.out.println(solution.maxArea(height2)); // 输出：1
    }

    @org.junit.Test
    public void ThreeSumTest() {
        ThreeSum solution = new ThreeSum();

        // 测试示例
        int[] nums1 = {-1, 0, 1, 2, -1, -4};
        System.out.println(solution.threeSum(nums1)); // 输出：[[-1, -1, 2], [-1, 0, 1]]

        int[] nums2 = {0, 1, 1};
        System.out.println(solution.threeSum(nums2)); // 输出：[]

        int[] nums3 = {0, 0, 0};
        System.out.println(solution.threeSum(nums3)); // 输出：[[0, 0, 0]]
    }

    @org.junit.Test
    public void LengthOfLongestSubstringTest() {
        LengthOfLongestSubstring solution = new LengthOfLongestSubstring();

        // 测试示例
        String s1 = "abcabcbb";
        System.out.println(solution.lengthOfLongestSubstring(s1)); // 输出：3

        String s2 = "bbbbb";
        System.out.println(solution.lengthOfLongestSubstring(s2)); // 输出：1

        String s3 = "pwwkew";
        System.out.println(solution.lengthOfLongestSubstring(s3)); // 输出：3
    }

    @org.junit.Test
    public void FindAnagramsTest() {
        FindAnagrams solution = new FindAnagrams();

        // 测试示例
        String s1 = "cbaebabacd", p1 = "abc";
        System.out.println(solution.findAnagrams(s1, p1)); // 输出：[0, 6]

        String s2 = "abab", p2 = "ab";
        System.out.println(solution.findAnagrams(s2, p2)); // 输出：[0, 1, 2]
    }







}



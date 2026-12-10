package LeetCode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
 * url: https://leetcode.com/problems/smallest-string-with-swaps/description/?envType=daily-question&envId=2026-12-02
 * 
 * You are given a string s, and an array of pairs of indices in the string pairs where pairs[i] = [a, b] indicates 2 indices(0-indexed) of the string.

You can swap the characters at any pair of indices in the given pairs any number of times.

Return the lexicographically smallest string that s can be changed to after using the swaps.

 

Example 1:

Input: s = "dcab", pairs = [[0,3],[1,2]]
Output: "bacd"
Explaination: 
Swap s[0] and s[3], s = "bcad"
Swap s[1] and s[2], s = "bacd"
Example 2:

Input: s = "dcab", pairs = [[0,3],[1,2],[0,2]]
Output: "abcd"
Explaination: 
Swap s[0] and s[3], s = "bcad"
Swap s[0] and s[2], s = "acbd"
Swap s[1] and s[2], s = "abcd"
Example 3:

Input: s = "cba", pairs = [[0,1],[1,2]]
Output: "abc"
Explaination: 
Swap s[0] and s[1], s = "bca"
Swap s[1] and s[2], s = "bac"
Swap s[0] and s[1], s = "abc"
 

Constraints:

1 <= s.length <= 10^5
0 <= pairs.length <= 10^5
0 <= pairs[i][0], pairs[i][1] < s.length
s only contains lower case English letters.
 */
public class Smallest_String_With_Swaps_1202 {

	public int find(int n, int[] parents) {
		while (n != parents[n]) {
			parents[n] = parents[parents[n]]; // AI's suggestion -> easier to find parent
			n = parents[n];
		}
		return n;
	}

	public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
		int l = s.length();
		int[] parents = new int[l];
		for (int ind = 0; ind < l; ind++) {
			parents[ind] = ind;
		}

		for (List<Integer> pair : pairs) {
			int left = find(pair.get(0), parents);
			int right = find(pair.get(1), parents);
			parents[left] = right;
		}

		Map<Integer, List<Integer>> groups = new HashMap<>();
		for (int ind = 0; ind < l; ind++) {
			int root = find(parents[ind], parents);
			List<Integer> val = groups.getOrDefault(root, new ArrayList<>());
			val.add(ind);
			groups.put(root, val);
		}

		StringBuilder sb = new StringBuilder(s);
		for (Map.Entry<Integer, List<Integer>> entry : groups.entrySet()) {
			List<Integer> indices = entry.getValue();
			char[] chars = new char[indices.size()];
			for (int i = 0; i < indices.size(); i++) {
				chars[i] = s.charAt(indices.get(i));
			}
			Arrays.sort(chars);
			for (int i = 0; i < indices.size(); i++) {
				sb.setCharAt(indices.get(i), chars[i]);
			}
		}

		return sb.toString();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}

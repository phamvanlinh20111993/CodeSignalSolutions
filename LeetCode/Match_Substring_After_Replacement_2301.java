package LeetCode;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * url: https://leetcode.com/problems/match-substring-after-replacement/description/?envType=daily-question&envId=2026-12-09
 * 
 * You are given two strings s and sub. You are also given a 2D character array mappings where mappings[i] = [oldi, newi] indicates that you may perform the following operation any number of times:

Replace a character oldi of sub with newi.
Each character in sub cannot be replaced more than once.

Return true if it is possible to make sub a substring of s by replacing zero or more characters according to mappings. Otherwise, return false.

A substring is a contiguous non-empty sequence of characters within a string.

 

Example 1:

Input: s = "fool3e7bar", sub = "leet", mappings = [["e","3"],["t","7"],["t","8"]]
Output: true
Explanation: Replace the first 'e' in sub with '3' and 't' in sub with '7'.
Now sub = "l3e7" is a substring of s, so we return true.
Example 2:

Input: s = "fooleetbar", sub = "f00l", mappings = [["o","0"]]
Output: false
Explanation: The string "f00l" is not a substring of s and no replacements can be made.
Note that we cannot replace '0' with 'o'.
Example 3:

Input: s = "Fool33tbaR", sub = "leetd", mappings = [["e","3"],["t","7"],["t","8"],["d","b"],["p","b"]]
Output: true
Explanation: Replace the first and second 'e' in sub with '3' and 'd' in sub with 'b'.
Now sub = "l33tb" is a substring of s, so we return true.

 

Constraints:

1 <= sub.length <= s.length <= 5000
0 <= mappings.length <= 1000
mappings[i].length == 2
oldi != newi
s and sub consist of uppercase and lowercase English letters and digits.
oldi and newi are either uppercase or lowercase English letters or digits.
 * 
 */
public class Match_Substring_After_Replacement_2301 {

	public boolean isMatch(Character s, Character sub, Map<Character, Set<Character>> m) {
		if (s.equals(sub))
			return true;
		if (!m.containsKey(sub))
			return false;
		return m.get(sub).contains(s);
	}

	public boolean matchReplacement(String s, String sub, char[][] mappings) {
		Map<Character, Set<Character>> m = new HashMap<>();
		for (char[] c : mappings) {
			Set<Character> l = m.getOrDefault(c[0], new HashSet<>());
			l.add(c[1]);
			m.put(c[0], l);
		}

		int l = s.length();
		int subL = sub.length();
		for (int ind = 0; ind < l;) {
			if (!isMatch(s.charAt(ind), sub.charAt(0), m)) {
				ind++;
				continue;
			}
			int pos = ind + 1;
			int k = 1;
			while (pos < l && k < subL && isMatch(s.charAt(pos), sub.charAt(k), m)) {
				pos++;
				k++;
			}
			if (k == subL)
				return true;
			ind++;
		}

		return false;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}

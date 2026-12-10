package LeetCode;

import java.util.Stack;

/**
 * url: https://leetcode.com/problems/resulting-string-after-adjacent-removals/description/?envType=daily-question&envId=2026-12-05
 * 
 * You are given a string s consisting of lowercase English letters.

You must repeatedly perform the following operation while the string s has at least two consecutive characters:

Remove the leftmost pair of adjacent characters in the string that are consecutive in the alphabet, in either order (e.g., 'a' and 'b', or 'b' and 'a').
Shift the remaining characters to the left to fill the gap.
Return the resulting string after no more operations can be performed.

Note: Consider the alphabet as circular, thus 'a' and 'z' are consecutive.

 

Example 1:

Input: s = "abc"

Output: "c"

Explanation:

Remove "ab" from the string, leaving "c" as the remaining string.
No further operations are possible. Thus, the resulting string after all possible removals is "c".
Example 2:

Input: s = "adcb"

Output: ""

Explanation:

Remove "dc" from the string, leaving "ab" as the remaining string.
Remove "ab" from the string, leaving "" as the remaining string.
No further operations are possible. Thus, the resulting string after all possible removals is "".
Example 3:

Input: s = "zadb"

Output: "db"

Explanation:

Remove "za" from the string, leaving "db" as the remaining string.
No further operations are possible. Thus, the resulting string after all possible removals is "db".
 

Constraints:

1 <= s.length <= 105
s consists only of lowercase English letters.
 */
public class Resulting_String_After_Adjacent_Removals_3561 {

	public char nextChar(char cur, int direct) {
		int ascii = cur;
		if (direct == 1) {
			if (cur == 'z') {
				return 'a';
			}
			return (char) (ascii + 1);
		}
		if (cur == 'a') {
			return 'z';
		}
		return (char) (ascii - 1);
	}

	public String resultingString(String s) {
		int l = s.length();
		Stack<Character> st = new Stack<>();
		for (int ind = 0; ind < l; ind++) {
			if (!st.isEmpty()) {
				char cur = st.peek();
				char ntC = nextChar(cur, 1);
				char ntC1 = nextChar(cur, -1);
				if (ntC == s.charAt(ind) || ntC1 == s.charAt(ind)) {
					st.pop();
				} else {
					st.push(s.charAt(ind));
				}
				continue;
			}

			st.push(s.charAt(ind));
		}

		StringBuilder sb = new StringBuilder();
		while (!st.isEmpty()) {
			sb.append(st.pop());
		}

		return sb.reverse().toString();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}

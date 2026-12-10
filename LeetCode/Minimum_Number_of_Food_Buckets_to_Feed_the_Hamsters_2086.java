package LeetCode;

/**
 * url: https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/description/?envType=daily-question&envId=2026-12-07
 * 
 * You are given a 0-indexed string hamsters where hamsters[i] is either:

'H' indicating that there is a hamster at index i, or
'.' indicating that index i is empty.
You will add some number of food buckets at the empty indices in order to feed the hamsters. A hamster can be fed if there is at least one food bucket to its left or to its right. More formally, a hamster at index i can be fed if you place a food bucket at index i - 1 and/or at index i + 1.

Return the minimum number of food buckets you should place at empty indices to feed all the hamsters or -1 if it is impossible to feed all of them.

 

Example 1:


Input: hamsters = "H..H"
Output: 2
Explanation: We place two food buckets at indices 1 and 2.
It can be shown that if we place only one food bucket, one of the hamsters will not be fed.
Example 2:


Input: hamsters = ".H.H."
Output: 1
Explanation: We place one food bucket at index 2.
Example 3:


Input: hamsters = ".HHH."
Output: -1
Explanation: If we place a food bucket at every empty index as shown, the hamster at index 2 will not be able to eat.
 

Constraints:

1 <= hamsters.length <= 105
hamsters[i] is either'H' or '.'.
 * 
 */
public class Minimum_Number_of_Food_Buckets_to_Feed_the_Hamsters_2086 {

	public int minimumBuckets(String hamsters) {
		int l = hamsters.length();
		int[] bucket = new int[l];
		for (int ind = 0; ind < l; ind++) {
			if (hamsters.charAt(ind) != 'H') {
				continue;
			}

			boolean canPutLeft = false;
			if (ind > 0 && hamsters.charAt(ind - 1) == '.') {
				canPutLeft = true;
			}
			boolean canPutRight = false;
			if (ind < l - 1 && hamsters.charAt(ind + 1) == '.') {
				canPutRight = true;
			}

			if (canPutLeft && canPutRight) {
				if (bucket[ind - 1] == 0 && bucket[ind + 1] == 0) {
					bucket[ind + 1]++;
				} else if (bucket[ind - 1] > 0) {
					bucket[ind - 1]++;
				} else {
					bucket[ind + 1]++;
				}
			} else if (!canPutLeft && !canPutRight) {
				return -1;
			} else {
				if (canPutLeft) {
					bucket[ind - 1]++;
				} else {
					bucket[ind + 1]++;
				}
			}
		}

		int res = 0;
		for (int ind = 0; ind < l; ind++) {
			res += bucket[ind] > 0 ? 1 : 0;
		}

		return res;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}

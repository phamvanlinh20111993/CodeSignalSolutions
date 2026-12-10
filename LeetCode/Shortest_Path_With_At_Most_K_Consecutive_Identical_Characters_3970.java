package LeetCode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

/**
 * url: https://leetcode.com/problems/shortest-path-with-at-most-k-consecutive-identical-characters/description/?envType=daily-question&envId=2026-10-30
 * 
 * You are given an integer n representing the number of nodes in a directed weighted graph, numbered from 0 to n - 1. This is represented by a 2D integer array edges, where edges[i] = [ui, vi, wi] represents a directed edge from node ui to node vi with weight wi.

You are also given a string labels of length n, where labels[i] is the character assigned to node i, and an integer k.

Return the minimum total edge weight of a path from node 0 to node n - 1 such that the concatenation of the labels of the nodes along the path contains at most k consecutive identical characters. If no valid path exists, return -1.

 

Example 1:

Input: n = 3, edges = [[0,1,1],[1,2,1],[0,2,3]], labels = "aab", k = 1

Output: 3

Explanation:

The optimal valid path from node 0 to node 2 is as follows:

Use edges[2] = [0, 2, 3] to reach node 2 with a weight wi = 3.
The corresponding concatenation of labels is "ab", which satisfies at most k = 1 consecutive identical characters. Thus, the answer is 3.
Example 2:

Input: n = 3, edges = [[0,1,1],[1,2,1],[0,2,3]], labels = "aab", k = 2

Output: 2

Explanation:

The optimal valid path from node 0 to node 2 is as follows:

Use edges[0] = [0, 1, 1] to reach node 1 with weight wi = 1.
Use edges[1] = [1, 2, 1] to reach node 2 with weight wi = 1.
The corresponding concatenation of labels is "aab", which satisfies at most k = 2 consecutive identical characters. Thus, the answer is 2.
Example 3:

Input: n = 3, edges = [[0,1,1],[1,2,1]], labels = "aaa", k = 2

Output: -1

Explanation:

There is no valid path from node 0 to node 2 that satisfies at most k = 2 consecutive identical characters. Thus, the answer is -1.

 

Constraints:

1 <= n == labels.length <= 5 * 104
0 <= edges.length <= 5 * 104
edges[i] == [ui, vi, wi]
0 <= ui, vi <= n - 1
ui != vi
1 <= wi <= 104
labels consists of lowercase English letters
1 <= k <= 50
 * 
 * 
 */
public class Shortest_Path_With_At_Most_K_Consecutive_Identical_Characters_3970 {

	class EW {
		int nodeId;
		int weight;

		public EW(int nodeId, int weight) {
			this.nodeId = nodeId;
			this.weight = weight;
		}

		@Override
		public String toString() {
			return "EW{" + "nodeId=" + nodeId + ", weight=" + weight + '}';
		}
	}

	class HeapNode {
		int nodeId;
		int currentW;
		CountD prevCharC;

		public HeapNode(int nodeId, int currentW, CountD prevCharC) {
			this.nodeId = nodeId;
			this.currentW = currentW;
			this.prevCharC = prevCharC;
		}

		@Override
		public String toString() {
			return "HeapNode{" + "nodeId=" + nodeId + ", prevCharC=" + prevCharC + ", currentW=" + currentW + '}';
		}
	}

	class CountD {
		Character ch;
		int count;

		public CountD(Character ch, int count) {
			this.ch = ch;
			this.count = count;
		}

		@Override
		public String toString() {
			return "CountD{" + "ch=" + ch + ", count=" + count + '}';
		}
	}
	
	// Output Limit Exceeded currently only pass 
	// Wrong Answer 993 / 1001 testcases passed
	
	public int shortestPath(int n, int[][] edges, String labels, int k) {
		List<List<EW>> adjMatrix = new ArrayList<>();
		for (int ind = 0; ind < n; ind++) {
			adjMatrix.add(new ArrayList<>());
		}
		Map<Integer, Integer> minWeight = new HashMap<>();
		for (int[] edge : edges) {
			int key = edge[0] * n + edge[1];
			minWeight.merge(key, edge[2], Math::min);
		}
		for (Map.Entry<Integer, Integer> entry : minWeight.entrySet()) {
			int key = entry.getKey();
			int from = key / n;
			int to = key % n;
			adjMatrix.get(from).add(new EW(to, entry.getValue()));
		}
		PriorityQueue<HeapNode> heap = new PriorityQueue<HeapNode>((a, b) -> Integer.compare(a.currentW, b.currentW));

		System.out.println("adjMatrix " + adjMatrix);
		CountD prevCharC = new CountD(labels.charAt(0), 1);
		heap.add(new HeapNode(0, 0, prevCharC));

		Set<String> isInHeap = new HashSet<>();
		while (!heap.isEmpty()) {
			HeapNode hn = heap.poll();

			System.out.println("hn " + hn);
			if (hn.nodeId == n - 1) {
				return hn.currentW;
			}
			List<EW> listNode = adjMatrix.get(hn.nodeId);

			for (EW ew : listNode) {
				int countD = hn.prevCharC.count + (hn.prevCharC.ch.equals(labels.charAt(ew.nodeId)) ? 1 : 0);
				if (countD > k) {
					isInHeap.add(hn.nodeId + "-" + ew.nodeId);
					continue;
				}

				if (isInHeap.contains(hn.nodeId + "-" + ew.nodeId)) {
					continue;
				}

				CountD newPrevCharC = new CountD(labels.charAt(ew.nodeId), countD);
				HeapNode newHN = new HeapNode(ew.nodeId, hn.currentW + ew.weight, newPrevCharC);
				heap.add(newHN);
			}
		}

		return -1;
	}
	    
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}

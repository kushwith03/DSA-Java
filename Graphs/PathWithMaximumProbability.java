package Graphs;

import java.util.*;

// LeetCode #1514: Path with Maximum Probability (Medium)
public class PathWithMaximumProbability {
    public double maxProbability(int n, int[][] edges, double[] succProb, int start_node, int end_node) {
        List<List<double[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            double p = succProb[i];
            adj.get(u).add(new double[]{v, p});
            adj.get(v).add(new double[]{u, p});
        }
        double[] maxProb = new double[n];
        maxProb[start_node] = 1.0;
        PriorityQueue<double[]> pq = new PriorityQueue<>((a, b) -> Double.compare(b[1], a[1]));
        pq.add(new double[]{start_node, 1.0});
        while (!pq.isEmpty()) {
            double[] curr = pq.poll();
            int u = (int) curr[0];
            double prob = curr[1];
            if (u == end_node) {
                return prob;
            }
            if (prob < maxProb[u]) continue;
            for (double[] neighbor : adj.get(u)) {
                int v = (int) neighbor[0];
                double edgeProb = neighbor[1];
                if (prob * edgeProb > maxProb[v]) {
                    maxProb[v] = prob * edgeProb;
                    pq.add(new double[]{v, maxProb[v]});
                }
            }
        }
        return 0.0;
    }
}

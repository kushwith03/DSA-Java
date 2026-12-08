package Graphs;

import java.util.*;

// LeetCode #1579: Remove Max Number of Edges to Keep Graph Fully Traversable (Hard)
public class RemoveMaxNumberOfEdges {
    public class DSU{
        int[] parent;
        int[] size;
        int components;
        public DSU(int n){
            this.parent=new int[n+1];
            this.size=new int[n+1];
            components=n;
            for(int i=0;i<n+1;i++){
                parent[i]=i;
                size[i]=1;
            }
        }
        public int find(int i){
            if(parent[i]==i){
                return i;
            }
            return parent[i]=find(parent[i]);
        }
        public boolean union(int u,int v){
            int rootU=find(u);
            int rootV=find(v);
            if(rootU==rootV){
                return false;
            }
            if(size[rootU]>size[rootV]){
                parent[rootV]=rootU;
                size[rootU] += size[rootV];
            }else{
                parent[rootU]=rootV;
                size[rootV] += size[rootU];
            }
            components--;
            return true;
        }
    }



    public int maxNumEdgesToRemove(int n, int[][] edges) {
        DSU alice = new DSU(n);
        DSU bob   = new DSU(n);
        int edgesUsed = 0;
          for (int[] edge : edges) {
            if (edge[0] == 3) {
                int u = edge[1];
                int v = edge[2];
                boolean addedAlice = alice.union(u, v);
                boolean addedBob   = bob.union(u, v);
                if (addedAlice || addedBob) {
                    edgesUsed++;
                }
            }
        }
        for (int[] edge : edges) {
            int type = edge[0];
            int u = edge[1];
            int v = edge[2];
            if (type == 1) {
                if (alice.union(u, v)) {
                    edgesUsed++;
                }
            } else if (type == 2) {
                if (bob.union(u, v)) {
                    edgesUsed++;
                }
            }
        }
        if (alice.components == 1 && bob.components == 1) {
            return edges.length - edgesUsed;
        }
        return -1;
    }
}

package Graphs;

import java.util.*;

// LeetCode #684: Redundant Connection (Medium)
public class RedundantConnection {
    public class DSU{
        int[] parent;
        int[] size;
        public DSU(int n,int[][] edges){
            parent = new int[n];
            size = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }
        public int find(int i){
            if(parent[i]==i){
                return i;
            }
            int leader=find(parent[i]);
            parent[i] = leader; 
            return leader;
        }
        public boolean union(int u,int v){
            int rootU=find(u);
            int rootV=find(v);
            if(rootU==rootV){
                return false;
            }else{
                if(size[rootV]>size[rootU]){
                    size[rootV]+=size[rootU];
                    parent[rootU]=rootV;
                }else{
                    size[rootU]+=size[rootV];
                    parent[rootV]=rootU;
                }
            }
            return true;
        }
    }
    public int[] findRedundantConnection(int[][] edges) {
        DSU dsu=new DSU(edges.length+1,edges);
        for(int[] edge : edges){
            if(!dsu.union(edge[0],edge[1])){
                return edge;
            }
        }
        
        return new int[]{-1,-1};
    }
}

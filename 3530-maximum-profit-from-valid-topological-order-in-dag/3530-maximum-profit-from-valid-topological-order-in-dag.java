class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
       
        int need[] = new int[n]; 
        for(int ed[]: edges) {
            need[ed[1]] |= (1 << ed[0]);
        }
        int end = 1 << n; 
        int dp[] = new int[end]; 
        Arrays.fill(dp, -1); 
        dp[0] = 0; 
       
        for(int mask = 0; mask < end; mask++) {
            if(dp[mask] < 0) continue; 
            int pos = Integer.bitCount(mask) + 1; 
            for(int v = 0; v < n; v++) { 
                if(((mask >> v) & 1) > 0) continue; 
                if( (mask & need[v]) != need[v]) continue; 

                int next = mask | (1 << v); 
                dp[next] = Math.max(dp[next], dp[mask] + pos * score[v]); 
            }
        }
        return dp[end-1]; 
    }
}
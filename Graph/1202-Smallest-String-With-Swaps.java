class Solution {
int[] parent;
int[] rank;

public int find(int x) {  
    if (parent[x] != x) {  
        parent[x] = find(parent[x]);  
    }  
    return parent[x];  
}  

public void union(int x, int y) {  
    int px = find(x);  
    int py = find(y);  

    if (px == py) return;  

    if (rank[px] < rank[py]) {  
        parent[px] = py;  
    } else if (rank[px] > rank[py]) {  
        parent[py] = px;  
    } else {  
        parent[py] = px;  
        rank[px]++;  
    }  
}  

public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {  
    int n = s.length();  

    parent = new int[n];  
    rank = new int[n];  

    for (int i = 0; i < n; i++) {  
        parent[i] = i;  
    }  

    for (List<Integer> pair : pairs) {  
        union(pair.get(0), pair.get(1));  
    }  

    Map<Integer, PriorityQueue<Character>> map = new HashMap<>();  

    for (int i = 0; i < n; i++) {  
        int root = find(i);  
        map.putIfAbsent(root, new PriorityQueue<>());  
        map.get(root).offer(s.charAt(i));  
    }  

    StringBuilder result = new StringBuilder();  

    for (int i = 0; i < n; i++) {  
        int root = find(i);  
        result.append(map.get(root).poll());  
    }  

    return result.toString();  
}

}

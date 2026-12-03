class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        // Assign a unique group to every ungrouped item
        for(int i = 0; i < n; i++){
            if(group[i] == -1){
                group[i] = m;
                m++;
            }
        }
        // Create group and item graphs
        List<Integer>[] groupGraph = new ArrayList[m];
        List<Integer>[] itemGraph = new ArrayList[n];
        for(int i = 0; i < m; i++){
            groupGraph[i] = new ArrayList<>();
        }
        for(int i = 0; i < n; i++){
            itemGraph[i] = new ArrayList<>();
        }
        int[] groupIndegree = new int[m];
        int[] itemIndegree = new int[n];
        // Build both graphs
        for(int i = 0; i < n; i++){
            for(int prev : beforeItems.get(i)){
                itemGraph[prev].add(i);
                itemIndegree[i]++;
                if(group[prev] != group[i]){
                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Topological sort of groups
        List<Integer> sortedGroups = topoSort(groupGraph, groupIndegree, m);
        if(sortedGroups.size() != m){
            return new int[0];
        }
        // Topological sort of all items
        List<Integer> sortedItems = topoSort(itemGraph, itemIndegree, n);
        if(sortedItems.size() != n){
            return new int[0];
        }
        // Store sorted items group-wise
        List<Integer>[] itemsByGroup = new ArrayList[m];
        for(int i = 0; i < m; i++){
            itemsByGroup[i] = new ArrayList<>();
        }
        for(int item : sortedItems){
            itemsByGroup[group[item]].add(item);
        }
        // Build final answer according to group order
        int[] ans = new int[n];
        int index = 0;

        for(int g : sortedGroups){
            for(int item : itemsByGroup[g]){
                ans[index++] = item;
            }
        }
        return ans;
    }

    // Kahn's Algorithm
    private List<Integer> topoSort(List<Integer>[] graph, int[] indegree, int size){

        Queue<Integer> queue = new LinkedList<>();

        for(int i = 0; i < size; i++){
            if(indegree[i] == 0){
                queue.offer(i);
            }
        }

        List<Integer> result = new ArrayList<>();

        while(!queue.isEmpty()){

            int node = queue.poll();
            result.add(node);

            for(int next : graph[node]){
                indegree[next]--;
                if(indegree[next] == 0){
                    queue.offer(next);
                }
            }
        }
        return result;
    }
}
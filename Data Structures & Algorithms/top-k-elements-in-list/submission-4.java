class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        if(nums == null || nums.length == 0)
            return new int[]{};
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            if(!map.containsKey(nums[i]))
            {
                map.put(nums[i], 1);
            }else
            {
                int num = map.get(nums[i]);
                map.put(nums[i], num+1);
            }
        }
        System.out.println(map);
        //iterate through hashmap and keep pushing and popping the elements in priority queue maintaining the size k.
        PriorityQueue<Integer> heap = new PriorityQueue<Integer>((a,b) -> map.get(a) - map.get(b));
        for(Map.Entry<Integer, Integer> entry : map.entrySet())
        {
            int key = entry.getKey();
            int val = entry.getValue();
            if(heap.size() < k)
            {
                heap.offer(key);
            }else
            {

                if(map.get(key) > map.get(heap.peek()))
                {
                    heap.poll();
                    heap.offer(key);
                } 
            }
        }
        int[] result = new int[k];int i=0;
        while(!heap.isEmpty())
            result[i++] = heap.poll();
        return result;
    }
}

class Solution {
    public String frequencySort(String s) {
        if(s == null || s.length() == 0)
            return s;
        List<List<Character>> buckets = new ArrayList<>();
        HashMap<Character, Integer> map = new HashMap<>();
        //form the frequency map
        for(int i=0;i<s.length();i++)
        {
            Character ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch,0)+1);
        }
        //System.out.println(map);
        //initialize the buckets
        for (int i = 0; i <= s.length(); i++) {
            buckets.add(new ArrayList<>());
        }
        //iterate over the map and fill the buckets
        for(Map.Entry<Character, Integer> entry : map.entrySet())
        {
            char key = entry.getKey();
            int val = entry.getValue();
            buckets.get(val).add(key);
        }
        //int index = 0;
        StringBuilder str = new StringBuilder();
        for (int i=buckets.size()-1;i>0;i--)
        {
            List<Character> bucket = buckets.get(i);
            if(bucket != null) 
            {
                for (Character ch : bucket) {
                    int index = i;
                    while(index != 0)
                    {
                        str.append(ch);
                        index--;
                    }
                }
            } 
        }
        return str.toString();
    }
}
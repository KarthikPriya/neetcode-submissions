class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s == null || s.length() == 0)
            return 0;
        HashSet<Character> set = new HashSet<>();
        int left = 0, right = 0;
        int maxLength = Integer.MIN_VALUE;
        while(left < s.length() && right < s.length())
        {
            if(!set.contains(s.charAt(right)))
            {   
                maxLength = Math.max(maxLength, right-left+1);
                set.add(s.charAt(right));
                right++;
            }else
            {
                set.remove(s.charAt(left));
                left++;
            }  
            
        }
        return maxLength;
    }
}

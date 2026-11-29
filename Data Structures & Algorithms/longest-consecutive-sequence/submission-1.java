class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums == null || nums.length == 0)
            return 0;
        HashSet<Integer> set = new HashSet<>();
        //add all elements into the set
        for(int i:nums)
            set.add(i);
        int maxLength = 0;
        //iterate each element and have a loop to check if the consecutive numbers are present
        for(int i=0;i<nums.length;i++)
        {
            int length = 1;
            int number = nums[i];
            if(set.contains(number-1))
                continue;
            while(set.contains(++number))
            {
                length++; 
            }
            maxLength = Math.max(length, maxLength);
        }
        return maxLength;
    }
}

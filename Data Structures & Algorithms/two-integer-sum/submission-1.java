class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> map = new HashMap<>(); //key = elem   val = pos

        for(int i=0;i<nums.length;i++){
            int curr = nums[i];
            int expected = target - curr;

            if(map.containsKey(expected)) {
                return new int[]{map.get(expected),i};
            } else{
                map.put(curr,i);
            }
        }

        return new int[]{-1,-1};
    }
}

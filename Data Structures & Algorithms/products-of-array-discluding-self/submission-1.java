class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] prefix = computePrefix(nums);
        int[] suffix = computeSuffix(nums);
        int[] res = new int[nums.length];

        //System.out.println("prefix :: "+Arrays.toString(prefix));
        //System.out.println("suffix :: "+Arrays.toString(suffix));

        for(int i=0;i<nums.length;i++){
            int previousNumsProduct = 1;
            int nextNumsProduct = 1;
            if(i != 0){
                previousNumsProduct = prefix[i-1];
            }
            if(i != nums.length-1){
                nextNumsProduct = suffix[i+1];
            }

            res[i] = previousNumsProduct * nextNumsProduct;
        }

        return res;
    }

    private int[] computePrefix(int[] nums){
        int[] prod = new int[nums.length];

        for(int i = 0;i<nums.length;i++){
            if(i == 0){
                prod[i] = 1 * nums[i];
            } else{
                prod[i] = prod[i-1] * nums[i];
            }  
        }
        return prod;
    }

    private int[] computeSuffix(int[] nums){
        int[] prod = new int[nums.length];

        for(int i=nums.length-1; i>=0 ;i--){
            if(i == nums.length - 1){
                prod[i] = 1 * nums[i];
            }
            else{
                prod[i] = prod[i+1] * nums[i];
            }
        }
        return prod;
    }

    /*

example 1
arr      = 1,2,4,6

prefix[] = 1,2,8,48
suffix[] = 48,48,24,6

formula  lefSideProduct = if i != 0 prefix[i-1]  else   lefSideProduct = 1
         righSideProduct = if i != lastindex  suffix[i+1]  else righSideProduct = 1

i = 0 | val = 1 | leftsideProduct = 1                | rightSideProduct = suffix[]
i = 1 | val = 2 | leftsideProduct = prefix[i-1] = 1  | rightSideProduct = prefix[(len - 1) - i] = 

example 2

arr    = -1,0,1,2,3
prefix = -1,0,0,0,0
suffix = 3,6,6,0,-1


    */
}  

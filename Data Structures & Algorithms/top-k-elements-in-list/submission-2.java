class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        //step 1 -> count the occurance of each elem in nums
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            Integer key = nums[i];
            Integer val = map.getOrDefault(nums[i],0)+1;
            map.put(key,val);
        }


        //Step 2 -> store this detail in List<Integer[]> //arr[0] = frequency of num   arr[1] = num
        List<Integer[]> list = new ArrayList<>();
        for(Map.Entry<Integer,Integer> entry : map.entrySet()){
            list.add(new Integer[]{entry.getValue(),entry.getKey()});
        }


        //step 3 -> sort it by frequence of num
        list.sort((a,b) -> b[0] - a[0]);


        //step 4 -> loop from backwards till k count and keep adding in res
        int c = 0;
        int[] res = new int[k];
        for(Integer[] elem : list){
            res[c] = elem[1];
            c++;

            if(c == k){
                break;
            }
        }

        return res;
    }

    /*

1,2,2,3,3,3,4,5,7,5   k = 3

res = 3,2,5

1 = 1
2 = 2
3 = 3
4 = 1
5 = 2
7 = 1

1 -> 1
2 -> 2,5
3 -> 3
4 -> 4
5 -> null

a number can occur maximum for nums.length number of times
so we can start from nums.lengh

lets say len = 6

map.get(3)

1,2,3

 n / c
 1 = 1
 2 = 2
 3 = 3

 input 1,2

 1 = 1
 2 = 1

    */
}

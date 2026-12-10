class Solution {
    public int removeDuplicates(int[] nums) {

        // 1st approach:

        // HashMap<Integer,Integer> map = new HashMap<>();

        // if(nums.length<=2){
        //     return nums.length;
        // }

        // int j =0;

        // for(int i=0;i<nums.length;i++){
        //     map.put(nums[i],map.getOrDefault(nums[i],0)+1);

        //     if(map.get(nums[i])<=2){
        //         nums[j]=nums[i];
        //         j++;
        //     }
        // }

        // return j;


        // 2nd and better approach, it is to be used:

        int n = nums.length;

        if(n<=2){
            return n;
        }

        int j =2;

        for(int i=2;i<n;i++){
            if(nums[i]!=nums[j-2]){
                nums[j] = nums[i];
                j++;
            }
        }

        return j;


    }
}
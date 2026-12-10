class Solution {
    public int removeDuplicates(int[] nums) {

        HashMap<Integer,Integer> map = new HashMap<>();

        if(nums.length<=2){
            return nums.length;
        }

        int j =0;

        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);

            if(map.get(nums[i])<=2){
                nums[j]=nums[i];
                j++;
            }
        }

        return j;
        
    }
}
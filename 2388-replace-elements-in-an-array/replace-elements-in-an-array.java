class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n= nums.length;
        HashMap<Integer, Integer> hm= new HashMap<>();
        for(int i=0; i<n; i++){
            hm.put(nums[i], i);
        }
        for(int[]i: operations){
            int idx= hm.get(i[0]);
            nums[idx]= i[1];
            hm.remove(i[0]);
            hm.put(i[1], idx);
        }
        return nums;
    }
}
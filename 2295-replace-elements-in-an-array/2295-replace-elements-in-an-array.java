class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,List<Integer>> hm=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            hm.computeIfAbsent(nums[i],k-> new ArrayList<>()).add(i);
        }
        for(int[] op : operations){
            hm.put(op[1],hm.remove(op[0]));
        }
        int[] ans=new int[nums.length];
        for(int key:hm.keySet()){
            List<Integer> li= hm.get(key);
            for(int i:li) ans[i]=key;
        }


        return ans;
    }
}
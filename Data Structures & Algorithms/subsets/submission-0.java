class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> list=new ArrayList<>();
        List<List<Integer>> ans=new ArrayList<>();

        solve(0,nums,list,ans);
        return ans;
    }
    void solve(int ind,int[] nums,List<Integer> list,List<List<Integer>> ans){
        if(ind==nums.length){
            ans.add(new ArrayList<>(list));
            return;
        }
        list.add(nums[ind]);
        solve(ind+1,nums,list,ans);
        list.remove(list.size()-1);
        solve(ind+1,nums,list,ans);
    }
}

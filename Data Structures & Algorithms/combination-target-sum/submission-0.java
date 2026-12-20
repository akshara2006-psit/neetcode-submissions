class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res=new ArrayList<>();
        int n=nums.length;
        solve(0,nums,n,target,res,new ArrayList<>());
        return res;
    }
    void solve(int ind,int[] nums,int n,int target,List<List<Integer>> res,List<Integer> list){
        if(ind==n){
            if(target==0){
                res.add(new ArrayList<>(list));
            }
            return;
        }
        if(nums[ind]<=target){
            list.add(nums[ind]);
            solve(ind,nums,n,target-nums[ind],res,list);
            list.remove(list.size()-1);

        }
        solve(ind+1,nums,n,target,res,list);
    }
}

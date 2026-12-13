class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        bt(nums, list, 0, ans);
        return ans;
        
    }

    public void bt(int[] arr, List<Integer> list, int idx, List<List<Integer>> ans){
        if(idx == arr.length){
            ans.add(new ArrayList<>(list));
            return;
        }

        list.add(arr[idx]);
        bt(arr, list, idx+1, ans);
        list.remove(list.size()-1);
        bt(arr, list, idx+1, ans);
    }
}
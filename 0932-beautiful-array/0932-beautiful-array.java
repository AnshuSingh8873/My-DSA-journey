class Solution {
    public int[] beautifulArray(int n) {
        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(1);
        while(ans.size() < n){
            ArrayList<Integer> temp = new ArrayList<>();
            for(int e : ans){
                if(2*e <= n) temp.add(2*e);
            }
            for(int e : ans){
                if(2*e-1 <= n) temp.add(2*e-1);
        }
        ans = temp;
    }
    int[] result = new int[n];
    for(int i =0;i<n;i++){
        result[i] = ans.get(i);
    }
    return result;
    }
}
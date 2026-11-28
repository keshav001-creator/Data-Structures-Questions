class Solution {
    public List<Integer> getRow(int rowIndex) {

        List<List<Integer>> ans =new ArrayList<>();
        ArrayList<Integer> res = new ArrayList<>();
        
         for(int i=0; i<=rowIndex; i++){
            ans.add(new ArrayList<Integer>());
            for(int j=0; j<=i; j++){
                if(i==j || j==0) ans.get(i).add(1);
                else{
                    int val=ans.get(i-1).get(j)+ans.get(i-1).get(j-1);
                    ans.get(i).add(val);
                }
            }
         }
         return ans.get(rowIndex);
    

    }
}
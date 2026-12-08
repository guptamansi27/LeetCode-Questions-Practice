class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> l=new ArrayList<>();
        l.add(1);
        for(int i=0;i<numRows;i++){
            list.add(l);
            List<Integer> next=new ArrayList<>();
            next.add(1);
            for(int j=0;j<l.size()-1;j++){
                next.add(l.get(j)+l.get(j+1));
            }
            next.add(1);
            l=next;
        }
        return list;
    }
}
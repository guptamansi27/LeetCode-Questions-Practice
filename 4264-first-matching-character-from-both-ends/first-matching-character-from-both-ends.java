class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
        boolean isTrue=false;
        int idx=0;

        for(int i=0;i<n;i++){
            if(s.charAt(i)==s.charAt(n-i-1)){
                    isTrue=true;
                    idx=Math.min(i,n-i-1);
            }
        }
        return (isTrue==false)?-1:idx;
    }
}
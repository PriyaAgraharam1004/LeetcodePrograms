class Solution {
    public boolean checkString(String s) {
        int n=0;
        int x=s.length();
        for(int i=0;i<x-1;i++){
            if(s.charAt(i)=='b'){
                n=1;
            }
            if(n==1 && s.charAt(i+1)=='a'){
                return false;
            }
        }
        return true;
        
    }
}
class Solution {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        int[] a=new int[arr1.length];
        for(int i=0;i<arr1.length;i++){
            int min=Integer.MAX_VALUE;
            for(int j=0;j<arr2.length;j++){
                min=Math.min(min,Math.abs(arr1[i]-arr2[j]));
            }
            a[i]=min;
        }
        int cnt=0;
        for(int i=0;i<arr1.length;i++){
            if(a[i]>d){
                cnt++;
            }
        }
        return cnt;
    }
}
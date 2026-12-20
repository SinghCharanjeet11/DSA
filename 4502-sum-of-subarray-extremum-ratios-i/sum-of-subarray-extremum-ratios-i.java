class Solution {
    public double extremumRatioSum(int[] a) {
        double s = 0;
        for(int i=0;i<a.length;i++){
            int mx=a[i],mn=a[i];
            for(int j=i;j<a.length;j++){
                mx=Math.max(mx,a[j]);
                mn=Math.min(mn,a[j]);
                s+=(double)mx/mn;
            }
        }
        return s;
    }
}
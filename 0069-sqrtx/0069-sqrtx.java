class Solution {
    public int mySqrt(int x) {
        int m=x/2 +1;
        for(int i=0;i<=m;i++){
            if((long)i*i==x){
                return i;
            }
            else if((long)i*i>x)
            {
                return i-1;
            }
        }
    return 1;
    }
}
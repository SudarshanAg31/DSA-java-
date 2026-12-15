class Solution {
    public int fun(int n,int x){
        while(n%x==0){
            n/=x;
        }
        return n;
    }
    public boolean isUgly(int n) {
        if(n<=0)return false;
        n=fun(n,2);
        n=fun(n,3);
        n=fun(n,5);
        if(n==1)return true;
        return false;
    }
}
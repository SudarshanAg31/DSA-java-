class Solution {
    public boolean checkPerfectNumber(int num) {
        int sum=0;
        if(num==1)return false;
        for(int i=2;i*i<=num;i++){
            if(num%i==0){
                sum+=i;
                if(i!=num/i){
                    sum+=num/i;
                }
            }
        }
        if(sum+1==num)return true;
        return false;
    }
}
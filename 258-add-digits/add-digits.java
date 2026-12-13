class Solution {
    public int addDigits(int num) {
        while(num>=10){
            int digit=num;
            int sum=0;
            while(digit!=0){
                int x=digit%10;
                sum+=x;
                digit/=10;
            }
            num=sum;
        }
        return num;
    }
}
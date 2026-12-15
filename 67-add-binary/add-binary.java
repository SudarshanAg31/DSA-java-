class Solution {
    public String addBinary(String a, String b) {
        int x=a.length()-1;
        int y=b.length()-1;
        int carry=0;
        int num1=0;
        int num2=0;
        StringBuilder ans=new StringBuilder(); 
        while(x>=0&&y>=0){
            num1=a.charAt(x)-'0'; 
            num2=b.charAt(y)-'0';
            int num=num1+num2+carry;
            if(num>=2){
                carry=1;
                num-=2;
            }
            else{
                carry=0;
            }
            ans.append(num);
            x--;
            y--;
        }
        while(x>=0){
            num1=a.charAt(x)-'0';
            int num=carry+num1;
            if(num>=2){
                carry=1;
                num-=2;
            }
            else{
                carry=0;
            }
            ans.append(num);
            x--;
        }
        while(y>=0){
            num1=b.charAt(y)-'0';
            int num=carry+num1;
            if(num>=2){
                carry=1;
                num-=2;
            }
            else{
                carry=0;
            }
            ans.append(num);
            y--;
        }
        if(carry==1)ans.append(carry);
        return ans.reverse().toString();
    }
}
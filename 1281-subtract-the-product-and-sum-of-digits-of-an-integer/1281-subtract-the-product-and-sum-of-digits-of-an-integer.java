class Solution {
    public int subtractProductAndSum(int n) {
        int sum=0;
        int product=1;
        int num=n;
        while(num>0){
            int a=num%10;
            sum+=a;
            product*=a;
            num=num/10;
        }
        return product-sum;
    }
}
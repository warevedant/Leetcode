class Solution {
    public void reverseString(char[] s) {
        int n=s.length;
        int j=0;
        int i=n-1;
        while(j<=i){
            char temp=s[i];
            s[i]=s[j];
            s[j]=temp;
            i--;
            j++;
        }
    }
}
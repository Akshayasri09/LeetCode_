class Solution {
    public String replaceDigits(String s) {
        char[] str=s.toCharArray();
        for(int i=1;i<s.length();i+=2){
            int n=s.charAt(i)-'0';
            str[i]=(char)(str[i-1]+n);
        }
        return new String(str);
    }
}
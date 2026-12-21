class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        int count=0;
        for(String s:words){
            boolean is=true;
            for(char c:s.toCharArray()){
                if(allowed.indexOf(c)==-1){
                    is=false;
                    break;
                }
            }
            if(is){
                    count++;
                }
        }
        return count;
    }
}
class Solution {
    public String longestCommonPrefix(String[] strs) {
        String preFix = strs[0];
        for(String str : strs){
            while(!str.startsWith(preFix)){
                preFix = preFix.substring(0,(preFix.length()-1));
                if(preFix.isEmpty()){
                    return "";
                }
            }
        }
        return preFix;
    }
}
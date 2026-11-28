class Solution {
    public String longestCommonPrefix(String[] strs) {
        String first = strs[0];
        
        for( int j=0;j<first.length();j++){
          for(String s: strs){
            if(j==s.length() || first.charAt(j)!= s.charAt(j)){
           
                return s.substring(0,j);
            }
         }
        }

         return strs[0];
    }
}
class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length()!= t.length()){
            return false;
        }
    char [] array1 = t.toCharArray();
    char [] array2 = s.toCharArray();
    Arrays.sort(array1);
    Arrays.sort(array2);
    String t1= new String(array1);
    String s1= new String(array2);
    for(int i=0;i<t1.length();i++){
        if(s1.charAt(i)!=t1.charAt(i)){
            return false;
        }
    }
    return true;
    }
}

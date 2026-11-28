class Solution {
    public boolean isAnagram(String s, String t) {
      int n= s.length();
      int m= t.length();
      if(n!=m){
        return false;
      }
      char [] Array1 = s.toCharArray();
      char [] Array2 = t.toCharArray();
      Arrays.sort(Array1);
      Arrays.sort(Array2);

      return Arrays.equals(Array1,Array2);
    }
}

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map <String,List<String>> mp= new HashMap<>();
        for(String s: strs){
            char [] array = s.toCharArray();
            Arrays.sort(array);
            String sortedString = new String(array);
            mp.putIfAbsent(sortedString,new ArrayList<>());
            mp.get(sortedString).add(s);
        }
        return new ArrayList<>(mp.values());
    }
}

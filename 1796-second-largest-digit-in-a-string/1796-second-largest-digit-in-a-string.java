class Solution {
    public int secondHighest(String s) {
        Set<Integer> set = new HashSet<>();
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                set.add(s.charAt(i) - '0');
            }
        }
        Integer[] array = set.toArray(new Integer[0]);
        Arrays.sort(array);
        if(array.length<2){
            return -1;
        }
        return array[array.length-2];
    }
}
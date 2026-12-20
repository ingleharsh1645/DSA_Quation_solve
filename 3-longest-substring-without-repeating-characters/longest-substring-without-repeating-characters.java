class Solution {
    public int lengthOfLongestSubstring(String s) {
    // Create the HashMap data structure :
    int l = 0;
    int longest_length = 0;

    Map<Character,Integer> largest = new HashMap<>();
    for(int r=0;r<s.length();r++){
        char ch = s.charAt(r);
        if(largest.containsKey(ch) && largest.get(ch)>=l){
            l=largest.get(ch)+1;

        }
        largest.put(ch,r);
         longest_length=Math.max(longest_length,r-l+1);

    }
        return longest_length;
        
    }
}
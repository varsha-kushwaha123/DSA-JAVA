class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        
        HashMap<Character,Integer>map=new HashMap<>();
        for(int i=0;i<word.length();i++){
            map.put(word.charAt(i),map.getOrDefault(word.charAt(i),0)+1);
        }
        int score=0;
        for(int i=0;i<chars.length();i++){
            if(map.containsKey(chars.charAt(i))){
                if(limits[i]<=map.get(chars.charAt(i))){
                    score+=limits[i];
                }
                else{
                    score+=map.get(chars.charAt(i));

                }
            }


        }
        return score;

    }
}
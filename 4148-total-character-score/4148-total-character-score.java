class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        int points = 0;
        for (int i = 0; i < chars.length(); i++) {
            char ch = chars.charAt(i);
            if (map.containsKey(ch)) {
                int freq = map.get(ch);
                points += Math.min(freq, limits[i]);
            }
        }
        return points;
    }
}
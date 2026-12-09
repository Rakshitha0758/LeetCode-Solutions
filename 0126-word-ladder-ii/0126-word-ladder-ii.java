
class Solution {
    List<List<String>> ans = new ArrayList<>();
    List<String> path = new ArrayList<>();
    HashMap<String, List<String>> parent = new HashMap<>();
    HashMap<String, Integer> distance = new HashMap<>();
    String beginWord;

    public void dfs(String word) {
        path.add(word);
        if (word.equals(beginWord)) {
            List<String> temp = new ArrayList<>(path);
            Collections.reverse(temp);
            ans.add(temp);
            path.remove(path.size() - 1);
            return;
        }
        for (String p : parent.get(word)) {
            dfs(p);
        }
        path.remove(path.size() - 1);
    }

    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        this.beginWord = beginWord;
        HashSet<String> set = new HashSet<>(wordList);
        Queue<String> q = new LinkedList<>();
        q.add(beginWord);
        distance.put(beginWord, 0);
        int wordLength = beginWord.length();
        boolean found = false;
        while (!q.isEmpty() && !found) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                String word = q.poll();
                int steps = distance.get(word);
                char[] chars = word.toCharArray();
                for (int j = 0; j < wordLength; j++) {
                    char original = chars[j];
                    for (char ch = 'a'; ch <= 'z'; ch++) {
                        if (ch == original)
                            continue;
                        chars[j] = ch;
                        String newWord = new String(chars);
                        // BFS conditions will go here
                        if (set.contains(newWord)) {
                            if (!distance.containsKey(newWord)) {
                                distance.put(newWord, steps + 1);
                                q.add(newWord);
                                parent.put(newWord, new ArrayList<>());
                                parent.get(newWord).add(word);
                            } else if (distance.get(newWord) == steps + 1) {
                                parent.get(newWord).add(word);
                            }
                            if (newWord.equals(endWord)) {
                                found = true;
                            }
                        }
                    }

                    chars[j] = original;
                }
            }
        }
        if (!distance.containsKey(endWord)) {
            return ans;
        } else {
            dfs(endWord);
        }
        return ans;
    }
}

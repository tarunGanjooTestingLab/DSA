import java.util.*;

public class GroupAnagrams {

    // Time Complexity: O(N . K) - Most optimal for this problem.
    // Space Complexity: O(N . K) - For HashMap and for ArrayList inside it.

    private static String generateKey(String str){
        char[] count = new char[26];

        for(char ch : str.toCharArray()){
            count[ch-'a']++;
        }

        return new String(count);
    }

    public static List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> anagrams = new HashMap<>();

        for(String str: strs){

            String key = generateKey(str);

            anagrams.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }

        return new ArrayList<>(anagrams.values());
    }

    public static void main(String[] args){

        String[] strs = {"eat","tea","tan","ate","nat","bat"};
        List<List<String>> anagrams = groupAnagrams(strs);

        for(List<String> anagram: anagrams){
            System.out.println(anagram);
        }
    }
}

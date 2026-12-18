package study;

import java.util.HashMap;

public class Anagram {
    public static void main(String args[]) {
      String result1 = isAnagram("sap", "pas") ? "Pass": "Fail"; //pass
      System.out.println(result1);

      String result2 = isAnagram("anagram", "nagaram") ? "Pass": "Fail"; //pass
      System.out.println(result2);

      String result3 = isAnagram("car", "rat") ? "Pass" : "Fail"; //fail
      System.out.println(result3);

      String result4 = isAnagram("", "") ? "Pass" : "Fail"; //fail
      System.out.println(result4);
      
      String result5 = isAnagram("", "house") ? "Pass": "Fail"; //fail
      System.out.println(result5);
      
      String result6 = isAnagram("house", "") ? "Pass": "Fail"; //fail
      System.out.println(result6);
  }

    public static boolean isAnagram(String word1, String word2){
        //key = letter
        //value = frequency
        HashMap<Character, Integer> hm1 = new HashMap<>();
        HashMap<Character, Integer> hm2 = new HashMap<>();
        Character currentChar;

        int tam1 = word1.length(), tam2 = word2.length();

        if(tam1 == tam2 && tam1 > 1){
            for(int i = 0; i<tam1; i++){
                currentChar = word1.charAt(i);
                hm1.put(currentChar, hm1.getOrDefault(currentChar, 0) + 1);
            }

            for(int i = 0; i<tam1; i++){
                currentChar = word2.charAt(i);
                hm2.put(currentChar, hm2.getOrDefault(currentChar, 0) + 1);
            }

            return hm1.equals(hm2);
        } else{
            return false;
        }

    }
}

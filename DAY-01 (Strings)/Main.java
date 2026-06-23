//Number of Questions = 3
import java.util.*;
public class Main{
    public static void main(String[] args){
        // String is a CLASS not DATA TYPE.
        // String s = new String("abc");
        // System.out.println(s);
        // String a = "abc";
        // System.out.println(a);
        // Scanner sc = new Scanner(System.in);
        // String b = sc.next();//Only till a space
        // System.out.println(b);
        // String c = sc.nextLine();
        // System.out.println(c);

        //Is String mutable or not?
        // String s1 = "abc";
        // String s2 = "xyz";
        // s1.concat(s2);//OUTPUT=abc
        // System.out.println(s1);
        // s1 = s1.concat(s2);//Now, OUTPUT = abcxyz
        // System.out.println(s1);
        //String is immutable.

        //STRINGBUFFER
        // StringBuffer s1 = new StringBuffer("abc");
        // StringBuffer s2 = new StringBuffer("xyz");
        // s1.append(s2);
        // System.out.println(s1);

        //STRINGBUILDER
        // StringBuilder s1 = new StringBuilder("abc");
        // StringBuilder s2 = new StringBuilder("xyz");
        // s1.append(s2);
        // System.out.println(s1);
        // Scanner sc = new Scanner(System.in);
        // String s = sc.nextLine();
        // boolean answer = isPalindrome(s);
        // System.out.println(answer);
        String s = "Student";
        System.out.print(s.substring(1,4));

    }
    //PROBLEM-125(Valid Palindrome) Mam's:
    public static boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;
        s = s.toLowerCase();
        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) left++;
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) right--;
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    //PROBLEM-242(Valid Anagram(word with the same letters))
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        s = s.toLowerCase();
        t = t.toLowerCase();
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++; //a = 97,b = 98
            count[t.charAt(i) - 'a']--;
        }

        for (int c : count) {
            if (c != 0) return false;
        }

        return true;
    }
    //PROBLEM-3 (Longest Substring Without Repeating Characters)
    public int lengthOfLongestSubstring(String s) {

        int left = 0;
        int maxLength = 0;

        HashSet<Character> set = new HashSet<>();

        for (int right = 0; right < s.length(); right++) {

            // If duplicate found, move left forward
            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }

            // Add current character
            set.add(s.charAt(right));

            // Update max length
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }

}
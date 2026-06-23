import java.util.*;
//Backtracking uses Recursion

public class Main {

    //PROBLEM-17(Letter combinations of a phone number)
    //Time Complexity: Worst Case = O(4^n)
    static String[] map = { "","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
    public static List<String> letterCombinations(String digits){
        List<String> result = new ArrayList<>();
        if(digits == null || digits.length() == 0){
            return result;
        }
        backtrack(digits,0,"",result);
        return result;
    }
    public static void backtrack(String digits, int index, String current, List<String> result){
        if(index == digits.length()){
            result.add(current);
            return;
        }
        String letters = map[digits.charAt(index)-'0'];//We have to do -'0' because it ll convert the string into integer inside[]
        for(char c : letters.toCharArray()){
            backtrack(digits,index+1,current+c,result);
        }
    }
    //PROBLEM-22 (Generate Parantheses)
    public static List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        backtrack(result, "", 0, 0, n);
        return result;
    }

    public static void backtrack(List<String> result, String current, int open, int close, int n) {
        
        // Base case
        if (current.length() == 2 * n) {
            result.add(current);
            return;
        }

        // Add '('
        if (open < n) {
            backtrack(result, current + "(", open + 1, close, n);
        }

        // Add ')'
        if (close < open) {
            backtrack(result, current + ")", open, close + 1, n);
        }
    }

    //PROBLEM-39 (Combination Sum)
    //PROBLEM-40
    //PROBLEM-46


    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        String n = sc.nextLine();
        System.out.println(letterCombinations(n));
    }
    
}

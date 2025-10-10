public class Main {
    public static boolean isAlphabeticPalindrome(String code){
        StringBuilder letters = new StringBuilder();

        for (int i = 0; i < code.length(); i++) {
            char ch = code.charAt(i);
            if (Character.isLetter(ch)) {
                letters.append(Character.toLowerCase(ch));
            }
        }
        int left = 0;
        int right = letters.length() - 1;

        while (left < right) {
            if (letters.charAt(left) != letters.charAt(right)) {
                return false; 
            }
            left++;
            right--;
        }
        return true; 
    }

    public static void main(String[] args) {
        System.out.println(isAlphabeticPalindrome("A1b2B!a")); 
        System.out.println(isAlphabeticPalindrome("Ab@C"));    
        System.out.println(isAlphabeticPalindrome(""));    
    }
}

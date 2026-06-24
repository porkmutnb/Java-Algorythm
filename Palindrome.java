class Palindrome {

    public static void main(String[] args) {
        String str = "racecar";
        System.out.println("Is " + str + " a palindrome? " + isPalindrome(str) + " using simple loop");
        System.out.println("Is " + str + " a palindrome? " + isPalindromeTwoPointer(str) + " using two-pointer technique");
        System.out.println("Is " + str + " a palindrome? " + isPalindromeRecursive(str) + " using recursion");
        System.out.println("Is " + str + " a palindrome? " + isPalindromeReverse(str) + " using string reversal");
    }

    public static boolean isPalindrome(String str) {
        str = str.toLowerCase();
        for (int i = 0, j = str.length() - 1; i < j; i++, j--) {
            if (str.charAt(i) != str.charAt(j)) {
                return false;
            }
        }
        return true;
    }

    public static boolean isPalindromeTwoPointer(String str) {
        str = str.toLowerCase();
        int left = 0;
        int right = str.length() - 1;
        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static boolean isPalindromeRecursive(String str) {
        str = str.toLowerCase();
        if (str.length() <= 1) {
            return true;
        }
        if (str.charAt(0) != str.charAt(str.length() - 1)) {
            return false;
        }
        return isPalindromeRecursive(str.substring(1, str.length() - 1));
    }

    public static boolean isPalindromeReverse(String str) {
        str = str.toLowerCase();
        String reversedStr = new StringBuilder(str).reverse().toString();
        return str.equals(reversedStr);
    }

}
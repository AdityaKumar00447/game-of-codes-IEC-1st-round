public class QuestionD {
    public static boolean checkPelindrome(String str){
        int st = 0, end = str.length()-1;
        while (st <= end) {
            if(str.charAt(st) != str.charAt(end)){
                return false;
            }
            st++;
            end--;
        }
        return true;
    }
    public static void main(String[] args) {
        String str1 = "madam";
        String str2 = "hello";
        String result1 = checkPelindrome(str1)?"Palindrome":"Not Palindrome";
        String result2 = checkPelindrome(str2)?"Palindrome":"Not Palindrome";
        System.out.println(result1);
        System.out.println(result2);

    }
}

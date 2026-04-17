package Day4.Session1;

public class ReverseString 
{
    public static void main(String[] args) 
    {
        String str = "Hello World";
        String reversedStr = reverseString(str);
        System.out.println("Original String: " + str);
        System.out.println("Reversed String: " + reversedStr);
    }

    public static String reverseString(String str) 
    {
        int n= str.length();
        int avg= n/2;
        String reversedStr = "";
        for(int i=avg; i>=0; i--)
        {
            reversedStr += str.charAt(i);
        }
        for(int i=n-1; i>avg; i--)
        {
            reversedStr += str.charAt(i);
        }
        return reversedStr;
    }
}

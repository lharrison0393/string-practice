// 1. Declare and initialize
// 2. Total the numbers in an array
// 3. Count the number of elements of the array meeting a certain condition
// 4. Search an array/string for a given element
// 5. Find the min/max of an array/string

public class ChapterTenPractice
{
   public static void main(String[] args)
   {
      System.out.println(countThe("thewhateverthe"));
   }
   
   
   // Practice problem 6
   // Problem Type 1, but for String those have more in common with Problem Type 2
   public static String threeChars(String str)
   {
      String uuuhhh = "";
      for(int i = 0; i < str.length(); i++)
      {
         uuuhhh = uuuhhh + str.charAt(i) + str.charAt(i) + str.charAt(i);
      }
      return uuuhhh;
   }
   
   // Practice problem 7
   public static int countThe(String str)
   {
      int count = 0;
      for(int i = 0; i < str.length() - 2; i++)
      {
         if(str.substring(i, i + 3).equals("the"))
         {
            count = count + 1;
         }
      }
      return count;
   }
   
   
   
}
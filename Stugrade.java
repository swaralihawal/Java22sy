class Stugrade
{
   public static void main(String[] args) 
   {
      int sub1 = 80;
      int sub2 = 95;
      int sub3 = 85;
      int sub4 = 85;
      
      int total = sub1 + sub2 + sub3 + sub4;
      double average = total / 4.0;
      double percentage = (total / 400.0) * 100;
      
      System.out.println("Total = " + total);
      System.out.println("Average = " + average);
      System.out.println("Percentage = " + percentage +"%");
      
      if (percentage <= 90)
      {
        System.out.println("Grade A");
      }
      else if (percentage <= 70) 
      {
        System.out.println("Grade B");
      }
      else if (percentage <=35)
      {
        System.out.println("Grade C");
      }
      else 
      {
        System.out.println("Fail");
      }
   }
}

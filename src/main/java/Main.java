import java.util.Scanner;

public class Main 
{
  public static void main(String[] args) 
  {
    System.out.println("Podaj rok: ");
    Scanner scanner = new Scanner(System.in);
    int rok = scanner.nextInt();
    if ((rok % 4 == 0 && rok % 100 != 0) || (rok % 400 == 0))
    {
      System.out.println("rok jest przestępny");
    } else 
    {
      System.out.println("rok nie jest przestępny");
    }



  }
} 
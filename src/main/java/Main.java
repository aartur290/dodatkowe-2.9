/*Zadanie2_9. TrzyPięć

Wypisz liczby od 1 do 100, ale:

-dla wielokrotności 3 wypisz "TRZY",

-dla wielokrotności 5 wypisz "PIĘĆ",

-dla wielokrotności jednocześnie 3 i 5 wypisz "TRZY-PIĘĆ",

-w pozostałych przypadkach wypisz samą liczbę.*/

public class Main {
  public static void main(String[] args)
  {
    for(int i=1; i<=100;i++)
    {
      System.out.print(i+" ");
      if(i%3==0 && i%5==0)
        System.out.print("TRZY-PIĘĆ");
      else if(i%3==0)
        System.out.print("TRZY");
      else if(i%5==0)
        System.out.print("PIĘĆ");
      System.out.println();
    }
  }

}
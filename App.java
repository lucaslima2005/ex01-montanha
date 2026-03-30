//Lucas Lima Silva de Paula
//1261937681


import java.util.*;

public class App {
    public static void main(String[] args) throws Exception {
      Scanner scanner = new Scanner(System.in);

      System.out.print("Digite um número inteiro: ");
      int num = scanner.nextInt();

      if (num % 2 == 0) {
          System.out.println(num + " é par.");
      } else {
          System.out.println(num + " é ímpar.");
      }

      scanner.close();
  }
}
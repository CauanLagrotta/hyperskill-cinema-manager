package cinema;

import java.util.Scanner;

public class Cinema {

    public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      System.out.print("Enter the number of rows: ");
      int rows = scanner.nextInt();
      if(rows > 9){
        System.out.println("number of seats and number of rows must be lower than 9");
        scanner.close();
      }
      System.out.println("> " + rows);

      System.out.print("Enter the number of seats in each rows: ");
      int seats = scanner.nextInt();
      if(seats > 9){
        System.out.println("number of seats and number of rows must be lower than 9");
        scanner.close();
      }
      System.out.println("> " + seats);

      System.out.println("Total income: ");

      int ticket = 0;
      int pickedSeats = rows * seats;

      if(pickedSeats <= 60){
        ticket = 10;
        System.out.println("$" + pickedSeats * ticket);

      } else {

        int firstHalf = (rows / 2) * seats;
        int firstHalfTicket = firstHalf * 10;

        int rest = (rows - rows / 2) * seats;
        int restTicket = rest * 8;

        int sum = firstHalfTicket + restTicket;
        System.out.println("$" + sum);
      }


      scanner.close();
    }
}
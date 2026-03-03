import java.util.Scanner;

public class Main {

    static Scanner s = new Scanner(System.in);

    public static void main(String[] args) {

        int a;
        boolean isrunning = true;

        System.out.println("**** !!! ---** WELCOME **--- !!! ****");
        System.out.println("You would be shown choices, PLEASE enter a Number to choose what you want to\n\n");

        // thinking ot implement a while loop
        // Which would use a String, converted into int for 'while' loop
        // User -> s.nextLine(); START/ END
        // START = 1 // END = 0


        // System.out.println("Enter Your Choice: ");
        // a = s.nextInt();


        //while -> if
        // This would be used for if elseif loop
        while (isrunning) {

            System.out.println(" |||---- Menu ----|||");
            System.out.println("1. Add a Book: ");
            System.out.println("2. Remove a Book: ");
            // System.out.println("3. Buy a Books: ");
            System.out.println("3. View all Books: ");
            System.out.println("0. Exit.........");

            System.out.print("\nEnter Your Choice: "); // Don't use println if you want to take input on the same line
            int choice = s.nextInt();




            switch (choice) {

                case 1:
                    System.out.println("Adding a Book ...");

                    s.nextLine();

                    System.out.print("Enter Book Name: ");
                    String name = s.nextLine();

                    System.out.print("Enter Book Price: ");
                    int price = s.nextInt();

                    Book newBook = new Book(name, price);

                    BookDAO dao = new BookDAO();
                    dao.addBook(newBook);

                    break;


                case 2:
                    System.out.println("Removing a Book ...");
                    System.out.print("Enter the ID of the Book you want to remove: ");
                    int id = s.nextInt();

                    BookDAO rem = new BookDAO();
                    rem.deleteBook(id);

                    break;


                case 3:
                    System.out.println("Showing all Books ...");
                    BookDAO viewDao = new BookDAO();
                    viewDao.viewAllBooks();

                    break;

                case 0:
                    System.out.println("Exiting Have a Good Day...");
                    isrunning = false;

                    break;

                default:
                    System.out.println("Invalid Input please type: 0, 1, 2 OR 3 ....\n\n\n");
            }
        }
        s.close();
    }


}
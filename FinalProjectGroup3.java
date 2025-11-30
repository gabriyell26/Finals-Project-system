package system;
import java.util.Scanner;

//user menu
//Input; User selects one of the following:
// Borrow Book
// Return Book
// Check Available Book
// Search Book

//Output: Display selected option and prompt for input.

public class FinalProjectGroup3 {
    public static void main(String[] args) {
        Scanner kbd = new Scanner(System.in);


// menu array
        String menu[] = {"Borrow Book", "Return Book", "Check Available Book", "Search Book", "Exit"};

        String[] categories = {"Fiction", "Non-Fiction", "Science", "History"};

        String[][] books = {
                // Fiction Books
                {"The Silent Forest", "Fiction", "Available"},
                {"Midnight Tales", "Fiction", "Available"},
                {"Beyond the Stars", "Fiction", "Available"},
                {"Lost Kingdom", "Fiction", "Available"},
                {"Ocean Whispers", "Fiction", "Available"},
                {"Echoes of Time", "Fiction", "Available"},
                {"Dreamcatcher", "Fiction", "Available"},
                {"Winter Nights", "Fiction", "Available"},
                {"Hidden Truths", "Fiction", "Available"},
                {"Golden Horizon", "Fiction", "Available"},

                // Non-Fiction Books
                {"Age of AI", "Non-Fiction", "Available"},
                {"A Brief History of Time", "Non-Fiction", "Available"},
                {"Bio Ethics Today", "Non-Fiction", "Available"},
                {"Global Warming: The Facts", "Non-Fiction", "Available"},
                {"The Space Race Chronicle", "Non-Fiction", "Available"},
                {"Art Theory and Practice", "Non-Ficion", "Available"},
                {"Economics 101", "Non-Fiction", "Available"},
                {"The Human Brain", "Non-Fiction", "Available"},
                {"Anatomy of the Body", "Non-Fiction", "Available"},
                {"Practical Philosophy", "Non-Fiction", "Available"},

                // Science Books
                {"The Martian", "Science", "Available"},
                {"Cosmos", "Science", "Available"},
                {"Quantum Worlds", "Science", "Available"},
                {"Genetics Explained", "Science", "Available"},
                {"Planet Earth", "Science", "Available"},
                {"Space Exploration", "Science", "Available"},
                {"The Solar System Guide", "Science", "Available"},
                {"Artificial Intelligence Basics", "Science", "Available"},
                {"Modern Chemistry", "Science", "Available"},
                {"Biology Today", "Science", "Available"},

                // History Books
                {"World War Chronicles", "History", "Available"},
                {"Ancient Civilizations", "History", "Available"},
                {"The Roman Empire", "History", "Available"},
                {"Philippine History", "History", "Available"},
                {"East Asian Dynasties", "History", "Available"},
                {"European Renaissance", "History", "Available"},
                {"The Medieval Era", "History", "Available"},
                {"Cold War Secrets", "History", "Available"},
                {"Heroes of Old", "History", "Available"},
                {"History of Nations", "History", "Available"}
        };

         String[][] borrower = new String[4][10];

         int[][] accessType = new int[4][10];

         int[][] daysBorrowed = new int[4][10];



// search books array (aayusin pa 'to) (ken, samantha)
        /*String[][] books = {
                {"The Martian", "Science", "Available"},
                {"Sapiens: A Brief History of Humankind", "History", "Available"},
                {"To Kill a Mockingbird", "Fiction", "Borrowed by Jane Doe"},
                {"Cosmos", "Science", "Available"},
                {"Educated: A Memoir", "Non-Fiction", "Available"},
                {"1984", "Fiction", "Available"},
                {"A Brief History of Time", "Science", "Available"},
                {"The Silk Roads: A New History of the World", "History", "Borrowed by John Smith"},
                {"The Great Gatsby", "Fiction", "Available"},
                {"Atomic Habits", "Non-Fiction", "Available"}
        };

        searchBooks(books, "The");
         */




//to loop if ever wala man sa choices pinili ni user (gab comment)
        System.out.println("Welcome to (lib name)!");
        boolean menuChecker = false;
        do {

// loop the menu choices.. index 0 to last index (gab comment)
            for (int i = 0; i < menu.length; i++) {
                System.out.println(i + 1 + ". " + menu[i]);
            }

            System.out.print("Enter your choice!: ");
            int choice = kbd.nextInt();

            switch (choice) {
                case 1:
                    //method 1 Borrow Book
                    /*
                    borrowBook();
                     */

                    menuChecker = true;
                    break;
                case 2:
                    //method 2 Return Book




                    menuChecker = true;
                    break;
                case 3:
                    //method 3 Check Available Books




                    menuChecker = true;
                    break;
                case 4:
                    //method 4 Search Book




                    menuChecker = true;
                    break;
                case 5:
                    System.out.println("Thank you for using (lib name)!");
                    System.exit(0);

                default:
                    System.out.println("Enter valid menu option");
                    continue;
            }


        }while(menuChecker == false);
    }






// borrow method by jethro, spenzer, and abigail
        /*public static void borrowBook() {
            Scanner kbd = new Scanner(System.in);

            System.out.println("=====================================");
            System.out.println("Select Category:");
            System.out.println("1. Fiction");
            System.out.println("2. Non-Fiction");
            System.out.println("3. Science");
            System.out.println("4. History");
            System.out.print("Enter choice: ");

            int choice = Integer.parseInt(kbd.nextLine());

            System.out.println("=====================================");

            String category;

            switch (choice) {
                case 1 -> category = "Fiction";
                case 2 -> category = "Non-Fiction";
                case 3 -> category = "Science";
                case 4 -> category = "History";
                default -> {
                    System.out.println("Invalid category!");
                    return;
                }
            }

            System.out.println("Available " + category + " Books:");
            int[] indexMap = new int[10];
            int count = 0;

            for (int i = 0; i < books.length; i++) {
                if (books[i][1].equals(category) && books[i][2].equals("Available")) {
                    indexMap[count] = i;
                    System.out.println((count + 1) + ". " + books[i][0]);
                    count++;
                }
            }

            if (count == 0) {
                System.out.println("No available books.");
                return;
            }


            System.out.print("Enter book number to borrow: ");
            int pick = Integer.parseInt(kbd.nextLine());

            System.out.println("=====================================");

            if (pick < 1 || pick > count) {
                System.out.println("Invalid selection!");
                return;
            }

            int bookIndex = indexMap[pick - 1];


            System.out.println("Access Type:");
            System.out.println("1. Overnight (50php)");
            System.out.println("2. Multi-Day (100php/day)");
            System.out.println("3. Monthly (1000php)");
            System.out.print("Choose type: ");

            int type = Integer.parseInt(kbd.nextLine());

            System.out.println("=====================================");

            int cost;
            int days = 0;

            switch (type) {
                case 1 -> cost = 50;
                case 2 -> {
                    System.out.print("Enter number of days: ");
                    days = Integer.parseInt(kbd.nextLine());
                    cost = days * 100;
                }
                case 3 -> cost = 1000;
                default -> {
                    System.out.println("Invalid access type!");
                    return;
                }
            }


            System.out.print("Enter Borrower Name: ");
            String borrowerName = kbd.nextLine();


            books[bookIndex][2] = "Borrowed by " + borrowerName;


            System.out.println("===== Borrowing Summary =====");
            System.out.println("Book: " + books[bookIndex][0]);
            System.out.println("Category: " + books[bookIndex][1]);
            System.out.println("Borrower: " + borrowerName);
            System.out.println("Access Type: " +
                    (type == 1 ? "Overnight" :
                            type == 2 ? "Multi-Day (" + days + " days)" :
                                    "Monthly"));
            System.out.println("Total Cost: ₱" + cost);


        }

         */




// search method by ken and samantha
    /*public static void checkAvailabilityByCategory() {
        Scanner kbd = new Scanner(System.in);

        System.out.println("Select a category to view available books:");
        for (int i = 0; i < categories.length; i++) {
            System.out.println((i + 1) + ". " + categories[i]);
        }

        System.out.print("Enter choice: ");
        int choice = Integer.parseInt(kbd.nextLine());

        if (choice < 1 || choice > categories.length) {
            System.out.println("Invalid category!");
            System.out.println();
            return;
        }

        String selectedCategory = categories[choice - 1];
        System.out.println("\nAvailable books in " + selectedCategory + ":");

        boolean found = false;
        for (String[] book : books) {
            String title = book[0];
            String category = book[1];
            String status = book[2];

            if (category.equalsIgnoreCase(selectedCategory) && status.equalsIgnoreCase("Available")) {
                System.out.println(" - " + title);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No available books found in this category.");
        }
        System.out.println();
    }


// search method by ken and samantha
    public static void searchBooks(String[][] books, String s) {

        String searchLower = s.toLowerCase();
        int count = 0;
        boolean firstMatch = true;

        for (int i = 0; i < books.length; i++) {
            String bookTitle = books[i][0];
            String bookCategory = books[i][1];
            String bookStatus = books[i][2];

            if (bookTitle.toLowerCase().contains(searchLower)) {
                if (firstMatch) {
                    System.out.println("\nSearch Results for '"+s+"'");
                    firstMatch = false;
                }

                System.out.println("Book: " + bookTitle + " | Category: " + bookCategory + " | Status: " + bookStatus);
                count++;
            }
        }

        if (count == 0) {
            System.out.println("No books found matching '" + s + "'.");
        }
    }

     */




// payment method by rehanna

    /*public static void CalculatePayment(){
        Scanner kbd = new Scanner(System.in);
        int overnight = 50, multiday = 100, monthly = 1000, price = 0, amount=0, months=0, days=0;
        char choice;

        System.out.println("=== PAYMENT ===\n");

        do {
            System.out.print("Number of Books: ");
            amount = Integer.parseInt(kbd.nextLine());

            if (amount < 1) {
                System.out.println("Invalid amount! Please enter an amount larger than 0.\n");
            }
        } while (amount < 1);

        do {
            System.out.print("Borrow Duration: ");
            choice = Character.toUpperCase(kbd.nextLine().charAt(0));

            if (choice != 'A' && choice != 'B' && choice != 'C') {
                System.out.println("Invalid choice! Please enter A, B, or C.\n");
            }
        } while (choice != 'A' && choice != 'B' && choice != 'C');

        switch (choice) {
            case 'A':
                price = amount * overnight;
                break;
            case 'B':
                do {
                    System.out.print("\nHow many days will the book be borrowed? ");
                    days = Integer.parseInt(kbd.nextLine());
                    price = amount * (multiday * days);

                    if (days < 1) {
                        System.out.println("Invalid amount! Please enter a number larger than 0.\n");
                    }
                } while (days < 1);
                break;
            case 'C':
                do {
                    System.out.print("\nHow many months will the book be borrowed? ");
                    months = Integer.parseInt(kbd.nextLine());
                    price = amount * (monthly * months);

                    if (months < 1) {
                        System.out.println("Invalid amount! Please enter a number larger than 0.\n");
                    }
                } while (months < 1);
                break;
        }
        System.out.println("\nYour total is " + price + " pesos.");
    }
    
     */



}
















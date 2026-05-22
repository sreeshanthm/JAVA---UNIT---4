import java.util.*;

class Book {
    int id;
    String title;
    String author;
    boolean issued;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.issued = false;
    }

    void display() {
        System.out.println(id + " | " + title + " | " + author + " | Issued: " + issued);
    }
}
class Library {
    ArrayList<Book> books = new ArrayList<>();
void addBook(Book b) {
        books.add(b);
        System.out.println("Book Added Successfully");
    }
    void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in library");
            return;
        }
        for (Book b : books) {
            b.display();
        }
    }
    void showAvailableBooks() {
        boolean found = false;
        for (Book b : books) {
            if (!b.issued) {
                b.display();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No available books");
        }
 }
    void totalBooks() {
        System.out.println("Total Books: " + books.size());
    }

    void searchBook(int id) throws Exception {
        for (Book b : books) {
            if (b.id == id) {
                b.display();
                return;
            }
        }
        throw new Exception("Book not found");
    }
    void issueBook(int id) throws Exception {
        for (Book b : books) {
            if (b.id == id) {
                if (b.issued)
                    throw new Exception("Book already issued");
                b.issued = true;
                System.out.println("Book Issued Successfully");
                return;
}
        }
    }
        void returnBook(int id) throws Exception {
        for (Book b : books) {
            if (b.id == id) {
                if (!b.issued)
                    throw new Exception("Book was not issued");
                b.issued = false;
                System.out.println("Book Returned Successfully");
                return;  
            }
        }
        throw new Exception("Book not found");
    }
    void removeBook(int id) throws Exception {
        Iterator<Book> it = books.iterator();
        while (it.hasNext()) {
            Book b = it.next();
            if (b.id == id) {
                it.remove();
                System.out.println("Book Removed");
                return;  
            }
        }
        throw new Exception("Book not found");
    }
}
public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Library lib = new Library();

        while (true) {
            System.out.println("\n===== Library Menu =====");
            System.out.println("1 Add Book");
            System.out.println("2 Display Books");
            System.out.println("3 Search Book");
            System.out.println("4 Issue Book");
            System.out.println("5 Return Book");
            System.out.println("6 Remove Book");
            System.out.println("7 Show Available Books"); 
            System.out.println("8 Total Books");          
            System.out.println("9 Exit");
            System.out.print("Enter Choice: ");
                  try {
                int choice = s.nextInt();
                if (choice == 1) {
                    System.out.print("Enter Book ID: ");
                    int id = s.nextInt();
                    s.nextLine();
                    System.out.print("Enter Title: ");
                    String title = s.nextLine();
                    System.out.print("Enter Author: ");
                    String author = s.nextLine();
                    lib.addBook(new Book(id, title, author));
                } 
                else if (choice == 2) {
                    lib.displayBooks();
                } 
                else if (choice == 3) {
                    System.out.print("Enter Book ID: ");
                    int id = s.nextInt();
                    lib.searchBook(id);
                } 
                else if (choice == 4) {
                    System.out.print("Enter Book ID: ");
                    int id = s.nextInt();
                    lib.issueBook(id);
                } 
                else if (choice == 5) {
                    System.out.print("Enter Book ID: ");
                    int id = s.nextInt();
                    lib.returnBook(id);
                } 
                else if (choice == 6) {
                    System.out.print("Enter Book ID: ");
                    int id = s.nextInt();
                    lib.removeBook(id);
                } 
                else if (choice == 7) {
                    lib.showAvailableBooks();   
                } 
                else if (choice == 8) {
                    lib.totalBooks();          
                } 
                else if (choice == 9) {
                    System.out.println("Program Ended");
                    break;
                } 
                else {
                    System.out.println("Invalid Choice");
                }
            } catch (InputMismatchException e) {
                System.out.println("Enter valid number");
                s.nextLine();
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                }
        }
           }
}

import java.util.*;
class Item {
    int id;
    String name;
    int qty;

    Item(int id, String name, int qty) {
        this.id = id;
        this.name = name;
        this.qty = qty;
    }
}
class ItemNotFoundException extends Exception {
    ItemNotFoundException(String msg) {
        super(msg);
    }
}
class Store<T> {
    HashMap<Integer, T> map = new HashMap<>();
    void add(int key, T value) throws Exception {
        if (map.containsKey(key))
            throw new Exception("Item ID already exists");
        map.put(key, value);
    }
T get(int key) {
        return map.get(key);
    }
    Collection<T> getAll() {
        return map.values();
    }
}
class Inventory {
    Store<Item> store = new Store<>();

    void addItem(Item i) throws Exception {
        store.add(i.id, i);
        System.out.println("Item Added Successfully");
    }
    Item find(int id) throws ItemNotFoundException {
        Item i = store.get(id);
        if (i == null)
            throw new ItemNotFoundException("Item not found");
        return i;
    }
    void sellItem(int id, int qty) throws Exception {
        Item i = find(id);
        if (i.qty < qty)
throw new Exception("Not enough stock");
        i.qty -= qty;
        System.out.println("Item Sold Successfully");
    }
void restockItem(int id, int qty) throws Exception {
        Item i = find(id);
        i.qty += qty;
        System.out.println("Item Restocked Successfully");
    }
    void searchByName(String name) {
        boolean found = false;
        for (Item i : store.getAll()) {
            if (i.name.equalsIgnoreCase(name)) {
                System.out.println(i.id + " | " + i.name + " | Qty: " + i.qty);
                found = true;
            }
        }
        if (!found)
            System.out.println("Item not found");
    }
    void view() {
        if (store.getAll().isEmpty()) {
            System.out.println("No items available");
            return;
 }
 System.out.println("\n--- Inventory ---");
        for (Item i : store.getAll()) {
            System.out.println(i.id + " | " + i.name + " | Qty: " + i.qty);
        }
    }
}
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Inventory inv = new Inventory();

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1 Add Item");
            System.out.println("2 View Items");
            System.out.println("3 Sell Item");
            System.out.println("4 Restock Item");
            System.out.println("5 Search by Name");
            System.out.println("6 Exit");
            System.out.print("Enter choice: ");
             int ch = sc.nextInt();
try {
                if (ch == 1) {
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Qty: ");
                    int qty = sc.nextInt();
                    inv.addItem(new Item(id, name, qty));
                }
                else if (ch == 2) {
                    inv.view();
                }
                else if (ch == 3) {
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    System.out.print("Qty: ");
                    int qty = sc.nextInt();
                    inv.sellItem(id, qty);
                }
                else if (ch == 4) {
                    System.out.print("ID: ");
                    int id = sc.nextInt();
System.out.print("Qty: ");
                    int qty = sc.nextInt();
                    inv.restockItem(id, qty);
                }
                 else if (ch == 5) {
                    sc.nextLine();
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    inv.searchByName(name);
                }
                else if (ch == 6) {
                    System.out.println("Program Ended");
                    break;
                }
                else {
                    System.out.println("Invalid choice");
                }

            } catch (ItemNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
               }
          } 
      }
}
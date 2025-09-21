import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static ArrayList<Bok> books = new ArrayList<>();
    public static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        
        initList();
        sortBooksByYear();
        printList();
        borrowBookWithQuestion();
        printList();
    }

    //fråga om att låna bok, ta emot svar --> lånaBok
    private static void borrowBookWithQuestion() {
        while (true) {
            System.out.println("Vill du låna en bok? j/n");
            String anser = input.nextLine();
            if (anser.equals("j")) {
                printListBorrobleBooks();
                borrowBook();
            } else {
                System.out.println("Tack för besöket, välkommen tillbaka!");
                break;
            }
        }
    }

    //Jämför och sortera böckerna efter publiceringsår med bubblesort
    public static void sortBooksByYear() {
        for (int i = 0; i < books.size() - 1; i++) {
            for (int j = i + 1; j < books.size(); j++) {
                // Om boken på plats i har större år än på plats j, byt plats
                if (books.get(i).getPublicationYear() > books.get(j).getPublicationYear()) {
                    Bok temp = books.get(i);
                    books.set(i, books.get(j));
                    books.set(j, temp);
                }
            }
        }
    }

    // lånaBok vilken bok? är den ledig? ändra bokens låningsstatus.
    private static void borrowBook() {
        System.out.println("Ange titeln på boken du vill låna: ");
        String searchTitel = input.nextLine();

        boolean found = false;
        for (Bok bok : books) {
            if (bok.getTitel().equalsIgnoreCase(searchTitel)) {
                found = true;
                if (!bok.isBorrowed()) {
                    bok.borrow();
                } else  {
                    System.out.println(bok.getTitel() + " är redan utlånad");
                }
                break;
            }
        }
        if (!found) {
            System.out.println("Boken hittades inte i biblioteket");
        }
    }

    //skriv ut alla bibliotekets böcker
    private static void printList() {
        System.out.println("Bibliotekets böcker: ");
        for (Bok bok : books) {
            System.out.println(bok.getTitel() + " av " + bok.getAuthorLastName() + " (" + bok.getPublicationYear() + ") " + bok.loanStatus());

        }
    }
    //skriv ut alla böcker som finns i biblioteket just nu
    private static void printListBorrobleBooks() {
        System.out.println("Dessa böcker finns att låna just nu: ");
        for (Bok bok : books) {
            if (!bok.isBorrowed()) {
                System.out.print(bok.getTitel() + " ");
            }
        }
    }

    //Lägg in böcker i biblioteket
    private static void initList() {
        books.add(new Bok("Två Städer", "Dickens", 1859));
        books.add(new Bok("Sagan Om Ringen", "Tolkien", 1954));
        books.add(new Bok("Harry Potter", "Rowling", 1997));
        books.add(new Bok("Alkemisten", "Coelho", 1988));
    }

}
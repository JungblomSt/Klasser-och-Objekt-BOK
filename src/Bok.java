public class Bok {
    private String titel;
    private String authorLastName;
    private int publicationYear;
    private boolean isBorrowed;

    public Bok(String titel, String authorLastName, int publicationYear) {
        this.titel = titel;
        this.authorLastName = authorLastName;
        this.publicationYear = publicationYear;
        this.isBorrowed = false;
    }

    //isBorrowed: visa true == "Utlånad", false == "Tillgänglig"
    public String loanStatus(){
        return this.isBorrowed ? "Utlånad" : "Tillgänglig";
        }

    //isBorrowed: kolla om boken finns inne --> ändra status
    public void borrow() {
        if (!this.isBorrowed) {
            this.isBorrowed = true;
            System.out.println("Du lånar: " + this.titel);
        } else {
            System.out.println(this.titel + "finns inte inne");
        }
    }
    //Getters o setters
    public String getTitel() {
        return titel;
    }

    public void setTitel(String titel) {
        this.titel = titel;
    }

    public String getAuthorLastName() {
        return authorLastName;
    }

    public void setAuthorLastName(String authorLastName) {
        this.authorLastName = authorLastName;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public void setBorrowed(boolean borrowed) {
        isBorrowed = borrowed;
    }
}

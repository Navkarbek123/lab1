public class Librarybook {
    private String booktitle;
    private String author;
    private int page;
    public Librarybook() {
        booktitle = "unknown";
        author = "unknown";
        page = 1;
    }
    public Librarybook(String booktitle, String author, int page) {
        this.booktitle = booktitle;
        this.author = author;
        setpage(page);
    }
    public String getbooktitle() {
        return booktitle;
    }
    public String getauthor() {
        return author;
    }
    public int getpage() {
        return page;
    }
    public void setbooktitle(String booktitle) {
        this.booktitle = booktitle;
    }
    public void setauthor(String author) {
        this.author = author;
    }
    public void setpage(int page) {
        if (page > 0) {
            this.page = page;
        }
    }
    public boolean isthick() {
        if (page > 500) {
            return true;
        } else {
            return false;
        }
    }
    public static void main(String[] args) {
        Librarybook book1 = new Librarybook("Calculus", "Mr Pinto", 100000000);
        Librarybook book2 = new Librarybook();
        book2.setpage(-50);
        System.out.println("book 1");
        System.out.println("title " + book1.getbooktitle());
        System.out.println("author " + book1.getauthor());
        System.out.println("pages " + book1.getpage());
        System.out.println("Isthick " + book1.isthick());
        System.out.println();
        System.out.println("book 2");
        System.out.println("title " + book2.getbooktitle());
        System.out.println("author " + book2.getauthor());
        System.out.println("pages " + book2.getpage());
        System.out.println("Isthick? " + book2.isthick());
    }
}
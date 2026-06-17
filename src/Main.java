import java.util.Map;

/**
 * Kütüphane sisteminin demo akışı.
 *
 * <p>Tüm parçalar burada elle bağlanır (manuel dependency injection):
 * önce repository'ler, sonra onları kullanan servis, en sonra cephe Library.
 * Spring'i (H17) öğrendiğinde bu bağlama işini framework yapacak.
 */
public class Main {

    public static void main(String[] args) {
        // 1. Bağımlılıkları kur (DI: dıştan içe doğru)
        BookRepository bookRepo = new BookRepository();
        MemberRepository memberRepo = new MemberRepository();
        BorrowService borrowService = new BorrowService(bookRepo, memberRepo);
        Library library = new Library(bookRepo, memberRepo, borrowService);

        // 2. Yazarlar
        Writer orwell = new Writer("George Orwell");
        Writer tolkien = new Writer("J.R.R. Tolkien");

        // 3. Kitaplar (ekleme sırası karışık — TreeSet yıla göre sıralayacak)
        library.addBook(new Book("978-1", "1984", orwell, 1949));
        library.addBook(new Book("978-2", "Hayvan Çiftliği", orwell, 1945));
        library.addBook(new Book("978-3", "Hobbit", tolkien, 1937));
        library.addBook(new Book("978-4", "Yüzüklerin Efendisi", tolkien, 1954));

        // 4. Üyeler
        Member ali = new Member("M01", "Ali Veli");
        Member ayse = new Member("M02", "Ayşe Kaya");
        library.addMember(ali);
        library.addMember(ayse);
        library.addMember(new Member("M01", "Sahte Ali")); // aynı id → eklenmez

        // 5. Ödünç işlemleri
        library.borrow(ali, library.allBooks().get(0));
        library.borrow(ali, library.allBooks().get(1));
        library.borrow(ayse, library.allBooks().get(2));

        // 6. Raporlar
        System.out.println("=== Yayın yılına göre kitaplar (TreeSet) ===");
        for (Book book : library.booksByYear()) {
            System.out.println("  " + book);
        }

        System.out.println("\n=== Üye sayısı (Set tekilliği) ===");
        System.out.println("  " + library.allMembers().size() + " üye");

        System.out.println("\n=== En çok ödünç alanlar ===");
        Map<Member, Integer> top = library.topBorrowers(2);
        for (Member member : top.keySet()) {
            System.out.println("  " + member + " → " + top.get(member) + " kitap");
        }
    }
}

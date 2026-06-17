import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Kütüphane Ödünç Sistemi testleri")
class LibrarySystemTest {

    private BookRepository bookRepo;
    private MemberRepository memberRepo;
    private BorrowService borrowService;
    private Library library;

    private Writer orwell;
    private Writer tolkien;
    private Book book1984;     // 1949
    private Book animalFarm;   // 1945
    private Book hobbit;       // 1937
    private Member ali;
    private Member ayse;

    @BeforeEach
    void setUp() {
        bookRepo = new BookRepository();
        memberRepo = new MemberRepository();
        borrowService = new BorrowService(bookRepo, memberRepo);
        library = new Library(bookRepo, memberRepo, borrowService);

        orwell = new Writer("George Orwell");
        tolkien = new Writer("J.R.R. Tolkien");
        book1984 = new Book("978-1", "1984", orwell, 1949);
        animalFarm = new Book("978-2", "Animal Farm", orwell, 1945);
        hobbit = new Book("978-3", "Hobbit", tolkien, 1937);

        ali = new Member("M01", "Ali Veli");
        ayse = new Member("M02", "Ayse Kaya");
    }

    // --- Entity equals/hashCode ---

    @Test
    @DisplayName("Writer: aynı isim eşit ve aynı hashCode")
    void writer_equality() {
        Writer a = new Writer("Orwell");
        Writer b = new Writer("Orwell");
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    @DisplayName("Member: aynı id eşit kabul edilir")
    void member_equalityById() {
        Member a = new Member("M01", "Ali");
        Member b = new Member("M01", "Baska Isim");
        assertEquals(a, b, "Aynı id'ye sahip üyeler eşit olmalı");
    }

    @Test
    @DisplayName("Book: aynı ISBN eşit kabul edilir")
    void book_equalityByIsbn() {
        Book a = new Book("X", "Title A", orwell, 2000);
        Book b = new Book("X", "Title B", tolkien, 2010);
        assertEquals(a, b, "Aynı ISBN'e sahip kitaplar eşit olmalı");
    }

    // --- Book Comparable (TreeSet sıralaması) ---

    @Test
    @DisplayName("Book.compareTo: erken yıl önce gelir")
    void book_compareByYear() {
        assertTrue(hobbit.compareTo(book1984) < 0, "1937 < 1949 olmalı");
        assertTrue(book1984.compareTo(hobbit) > 0);
    }

    @Test
    @DisplayName("booksByYear: yayın yılına göre artan sıralı döner")
    void library_booksSortedByYear() {
        library.addBook(book1984);   // 1949
        library.addBook(animalFarm); // 1945
        library.addBook(hobbit);     // 1937
        List<Book> sorted = library.booksByYear();
        assertEquals(hobbit, sorted.get(0), "İlk: 1937");
        assertEquals(animalFarm, sorted.get(1), "İkinci: 1945");
        assertEquals(book1984, sorted.get(2), "Üçüncü: 1949");
    }

    // --- BookRepository ---

    @Test
    @DisplayName("addBook: aynı kitap iki kez eklenmez")
    void bookRepo_noDuplicates() {
        library.addBook(book1984);
        library.addBook(book1984);
        assertEquals(1, library.allBooks().size());
    }

    @Test
    @DisplayName("booksByWriter: yazara göre kitapları gruplar")
    void bookRepo_byWriter() {
        library.addBook(book1984);
        library.addBook(animalFarm);
        library.addBook(hobbit);
        List<Book> orwellBooks = library.booksByWriter(orwell);
        assertEquals(2, orwellBooks.size());
        assertTrue(orwellBooks.contains(book1984));
        assertTrue(orwellBooks.contains(animalFarm));
        assertEquals(1, library.booksByWriter(tolkien).size());
    }

    @Test
    @DisplayName("findByIsbn: var olan kitabı bulur, olmayan için null")
    void bookRepo_findByIsbn() {
        library.addBook(book1984);
        assertEquals(book1984, bookRepo.findByIsbn("978-1"));
        assertNull(bookRepo.findByIsbn("yok"));
    }

    @Test
    @DisplayName("BookRepository Repository<Book> arayüzünü implement eder (DIP)")
    void bookRepo_isRepository() {
        assertInstanceOf(Repository.class, bookRepo,
                "BookRepository Repository<Book> implement etmeli");
    }

    // --- MemberRepository (Set tekilliği) ---

    @Test
    @DisplayName("addMember: aynı id'li üye iki kez eklenmez (Set)")
    void memberRepo_uniqueById() {
        library.addMember(ali);
        library.addMember(new Member("M01", "Sahte Ali"));
        assertEquals(1, library.allMembers().size());
    }

    @Test
    @DisplayName("findById: var olan üyeyi bulur, olmayan için null")
    void memberRepo_findById() {
        library.addMember(ali);
        assertEquals(ali, memberRepo.findById("M01"));
        assertNull(memberRepo.findById("M99"));
    }

    // --- BorrowService ---

    @Test
    @DisplayName("borrow: geçerli üye ve kitapla başarılı olur")
    void borrow_success() {
        library.addBook(book1984);
        library.addMember(ali);
        assertTrue(library.borrow(ali, book1984));
        assertTrue(library.isBorrowed(book1984));
        assertEquals(1, library.borrowedBy(ali).size());
    }

    @Test
    @DisplayName("borrow: kayıtlı olmayan üye ödünç alamaz")
    void borrow_unknownMember_fails() {
        library.addBook(book1984);
        assertFalse(library.borrow(ali, book1984), "Üye kayıtlı değil");
    }

    @Test
    @DisplayName("borrow: depoda olmayan kitap ödünç alınamaz")
    void borrow_unknownBook_fails() {
        library.addMember(ali);
        assertFalse(library.borrow(ali, book1984), "Kitap depoda yok");
    }

    @Test
    @DisplayName("borrow: aynı kitap aynı anda iki üyeye verilemez")
    void borrow_alreadyBorrowed_fails() {
        library.addBook(book1984);
        library.addMember(ali);
        library.addMember(ayse);
        assertTrue(library.borrow(ali, book1984));
        assertFalse(library.borrow(ayse, book1984), "Kitap zaten ödünçte");
    }

    @Test
    @DisplayName("returnBook: ödünç alınan kitap iade edilince tekrar müsait olur")
    void returnBook_success() {
        library.addBook(book1984);
        library.addMember(ali);
        library.borrow(ali, book1984);
        assertTrue(library.returnBook(ali, book1984));
        assertFalse(library.isBorrowed(book1984), "İade sonrası müsait olmalı");
        assertTrue(library.borrowedBy(ali).isEmpty());
    }

    @Test
    @DisplayName("returnBook: üyenin tutmadığı kitap iade edilemez")
    void returnBook_notHeld_fails() {
        library.addBook(book1984);
        library.addMember(ali);
        assertFalse(library.returnBook(ali, book1984));
    }

    @Test
    @DisplayName("returnBook sonrası kitap başka üyeye verilebilir")
    void returnThenBorrowAgain() {
        library.addBook(book1984);
        library.addMember(ali);
        library.addMember(ayse);
        library.borrow(ali, book1984);
        library.returnBook(ali, book1984);
        assertTrue(library.borrow(ayse, book1984), "İade sonrası tekrar verilebilmeli");
    }

    // --- topBorrowers (Map sort) ---

    @Test
    @DisplayName("topBorrowers: en çok tutan üyeyi başa koyar (azalan)")
    void topBorrowers_ordering() {
        Book b1 = new Book("A", "A", orwell, 2001);
        Book b2 = new Book("B", "B", orwell, 2002);
        Book b3 = new Book("C", "C", orwell, 2003);
        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);
        library.addMember(ali);
        library.addMember(ayse);

        library.borrow(ali, b1);
        library.borrow(ali, b2);
        library.borrow(ayse, b3);

        Map<Member, Integer> top = library.topBorrowers(2);
        List<Member> order = new java.util.ArrayList<>(top.keySet());
        assertEquals(ali, order.get(0), "Ali 2 kitapla başta olmalı");
        assertEquals(2, top.get(ali));
        assertEquals(1, top.get(ayse));
    }

    @Test
    @DisplayName("topBorrowers: n istenenden az üye varsa hepsini döner")
    void topBorrowers_fewerThanN() {
        library.addBook(book1984);
        library.addMember(ali);
        library.borrow(ali, book1984);
        assertEquals(1, library.topBorrowers(5).size());
    }

    @Test
    @DisplayName("topBorrowers: n <= 0 için boş Map")
    void topBorrowers_zero() {
        library.addBook(book1984);
        library.addMember(ali);
        library.borrow(ali, book1984);
        assertTrue(library.topBorrowers(0).isEmpty());
    }

    @Test
    @DisplayName("allBooks: dönen liste değiştirilse iç durum bozulmaz (kapsülleme)")
    void allBooks_returnsCopy() {
        library.addBook(book1984);
        List<Book> books = library.allBooks();
        books.clear();
        assertEquals(1, library.allBooks().size(), "İç liste etkilenmemeli");
    }
}

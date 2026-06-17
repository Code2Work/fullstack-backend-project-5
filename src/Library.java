import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Kütüphane cephesi (facade).
 *
 * <p>SRP gereği her iş ayrı bir sınıfa verilmiştir; Library bu parçaları
 * birleştirip dış dünyaya tek bir sade arayüz sunar. Kendi içinde iş mantığı
 * tutmaz, sorumlulukları repository'lere ve servise yönlendirir (delegation).
 *
 * <p>Bağımlılıklar constructor ile enjekte edilir (Dependency Injection),
 * böylece test sırasında sahte (fake) repository'ler kolayca verilebilir.
 *
 * <p>NOT: Bu sınıftaki tüm metodlar TEK satırlık delegasyondur — ilgili
 * repository/servis çağrısını döndür. İş mantığı YAZMA, sadece yönlendir.
 */
public class Library {

    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final BorrowService borrowService;

    public Library(BookRepository bookRepository,
                   MemberRepository memberRepository,
                   BorrowService borrowService) {
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
        this.borrowService = borrowService;
    }

    // --- Kitap işlemleri ---

    public void addBook(Book book) {
        // TODO 1: bookRepository.add(book) çağır.
    }

    public List<Book> allBooks() {
        // TODO 2: bookRepository.findAll() döndür.
        return new ArrayList<>(); // TODO: bu satırı güncelle
    }

    /** Yayın yılına göre artan sıralı kitap listesi (TreeSet doğal sıralama). */
    public List<Book> booksByYear() {
        // TODO 3: bookRepository.booksSortedByYear() döndür.
        return new ArrayList<>(); // TODO: bu satırı güncelle
    }

    /** Verilen yazarın kitapları. */
    public List<Book> booksByWriter(Writer writer) {
        // TODO 4: bookRepository.booksOf(writer) döndür.
        return new ArrayList<>(); // TODO: bu satırı güncelle
    }

    // --- Üye işlemleri ---

    public void addMember(Member member) {
        // TODO 5: memberRepository.add(member) çağır.
    }

    public List<Member> allMembers() {
        // TODO 6: memberRepository.findAll() döndür.
        return new ArrayList<>(); // TODO: bu satırı güncelle
    }

    // --- Ödünç işlemleri (servise delege edilir) ---

    public boolean borrow(Member member, Book book) {
        // TODO 7: borrowService.borrow(member, book) döndür.
        return false; // TODO: bu satırı güncelle
    }

    public boolean returnBook(Member member, Book book) {
        // TODO 8: borrowService.returnBook(member, book) döndür.
        return false; // TODO: bu satırı güncelle
    }

    public List<Book> borrowedBy(Member member) {
        // TODO 9: borrowService.borrowedBy(member) döndür.
        return new ArrayList<>(); // TODO: bu satırı güncelle
    }

    public boolean isBorrowed(Book book) {
        // TODO 10: borrowService.isBorrowed(book) döndür.
        return false; // TODO: bu satırı güncelle
    }

    public Map<Member, Integer> topBorrowers(int n) {
        // TODO 11: borrowService.topBorrowers(n) döndür.
        return new LinkedHashMap<>(); // TODO: bu satırı güncelle
    }
}

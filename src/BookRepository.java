import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/**
 * Kitapların tek sorumluluğa sahip deposu (SRP).
 *
 * <p>Sadece kitap saklama/sorgulama işiyle ilgilenir; ödünç alma mantığı
 * burada DEĞİL, {@code BorrowService} içindedir.
 *
 * <p>İçeride üç farklı koleksiyon kullanılır:
 * <ul>
 *   <li>{@code List<Book> books} — ekleme sırasını koruyan ana liste.</li>
 *   <li>{@code Map<Writer, List<Book>> booksByWriter} — yazar → kitapları
 *       indeksi (gruplama).</li>
 *   <li>{@code TreeSet<Book> byYear} — yayın yılına göre otomatik sıralı set
 *       (Book.compareTo doğal sıralaması).</li>
 * </ul>
 */
public class BookRepository implements Repository<Book> {

    private final List<Book> books = new ArrayList<>();
    private final Map<Writer, List<Book>> booksByWriter = new HashMap<>();
    private final TreeSet<Book> byYear = new TreeSet<>();

    @Override
    public void add(Book book) {
        // TODO 1: book null ise veya books.contains(book) ise (zaten var) return.
        // TODO 2: book'u books listesine ve byYear TreeSet'ine ekle.
        // TODO 3: Yazar indeksini güncelle. booksByWriter.get(book.getWriter()) ile listeyi al;
        //         null ise yeni ArrayList oluşturup put et. Sonra o listeye book'u ekle.
    }

    @Override
    public void remove(Book book) {
        // TODO 4: book null veya books.contains(book) değilse return.
        // TODO 5: book'u books ve byYear'dan çıkar.
        // TODO 6: booksByWriter.get(book.getWriter()) ile yazarın listesini al;
        //         null değilse book'u o listeden çıkar. Liste boşaldıysa
        //         booksByWriter.remove(book.getWriter()) ile anahtarı sil.
    }

    @Override
    public List<Book> findAll() {
        // TODO 7: books'un bir KOPYASINI döndür: return new ArrayList<>(books);
        //         (Dış kod iç listeyi bozamasın diye kopya döndürülür.)
        return new ArrayList<>(); // TODO: bu satırı güncelle
    }

    @Override
    public int count() {
        // TODO 8: books.size() döndür.
        return 0; // TODO: bu satırı güncelle
    }

    /** ISBN ile kitap bulur; yoksa {@code null}. */
    public Book findByIsbn(String isbn) {
        // TODO 9: books üzerinde dön; getIsbn().equals(isbn) eşleşirse o kitabı
        //         döndür. Döngü biterse null döndür.
        return null; // TODO: bu satırı güncelle
    }

    /** Verilen yazarın kitaplarını döndürür; yoksa boş liste. */
    public List<Book> booksOf(Writer writer) {
        // TODO 10: booksByWriter.get(writer) ile listeyi al. null ise boş liste,
        //          değilse listenin KOPYASINI (new ArrayList<>(liste)) döndür.
        return new ArrayList<>(); // TODO: bu satırı güncelle
    }

    /**
     * Tüm kitapları yayın yılına göre artan sırada döndürür.
     * TreeSet'in doğal sıralaması (Book.compareTo) kullanılır.
     */
    public List<Book> booksSortedByYear() {
        // TODO 11: byYear TreeSet'ini bir ArrayList'e çevirip döndür:
        //          return new ArrayList<>(byYear);
        return new ArrayList<>(); // TODO: bu satırı güncelle
    }
}

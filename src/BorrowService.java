import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Ödünç alma/iade iş mantığı (SRP: sadece ödünç süreçleri).
 *
 * <p>DIP gereği somut repository tiplerine değil {@code Repository<Book>} ve
 * {@code Repository<Member>} arayüzlerine bağımlıdır; bunlar constructor ile
 * dışarıdan enjekte edilir (Dependency Injection).
 *
 * <p>Tutulan koleksiyonlar:
 * <ul>
 *   <li>{@code Map<Member, List<Book>> borrowHistory} — her üyenin şu an
 *       elinde tuttuğu kitaplar.</li>
 *   <li>{@code Set<Book> borrowedBooks} — şu an ödünçte olan kitaplar
 *       (aynı kopya iki kez verilemez).</li>
 * </ul>
 */
public class BorrowService {

    private final Repository<Book> bookRepository;
    private final Repository<Member> memberRepository;

    private final Map<Member, List<Book>> borrowHistory = new HashMap<>();
    private final Set<Book> borrowedBooks = new HashSet<>();

    /** Constructor injection — DIP: arayüze bağımlı, somut sınıfa değil. */
    public BorrowService(Repository<Book> bookRepository, Repository<Member> memberRepository) {
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
    }

    /**
     * Bir üyeye bir kitabı ödünç verir.
     * Şu durumlarda başarısız olur ({@code false} döner):
     * <ul>
     *   <li>üye veya kitap {@code null}</li>
     *   <li>üye sistemde kayıtlı değil</li>
     *   <li>kitap depoda yok</li>
     *   <li>kitap zaten başka biri tarafından ödünç alınmış</li>
     * </ul>
     *
     * @return işlem başarılıysa {@code true}
     */
    public boolean borrow(Member member, Book book) {
        // TODO 1: member veya book null ise false döndür (guard clause).
        // TODO 2: Üye kayıtlı değilse false döndür. İpucu:
        //         memberRepository.findAll().contains(member)
        // TODO 3: Kitap depoda yoksa false döndür:
        //         bookRepository.findAll().contains(book)
        // TODO 4: Kitap zaten ödünçteyse (borrowedBooks.contains(book)) false döndür.
        // TODO 5: book'u borrowedBooks'a ekle.
        // TODO 6: borrowHistory.get(member) ile üyenin listesini al; null ise yeni ArrayList
        //         oluşturup put et. Sonra o listeye book'u ekle.
        // TODO 7: true döndür.
        return false; // TODO: bu satırı güncelle
    }

    /**
     * Üyenin elindeki kitabı iade eder.
     *
     * @return iade başarılıysa {@code true}; üye bu kitabı tutmuyorsa
     *         {@code false}
     */
    public boolean returnBook(Member member, Book book) {
        // TODO 8: member veya book null ise false döndür.
        // TODO 9: borrowHistory.get(member) ile üyenin listesini al.
        //         Liste null ise veya book'u içermiyorsa false döndür.
        // TODO 10: book'u üyenin listesinden ve borrowedBooks'tan çıkar.
        // TODO 11: true döndür.
        return false; // TODO: bu satırı güncelle
    }

    /** Üyenin şu an elinde tuttuğu kitaplar (kopya). */
    public List<Book> borrowedBy(Member member) {
        // TODO 12: borrowHistory.get(member) ile listeyi al; null ise boş liste,
        //          değilse listenin KOPYASINI (new ArrayList<>(liste)) döndür.
        return new ArrayList<>(); // TODO: bu satırı güncelle
    }

    /** Bir kitabın şu an ödünçte (müsait değil) olup olmadığı. */
    public boolean isBorrowed(Book book) {
        // TODO 13: borrowedBooks.contains(book) döndür.
        return false; // TODO: bu satırı güncelle
    }

    /**
     * Şu an en çok kitap tutan ilk {@code n} üyeyi, tuttukları kitap
     * sayısına göre azalan sırada döndürür.
     *
     * <p>Map'i değere göre sıralama: üyeleri bir listeye al, seçmeli sıralama
     * (selection sort) ile her turda en çok kitap tutanı öne taşı, ilk n tanesini
     * LinkedHashMap'e ekle (LinkedHashMap ekleme sırasını korur).
     *
     * @param n döndürülecek üye sayısı (0 veya negatifse boş Map)
     * @return üye → tuttuğu kitap sayısı, azalan sıralı
     */
    public Map<Member, Integer> topBorrowers(int n) {
        // TODO 14: Sonuç için boş bir LinkedHashMap<Member, Integer> oluştur.
        //          n <= 0 ise boş Map'i döndür.
        // TODO 15: borrowHistory.keySet()'i bir ArrayList<Member>'e al (members).
        // TODO 16: limit = Math.min(n, members.size()). Seçmeli sıralama yap:
        //          dış döngü i=0..limit; iç döngü j=i+1..members.size() ile EN ÇOK kitap
        //          tutanın index'ini (maxIndex) bul (borrowHistory.get(üye).size() karşılaştır).
        //          members[i] ile members[maxIndex]'i yer değiştir.
        // TODO 17: members[i]'yi result'a ekle: result.put(üye, borrowHistory.get(üye).size()).
        // TODO 18: result'u döndür.
        return new LinkedHashMap<>(); // TODO: bu satırı güncelle
    }
}

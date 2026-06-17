import java.util.List;

/**
 * Genel depolama (repository) sözleşmesi.
 *
 * <p>DIP (Dependency Inversion Principle): Üst seviye sınıflar (örn.
 * {@code BorrowService}, {@code Library}) somut {@code BookRepository}
 * yerine bu soyut {@code Repository<T>} arayüzüne bağımlı olur. Böylece
 * yarın depolamayı veritabanına taşırsak üst seviye kod değişmez.
 *
 * @param <T> Depolanan entity tipi (Book, Member, ...)
 */
public interface Repository<T> {

    /** Yeni bir öğe ekler. */
    void add(T item);

    /** Verilen öğeyi siler; bulunamazsa bir şey yapmaz. */
    void remove(T item);

    /** Tüm öğelerin bir kopyasını döndürür (dış müdahaleye kapalı). */
    List<T> findAll();

    /** Depodaki öğe sayısı. */
    int count();
}

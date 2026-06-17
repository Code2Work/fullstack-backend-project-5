import java.util.Objects;

/**
 * Bir kitabı temsil eden POJO entity.
 *
 * <p>{@code Comparable<Book>} implement eder: doğal sıralama (natural ordering)
 * yayın yılına göredir. Böylece {@code TreeSet<Book>} kitapları otomatik olarak
 * yıl sırasına dizer. Aynı yıl için isim ile ikincil sıralama yapılır ki
 * TreeSet aynı yıla sahip iki farklı kitabı yanlışlıkla "eşit" sayıp atmasın.
 *
 * <p>{@code equals}/{@code hashCode} ISBN üzerinden tanımlıdır — kitabın
 * kimliği ISBN'dir, başlık veya yıl değil.
 */
public class Book implements Comparable<Book> {

    private final String isbn;
    private final String title;
    private final Writer writer;
    private final int year;

    public Book(String isbn, String title, Writer writer, int year) {
        this.isbn = isbn;
        this.title = title;
        this.writer = writer;
        this.year = year;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public Writer getWriter() {
        return writer;
    }

    public int getYear() {
        return year;
    }

    /**
     * Doğal sıralama: önce yayın yılına göre (artan), eşitse başlığa göre.
     * İkincil kriter olmasaydı TreeSet aynı yıla sahip kitapları eşit sanıp
     * birini atardı.
     */
    @Override
    public int compareTo(Book other) {
        // TODO 1: Yılları karşılaştır: int byYear = Integer.compare(this.year, other.year);
        // TODO 2: byYear != 0 ise byYear döndür (yıllar farklı, karar verildi).
        // TODO 3: Yıllar eşitse başlığa göre sırala:
        //         return this.title.compareTo(other.title);
        return 0; // TODO: bu satırı güncelle
    }

    /** Kitabın kimliği ISBN'dir. */
    @Override
    public boolean equals(Object o) {
        // TODO 4: this == o ise true döndür.
        // TODO 5: o null veya getClass() != o.getClass() ise false döndür.
        // TODO 6: o'yu Book'a cast et, Objects.equals(isbn, other.isbn) döndür.
        return false; // TODO: bu satırı güncelle
    }

    @Override
    public int hashCode() {
        // TODO 7: Objects.hash(isbn) döndür.
        return 0; // TODO: bu satırı güncelle
    }

    @Override
    public String toString() {
        return "\"" + title + "\" (" + year + ") - " + writer;
    }
}

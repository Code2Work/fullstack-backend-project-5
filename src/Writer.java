import java.util.Objects;

/**
 * Bir kitabın yazarını temsil eden POJO entity.
 *
 * <p>Writer nesneleri Map'lerde KEY olarak kullanılır
 * ({@code Map<Writer, List<Book>> booksByWriter}). Bu yüzden
 * {@code equals} ve {@code hashCode} doğru biçimde override edilmelidir;
 * aksi halde aynı yazarın iki ayrı nesnesi Map'te farklı anahtar sayılır.
 */
public class Writer {

    private final String name;

    public Writer(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    /**
     * İki Writer aynı isme sahipse eşit kabul edilir.
     * Map anahtarı olarak kullanıldığı için bu kontrat şarttır.
     */
    @Override
    public boolean equals(Object o) {
        // TODO 1: this == o ise true döndür (referans eşitliği — kısa devre).
        // TODO 2: o null ise veya getClass() != o.getClass() ise false döndür.
        // TODO 3: o'yu Writer'a cast et ve Objects.equals(name, other.name) döndür.
        return false; // TODO: bu satırı güncelle
    }

    @Override
    public int hashCode() {
        // TODO 4: Objects.hash(name) döndür. equals neye bakıyorsa hashCode da
        //         aynı alana bakmalı (equals/hashCode kontratı).
        return 0; // TODO: bu satırı güncelle
    }

    @Override
    public String toString() {
        return name;
    }
}

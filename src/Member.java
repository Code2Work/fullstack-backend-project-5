import java.util.Objects;

/**
 * Kütüphane üyesini temsil eden POJO entity.
 *
 * <p>Üyeler {@code Set<Member>} içinde tutulur — aynı id'ye sahip üye
 * iki kez eklenemez. Bunu garanti etmek için {@code equals} ve
 * {@code hashCode} {@code id} üzerinden tanımlanır.
 */
public class Member {

    private final String id;
    private final String name;

    public Member(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    /** İki üye aynı id'ye sahipse eşittir (Set tekilliği için). */
    @Override
    public boolean equals(Object o) {
        // TODO 1: this == o ise true döndür.
        // TODO 2: o null ise veya getClass() != o.getClass() ise false döndür.
        // TODO 3: o'yu Member'a cast et ve Objects.equals(id, other.id) döndür.
        //         DİKKAT: name'e DEĞİL, sadece id'ye bak.
        return false; // TODO: bu satırı güncelle
    }

    @Override
    public int hashCode() {
        // TODO 4: Objects.hash(id) döndür (equals ile aynı alan).
        return 0; // TODO: bu satırı güncelle
    }

    @Override
    public String toString() {
        return name + " (" + id + ")";
    }
}

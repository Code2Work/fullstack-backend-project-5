import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Üyelerin tek sorumluluğa sahip deposu (SRP).
 *
 * <p>{@code Set<Member>} kullanılır — aynı id'ye sahip üye iki kez eklenemez
 * (Member.equals/hashCode id üzerinden tanımlı). {@code LinkedHashSet} seçildi
 * çünkü hem tekillik garantisi hem de ekleme sırasının korunması istenir.
 */
public class MemberRepository implements Repository<Member> {

    private final Set<Member> members = new LinkedHashSet<>();

    @Override
    public void add(Member member) {
        // TODO 1: member null ise return.
        // TODO 2: members.add(member) çağır. Set olduğu için aynı id zaten
        //         varsa sessizce yok sayılır (Member.equals id'ye bakıyor).
    }

    @Override
    public void remove(Member member) {
        // TODO 3: members.remove(member) çağır.
    }

    @Override
    public List<Member> findAll() {
        // TODO 4: members'ın KOPYASINI liste olarak döndür:
        //         return new ArrayList<>(members);
        return new ArrayList<>(); // TODO: bu satırı güncelle
    }

    @Override
    public int count() {
        // TODO 5: members.size() döndür.
        return 0; // TODO: bu satırı güncelle
    }

    /** id ile üye bulur; yoksa {@code null}. */
    public Member findById(String id) {
        // TODO 6: members üzerinde dön; getId().equals(id) eşleşirse üyeyi
        //         döndür. Bulunamazsa null döndür.
        return null; // TODO: bu satırı güncelle
    }

    /** Bir üyenin sistemde kayıtlı olup olmadığını döndürür. */
    public boolean contains(Member member) {
        // TODO 7: members.contains(member) döndür.
        return false; // TODO: bu satırı güncelle
    }
}

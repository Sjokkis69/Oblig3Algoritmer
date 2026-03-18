import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MengdeTest {

    private MengdeADT<Object> getTabell() {
        return new TabellMengde<>();
    }

    private MengdeADT<Object> getLenket() {
        return new LenketMengde<>();
    }

    // 🔹 Felles testmetode
    private void kjorTester(MengdeADT<Object> m) {

        // leggTil + inneholder
        m.leggTil(1);
        m.leggTil(2);
        m.leggTil(3);
        m.leggTil(3); // duplikat

        assertEquals(3, m.antallElementer());
        assertTrue(m.inneholder(1));
        assertFalse(m.inneholder(99));

        // fjern
        assertEquals(2, m.fjern(2));
        assertFalse(m.inneholder(2));
        assertEquals(2, m.antallElementer());

        // delmengde
        MengdeADT<Object> m2 = new TabellMengde<>();
        m2.leggTil(1);
        m2.leggTil(3);
        m2.leggTil(4);

        assertTrue(m.erDelmengdeAv(m2));

        // lik
        MengdeADT<Object> m3 = new TabellMengde<>();
        m3.leggTil(1);
        m3.leggTil(3);

        assertTrue(m.erLik(m3));

        // disjunkt
        MengdeADT<Object> m4 = new TabellMengde<>();
        m4.leggTil(10);
        m4.leggTil(20);

        assertTrue(m.erDisjunkt(m4));

        // snitt
        MengdeADT<Object> snitt = m.snitt(m2);
        assertTrue(snitt.inneholder(1));
        assertTrue(snitt.inneholder(3));

        // union
        MengdeADT<Object> union = m.union(m2);
        assertTrue(union.inneholder(4));
        assertTrue(union.inneholder(1));

        // minus
        MengdeADT<Object> minus = m.minus(m2);
        assertFalse(minus.inneholder(1));
        assertFalse(minus.inneholder(3));

        // tilTabell
        Object[] arr = m.tilTabell();
        assertEquals(m.antallElementer(), arr.length);
    }

    // 🔹 Test TabellMengde
    @Test
    public void testTabellMengde() {
        kjorTester(getTabell());
    }

    // 🔹 Test LenketMengde
    @Test
    public void testLenketMengde() {
        kjorTester(getLenket());
    }
}
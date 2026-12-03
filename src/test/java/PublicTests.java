import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;

public class PublicTests {

    @Test
    public void testCasosPV() {
        PVTree pv = new PVTree();
        //caso 1
        assertEquals(1, pv.check(50));

        pv.add(50, false);
        // caso 2
        assertEquals(2, pv.check(25));
        pv.add(25, true);
        pv.add(75, true);

        // caso 3
        assertEquals(3, pv.check(25));

        pv = new PVTree();
        pv.add(50, false);
        pv.add(25, false);
        pv.add(75, false);
        pv.add(12, true);
        // caso 4.1
        assertEquals(4, pv.check(15));

        pv.add(90, true);
        // caso 4.2
        assertEquals(4, pv.check(80));

        // caso 5
        assertEquals(5, pv.check(200));
        assertEquals(5, pv.check(3));
    }

}

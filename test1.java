import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class test1 {
    @Test
    void testmultiply() {

        Multi mult =new Multi();
        assertEquals(15,mult.multiply(3,5));
    }
    @Test
    void testaddmulti(){
        Multi multi =new Multi();
        assertEquals(12,multi.addmulti(2,6));
    }
    @Test
    void testdelmulti(){
        Multi multi =new Multi();
        assertEquals(20,multi.delmulti(5,4));
    }
    @Test
    void testlogmulti(){
        Multi multi =new Multi();
        assertEquals(36,multi.logmulti(6,6));
    }
    @Test
    void testbigdecimalmulti(){
        Multi multi =new Multi();
        assertEquals(32,multi.bigdicemalmulti(8,4));
    }
}

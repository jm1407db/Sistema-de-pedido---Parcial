import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertThrows;

import org.junit.Test;
public class OrderTest {   //Casos correctos
    StandardOrder standardOrder= new StandardOrder("julian",100);
    ExpressOrder expressOrder = new ExpressOrder("pepe", 100, 100);
    @Test
    public void testConstructorExpressOrderCorrect(){
        assertNotNull(expressOrder);
        assertEquals(100, expressOrder.getAmount(),0.01);
        assertEquals("pepe", expressOrder.getCustomer());
    }
    @Test
    public void testCosntructorStandarOrderCorrect() {
        assertNotNull(standardOrder);
        assertEquals(100, standardOrder.getAmount(),0.01);
        assertEquals("pepe", standardOrder.getCustomer());
    }
    @Test
    public void testCalculateTotalExpressOrder(){
        assertEquals(205, expressOrder.calculateTotal(),0.01);
    }
    @Test
    public void testCalculateTotalStandarOrder(){
        assertEquals(105, standardOrder.calculateTotal(),0.01);
    }
    @Test
    public void testSameDataStandarOrder(){
        StandardOrder standardOrder= new StandardOrder("julian",100);
        StandardOrder standardOrder2= new StandardOrder("julian",100);
        assertEquals(standardOrder.calculateTotal(), standardOrder2.calculateTotal(),0.01);
    }
    //Casos incorrectos
    @Test
    public void testConstructorExpressOrderInvalidExpressFee() {
        Exception exception= assertThrows(IllegalArgumentException.class, ()->{
            ExpressOrder expressOrder = new ExpressOrder("pepe", 100, -100);
        });
    }
    @Test
    public void testConstructorExpressOrderNegativeAmount(){
        Exception exception= assertThrows(IllegalArgumentException.class, ()->{
            ExpressOrder expressOrder = new ExpressOrder("pepe", -100, 100);
        });
    }
    @Test
    public void testConstructorStandardOrderNegativeAmount(){
        Exception exception= assertThrows(IllegalArgumentException.class, ()->{
            StandardOrder standardOrder = new StandardOrder("pepe", -100);
        });
    }
}

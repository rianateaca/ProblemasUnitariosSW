package problema3_5_8;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


import java.math.BigDecimal;
import java.util.Map;


public class ReceiptTest {

    private Receipt receipt;

    @BeforeEach
    void setUp(){
        receipt = new Receipt();
    }

    @Test
    void initialState(){                                            // para el estado inicial, el recibo debe estar abierto.
        assertFalse(receipt.isClosed());
    }

    @Test
    void addOneLineToReceipt() throws IsClosedException {           // añadir una línea al recibo
        receipt.addLine(BigDecimal.valueOf(2.50),5);
        Map<BigDecimal, Integer> lines = receipt.getLines();
        int nrOfUnits = lines.get(BigDecimal.valueOf(2.50));
        assertEquals(5,nrOfUnits);
    }

    @Test
    void addTwoLinesWithSamePrice() throws IsClosedException{       // añadir varias lineas con el mismo precio
        receipt.addLine(BigDecimal.valueOf(2.50),5);
        receipt.addLine(BigDecimal.valueOf(2.50),3);
        Map<BigDecimal, Integer> lines = receipt.getLines();
        int nrOfUnits = lines.get(BigDecimal.valueOf(2.50));
        assertEquals(8,nrOfUnits);
    }

    @Test
    void addTwoLinesWithDifferentPrice() throws IsClosedException{
        receipt.addLine(BigDecimal.valueOf(2.50),5);
        receipt.addLine(BigDecimal.valueOf(3.90),3);
        Map<BigDecimal, Integer> lines = receipt.getLines();
        int nrOfUnits2_5 = lines.get(BigDecimal.valueOf(2.50));
        int nrOfUnits3_9 = lines.get(BigDecimal.valueOf(3.90));
        assertEquals(5,nrOfUnits2_5);
        assertEquals(3,nrOfUnits3_9);
    }

    @Test
    void addProductAfterReceiptIsClosed() throws IsClosedException{
        receipt.addLine(BigDecimal.valueOf(2.50),5);
        receipt.addTaxes(BigDecimal.valueOf(21));
        assertThrows(IsClosedException.class, () -> {
            receipt.addLine(BigDecimal.valueOf(4.40),7);
        });
    }

    @Test
    void addTaxesToReceipt() throws IsClosedException{
        receipt.addLine(BigDecimal.valueOf(3),3);
        receipt.addTaxes(BigDecimal.valueOf(21));
        assertEquals(BigDecimal.valueOf(10.89),receipt.getTotal());
        assertTrue(receipt.isClosed());
    }

    @Test
    void addTaxesToEmptyReceipt() throws IsClosedException{
        receipt.addTaxes(BigDecimal.valueOf(21));
        assertEquals(0, receipt.getTotal().compareTo(BigDecimal.ZERO));
    }

    @Test
    void addTaxesToAClosedReceipt() throws IsClosedException{
        receipt.addLine(BigDecimal.valueOf(3),3);
        receipt.addTaxes(BigDecimal.valueOf(21));
        assertThrows(IsClosedException.class, () -> {                     // Conseguir la definición de una palabra que no está en el diccionario
            receipt.addTaxes(BigDecimal.valueOf(5));
        });
    }

    @Test
    void getTotalWithoutTaxes() throws IsClosedException {
        receipt.addLine(BigDecimal.valueOf(3),3);
        receipt.addLine(BigDecimal.valueOf(3),3);
        assertEquals(BigDecimal.valueOf(18), receipt.getTotal());
    }

    @Test
    void getTotalWithTaxes() throws IsClosedException {
        receipt.addLine(BigDecimal.valueOf(3),3);
        receipt.addLine(BigDecimal.valueOf(3),3);
        receipt.addTaxes(BigDecimal.valueOf(21));
        assertEquals(BigDecimal.valueOf(21.78), receipt.getTotal());
    }

    @Test
    void getTotalEmptyReceipt() {
        assertEquals(0,receipt.getTotal().compareTo(BigDecimal.ZERO));
    }

    @Test
    void getTotalWhenTaxesAreZero() throws IsClosedException{
        receipt.addLine(BigDecimal.valueOf(3),3);
        receipt.addTaxes(BigDecimal.ZERO);
        assertEquals(0,receipt.getTotal().compareTo(BigDecimal.valueOf(9)));
    }
}

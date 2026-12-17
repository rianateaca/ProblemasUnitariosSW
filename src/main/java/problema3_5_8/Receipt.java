package problema3_5_8;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;

public class Receipt {

    private Map<BigDecimal, Integer> lines;
    private boolean isClosed;
    private BigDecimal totalPrice = BigDecimal.ZERO;
    private int totalUnits = 0;

    public Receipt(){
        lines = new HashMap<>();
        isClosed = false;
    }

    public void addLine(BigDecimal pricePerUnit, int numUnits)  throws IsClosedException{
        if (!isClosed){
            BigDecimal price = pricePerUnit.setScale(2, RoundingMode.HALF_UP);     // para que no haya disctinción entre 2,5 y 2,50
            if(lines.containsKey(price)){                                                   // si ya existe algún producto con el mismo precio, sumar las unidades.
                lines.put(price,lines.get(price) + numUnits);
            } else {
                lines.put(price,numUnits);
            }
            totalUnits += numUnits;
            BigDecimal priceLine = pricePerUnit.multiply(BigDecimal.valueOf(numUnits));
            totalPrice = totalPrice.add(priceLine);
        } else {
            throw new IsClosedException("El recibo está cerrado, no puede añadir nuevas líneas.");
        }
    }

    public void addTaxes(BigDecimal percent)  throws IsClosedException{
        if (!isClosed){
            BigDecimal porcentaje = percent.movePointLeft(2);                   // percent = 21 --> 0.21
            BigDecimal taxImport = totalPrice.multiply(porcentaje);
            totalPrice = totalPrice.add(taxImport);
            isClosed = true;
        } else {
            throw new IsClosedException("El recibo está cerrado, no puede añadir impuestos.");
        }
    }

    public BigDecimal getTotal(){
        return totalPrice.setScale(2, RoundingMode.HALF_UP);
    }
}

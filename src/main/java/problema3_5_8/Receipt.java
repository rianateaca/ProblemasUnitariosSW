package problema3_5_8;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class Receipt {

    private final Map<BigDecimal, Integer> lines;
    private boolean isClosed;
    private BigDecimal totalPrice = BigDecimal.ZERO;
    private int totalUnits = 0;

    public Receipt(){
        lines = new TreeMap<>();
        isClosed = false;
    }

    public Map<BigDecimal, Integer> getLines() {
        return lines;
    }

    public boolean isClosed() {
        return isClosed;
    }

    public void addLine(BigDecimal pricePerUnit, int numUnits)  throws IsClosedException{
        if (!isClosed){
            if(lines.containsKey(pricePerUnit)){                                                   // si ya existe algún producto con el mismo precio, sumar las unidades.
                lines.put(pricePerUnit,lines.get(pricePerUnit) + numUnits);
            } else {
                lines.put(pricePerUnit,numUnits);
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
        return totalPrice;
    }
}

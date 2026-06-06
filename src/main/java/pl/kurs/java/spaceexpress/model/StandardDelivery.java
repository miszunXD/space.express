package pl.kurs.java.spaceexpress.model;

import java.math.BigDecimal;

public record StandardDelivery(BigDecimal baseCost, String destination, boolean isInterplanetary)
        implements DeliveryMethod{
    @Override
    public BigDecimal getBaseCost() {
        return baseCost;
    }

    @Override
    public String getDestination() {
        return destination;
    }
}

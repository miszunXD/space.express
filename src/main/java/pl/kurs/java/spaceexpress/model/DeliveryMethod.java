package pl.kurs.java.spaceexpress.model;

import java.math.BigDecimal;

public sealed interface DeliveryMethod permits StandardDelivery, ExpressDelivery {
    BigDecimal getBaseCost();
    String getDestination();
}

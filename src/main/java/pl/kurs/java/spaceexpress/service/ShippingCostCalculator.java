package pl.kurs.java.spaceexpress.service;

import pl.kurs.java.spaceexpress.model.DeliveryMethod;
import pl.kurs.java.spaceexpress.model.ExpressDelivery;
import pl.kurs.java.spaceexpress.model.SpaceCourier;
import pl.kurs.java.spaceexpress.model.StandardDelivery;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class ShippingCostCalculator {
    private final BigDecimal interplanetaryFee = new BigDecimal("250.00");
    private final BigDecimal vatMultiplier = new BigDecimal("1.23");

    public BigDecimal totalPrice(DeliveryMethod method) {
        BigDecimal result = switch (method) {
            case StandardDelivery standard -> {
                if (standard.isInterplanetary()) {
                    yield standard.baseCost().add(interplanetaryFee);
                }
                yield standard.baseCost();
            }
            case ExpressDelivery express -> {
                BigDecimal netto = express.baseCost().add(express.priorityFee());
                yield netto.multiply(vatMultiplier);
            }
        };
        return result.setScale(2, RoundingMode.HALF_UP);
    }

    public void printSummary(SpaceCourier courier, DeliveryMethod method) {
        String summary = """
                ===ZLECENIE SPACE EXPRESS===
                Kurier:
                    Imię i nazwisko: %s %s
                    Rating: %d
                    ID: %s
                
                Zlecenie:
                    Typ zlecenia: %s
                    Adres dostawy: %s
                    Koszt podstawowy: %s zł
                    Łączna kwota: %s zł
                """.formatted(courier.getFirstName(),
                courier.getLastName(),
                courier.getRating(),
                courier.getEmployeeId(),
                method.getClass().getSimpleName(),
                method.getDestination(),
                method.getBaseCost(),
                totalPrice(method)
        );
        System.out.println(summary);
    }
}

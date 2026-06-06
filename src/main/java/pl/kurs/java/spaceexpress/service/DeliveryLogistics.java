package pl.kurs.java.spaceexpress.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import pl.kurs.java.spaceexpress.model.DeliveryMethod;
import pl.kurs.java.spaceexpress.model.SpaceCourier;
import java.util.Optional;

@RequiredArgsConstructor
@Slf4j
public class DeliveryLogistics {
    private final String authorizationService;

    public void assignMission(SpaceCourier courier, DeliveryMethod method) {
        Optional<SpaceCourier> optCourier = Optional.ofNullable(courier)
                .filter(SpaceCourier::isActive)
                .filter(c -> c.getRating() != null && c.getRating() >= 4);

        SpaceCourier reserveCourier = optCourier.orElseGet(() -> {
            log.warn("Kurier nie spełnia wymagań - pobieram z listy rezerwowej");
            return SpaceCourier.builder()
                    .firstName("Wiesław")
                    .lastName("Parzyszew")
                    .rating(5)
                    .employeeId("10")
                    .active(true)
                    .build();
        });

        optCourier.ifPresentOrElse(c -> {
            StringBuilder sb = new StringBuilder();
            sb.append(c.getEmployeeId())
                    .append(new StringBuilder(method.getDestination()).reverse())
                    .append((int)(Math.random() * 1000));
            String deliveryNumber = sb.toString();
            log.info("Numer przesyłki: {}", deliveryNumber);

            sb.setLength(0);
            log.info("Misja przydzielona poprawnie");
        },
                () -> log.error("Brak dostępnego kuriera")
        );
    }
}

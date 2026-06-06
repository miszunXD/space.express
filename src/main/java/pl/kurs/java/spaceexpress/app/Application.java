package pl.kurs.java.spaceexpress.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import pl.kurs.java.spaceexpress.model.DeliveryMethod;
import pl.kurs.java.spaceexpress.model.ExpressDelivery;
import pl.kurs.java.spaceexpress.model.SpaceCourier;
import pl.kurs.java.spaceexpress.model.StandardDelivery;
import pl.kurs.java.spaceexpress.service.DeliveryLogistics;
import pl.kurs.java.spaceexpress.service.ShippingCostCalculator;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);

		SpaceCourier courier1 = SpaceCourier.builder()
				.firstName("Karolina")
				.lastName("Kratownica")
				.rating(3)
				.employeeId("BOT-001")
				.active(true)
				.build();
		SpaceCourier courier2 = SpaceCourier.builder()
				.firstName("Filip")
				.lastName("Dachówka")
				.rating(5)
				.employeeId("BOT-002")
				.active(true)
				.build();
		SpaceCourier courier3 = SpaceCourier.builder()
				.firstName("Florian")
				.lastName("Saszeta")
				.rating(4)
				.employeeId("BOT-003")
				.active(true)
				.build();
		List<SpaceCourier> couriers = new ArrayList<>(List.of(courier1, courier2, courier3));

		StandardDelivery standard = new StandardDelivery(new BigDecimal("1000.00"),
				"Choroszcz", true);
		ExpressDelivery express = new ExpressDelivery(new BigDecimal("2500.00"),
				"Javin 4", false, new BigDecimal("100"));

		ShippingCostCalculator calc = new ShippingCostCalculator();
		BigDecimal standardCost = calc.totalPrice(standard);
		BigDecimal expressCost = calc.totalPrice(express);

		System.out.println("Przykładowanie zlecenia: ");
		calc.printSummary(courier1, standard);
		calc.printSummary(courier2, express);


		System.out.println("Sortowanie po ratingu: ");
		Collections.sort(couriers);
		couriers.forEach(System.out::println);

		System.out.println("Sortowanie po nazwisku: ");
		couriers.sort(SpaceCourier.byLastNameThenFirst());
		couriers.forEach(System.out::println);

		System.out.println("Przypisywanie misji: ");
		DeliveryLogistics deliveryLogistics =
				new DeliveryLogistics("AUTHORIZATION-SERVICE");

		deliveryLogistics.assignMission(courier1, express); // nie spelnia ratingu
		deliveryLogistics.assignMission(courier2, standard);
	}
}

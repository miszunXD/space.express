package pl.kurs.java.spaceexpress.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.Comparator;

@Data
@AllArgsConstructor
@Builder
public class SpaceCourier implements Comparable<SpaceCourier>{
    private String firstName;
    private String lastName;
    private Integer rating;
    private String employeeId;
    @Builder.Default
    private boolean active= true;

    @Override
    public int compareTo(SpaceCourier other) {
        return other.rating.compareTo(this.rating);
    }

    public static final Comparator<SpaceCourier> byLastNameThenFirst() {
        return Comparator.comparing(
                SpaceCourier::getLastName,
                Comparator.nullsLast(String::compareToIgnoreCase)
        )
                .thenComparing(
                        SpaceCourier::getFirstName,
                        Comparator.nullsLast(String::compareToIgnoreCase)
                );
    }
}
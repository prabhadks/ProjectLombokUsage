package models;

import lombok.*;

@Data
@ToString(exclude = "employeeId")
@EqualsAndHashCode(exclude = "employeeId")
public class Employee {

    private long employeeId;
    @NonNull
    private String firstName;
    @NonNull
    private String lastName;
    @NonNull
    private String dateOfBirth;
}

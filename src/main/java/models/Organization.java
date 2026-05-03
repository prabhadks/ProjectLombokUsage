package models;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

@Getter
@Builder(toBuilder = true)
@ToString
public class Organization {

    private String organizationName;
    private String organizationLocation;
    private String organizationDomain;
}

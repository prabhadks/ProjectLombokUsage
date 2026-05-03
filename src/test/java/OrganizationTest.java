import models.Organization;
import org.junit.Test;

public class OrganizationTest {

    @Test
    public void addOrganization() {
        Organization organization = Organization.builder()
                .organizationDomain("healthcare")
                .organizationName("ABCD")
                .organizationLocation("Hyderabad")
                .build();

        System.out.printf(
                "Domain: %s, Name: %s, Location: %s%n",
                organization.getOrganizationDomain(),
                organization.getOrganizationName(),
                organization.getOrganizationLocation()
        );

        Organization organization1 = organization.toBuilder().organizationDomain("eCommerce").build();

        System.out.println(organization1);
    }
}

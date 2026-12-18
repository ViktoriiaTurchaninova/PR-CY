package user;

import utils.PropertyReader;

public class UserFactory {
    public static User withFreePermission() {
        return new User(
                PropertyReader.getProperty("pr-cy.freeUser"),
                PropertyReader.getProperty("pr-cy.freeUserPassword")
        );
    }

    public static User withStarterPermission() {
        return new User(
                PropertyReader.getProperty("pr-cy.starterUser"),
                PropertyReader.getProperty("pr-cy.starterUserPassword")
        );
    }
}

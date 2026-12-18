package enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum ButtonNaming {
    LOGIN_WITH_PASSWORD("Вход по паролю"),
    LOGIN("Вход");

    private final String displayName;
}

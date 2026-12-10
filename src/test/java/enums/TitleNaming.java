package enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum TitleNaming {
    PDF_REPORTS_BRANDING("Отчёты PDF и брендирование");

    private final String displayName;
}

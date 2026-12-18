package enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum Colors {
    APPLE_GREEN("rgba(138, 189, 60, 1)", "rgb(138, 189, 60)"),
    IVORY("rgba(255, 253, 240, 1)", "rgb(255, 253, 240)"),
    LEMON_CHIFFON("rgba(255, 245, 199, 1)","rgb(255, 245, 199)"),
    SOFT_GREY_WHITE("rgba(248, 249, 250, 1)","rgb(248, 249, 250)"),
    VIVID_ORANGE("rgba(245, 166, 35, 1)", "rgb(245, 166, 35)"),
    OFF_BLACK("rgba(0, 0, 0, 0.88)", "0, 0, 0");

    private final String rgba;
    private final String rgb;
}

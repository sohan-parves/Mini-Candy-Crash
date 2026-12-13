package UI;

import javax.swing.BorderFactory;
import javax.swing.border.Border;
import java.awt.Color;
import java.awt.Font;

public final class Theme {

    public static final Color[] COLORS = {
            new Color(0xE53935),
            new Color(0x1E88E5),
            new Color(0x43A047),
            new Color(0xFDD835),
            new Color(0x8E24AA),
            new Color(0xFB8C00)
    };

    public static final Color BOARD_BACKGROUND = new Color(0x222222);

    public static final Border NORMAL_BORDER =
            BorderFactory.createLineBorder(new Color(0x007887), 1);

    public static final Border SELECTED_BORDER =
            BorderFactory.createLineBorder(Color.BLACK, 4);

    public static final Font SCORE_FONT = new Font("SansSerif", Font.BOLD, 20);

    private Theme() {
    }
}

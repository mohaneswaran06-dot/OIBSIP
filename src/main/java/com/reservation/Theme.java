
package com.reservation;

import java.awt.Color;

import javax.swing.UIManager;

public class Theme {

    public static final Color NAVY =
        new Color(16, 27, 54);

    public static final Color GOLD =
        new Color(212, 175, 55);

    public static final Color PURPLE =
        new Color(84, 43, 112);

    public static final Color EMERALD =
        new Color(8, 126, 131);

    public static final Color IVORY =
        new Color(242, 235, 221);

    public static void apply() {
        try {
            UIManager.setLookAndFeel(
                UIManager.getSystemLookAndFeelClassName()
            );
        } catch (Exception e) {
            System.out.println("Theme loading error: " + e.getMessage());
        }
    }
}


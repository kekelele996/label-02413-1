package com.it;

import javax.swing.*;
import java.awt.*;

public class AutoLogin {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BankSavingsSystem system = new BankSavingsSystem();
            system.setVisible(true);
            
            // 延迟2秒后自动登录
            Timer timer = new Timer(2000, e -> {
                system.showMainPanel("admin");
            });
            timer.setRepeats(false);
            timer.start();
        });
    }
}

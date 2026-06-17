package com.it;

import javax.swing.*;
import java.awt.*;
import java.util.logging.Logger;
import java.util.logging.Level;
import java.util.logging.FileHandler;
import java.util.logging.SimpleFormatter;

/**
 * 银行储蓄系统主类
 * 现代化UI设计，参考 Material Design 和 Ant Design
 */
public class BankSavingsSystem extends JFrame {
    private static final Logger LOGGER = Logger.getLogger(BankSavingsSystem.class.getName());
    
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private AccountManager accountManager;
    private String currentTeller;
    
    public BankSavingsSystem() {
        initLogger();
        accountManager = new AccountManager();
        initUI();
        LOGGER.info("银行储蓄系统启动成功");
    }
    
    private void initLogger() {
        try {
            FileHandler fileHandler = new FileHandler("bank_system.log", true);
            fileHandler.setFormatter(new SimpleFormatter());
            LOGGER.addHandler(fileHandler);
            LOGGER.setLevel(Level.ALL);
        } catch (Exception e) {
            System.err.println("日志初始化失败: " + e.getMessage());
        }
    }
    
    private void initUI() {
        setTitle("银行储蓄管理系统");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1280, 800);
        setMinimumSize(new Dimension(1100, 700));
        setLocationRelativeTo(null);
        
        // 设置背景色
        getContentPane().setBackground(UIComponents.BG_PAGE);
        
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        mainPanel.setBackground(UIComponents.BG_PAGE);
        
        // 添加登录面板
        mainPanel.add(new LoginPanel(this), "login");
        // 添加主操作面板
        mainPanel.add(new MainOperationPanel(this), "main");
        
        add(mainPanel);
        cardLayout.show(mainPanel, "login");
    }
    
    public void showMainPanel(String tellerName) {
        this.currentTeller = tellerName;
        cardLayout.show(mainPanel, "main");
        LOGGER.info("柜员 " + tellerName + " 登录成功");
    }
    
    public void showLoginPanel() {
        cardLayout.show(mainPanel, "login");
        LOGGER.info("柜员 " + currentTeller + " 已登出");
        this.currentTeller = null;
    }
    
    public AccountManager getAccountManager() {
        return accountManager;
    }
    
    public String getCurrentTeller() {
        return currentTeller;
    }
    
    public static void main(String[] args) {
        // 设置系统外观
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            
            // 设置全局字体
            UIManager.put("Label.font", UIComponents.FONT_BODY);
            UIManager.put("Button.font", UIComponents.FONT_BODY_BOLD);
            UIManager.put("TextField.font", UIComponents.FONT_BODY);
            UIManager.put("TextArea.font", UIComponents.FONT_BODY);
            UIManager.put("ComboBox.font", UIComponents.FONT_BODY);
            UIManager.put("Table.font", UIComponents.FONT_BODY);
            UIManager.put("TableHeader.font", UIComponents.FONT_BODY);
            
            // 抗锯齿
            System.setProperty("awt.useSystemAAFontSettings", "on");
            System.setProperty("swing.aatext", "true");
            
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "设置系统外观失败", e);
        }
        
        SwingUtilities.invokeLater(() -> {
            BankSavingsSystem system = new BankSavingsSystem();
            system.setVisible(true);
        });
    }
}

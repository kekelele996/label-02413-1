package com.it;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.logging.Logger;

/**
 * 登录面板
 */
public class LoginPanel extends JPanel {
    private static final Logger LOGGER = Logger.getLogger(LoginPanel.class.getName());
    
    private static final String TELLER_ID = "admin";
    private static final String TELLER_PASSWORD = "admin123";
    
    private BankSavingsSystem parent;
    private JTextField tellerIdField;
    private JPasswordField passwordField;
    private JLabel errorLabel;
    
    public LoginPanel(BankSavingsSystem parent) {
        this.parent = parent;
        initUI();
    }
    
    private void initUI() {
        setLayout(new GridBagLayout());
        
        // 渐变背景
        JPanel bgPanel = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(230, 240, 250),
                    getWidth(), getHeight(), new Color(200, 220, 245)
                );
                g2.setPaint(gradient);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        bgPanel.setPreferredSize(new Dimension(1280, 800));
        
        // 登录卡片 - 带阴影效果
        JPanel loginCard = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // 绘制多层阴影
                for (int i = 8; i > 0; i--) {
                    g2.setColor(new Color(0, 0, 0, 2 * i));
                    g2.fillRoundRect(i, i + 3, getWidth() - i * 2, getHeight() - i * 2, 16, 16);
                }
                
                // 绘制卡片背景
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0, 0, getWidth() - 8, getHeight() - 8, 16, 16);
                
                g2.dispose();
            }
        };
        loginCard.setOpaque(false);
        loginCard.setBorder(BorderFactory.createEmptyBorder(40, 50, 48, 58));
        loginCard.setLayout(new BoxLayout(loginCard, BoxLayout.Y_AXIS));
        loginCard.setPreferredSize(new Dimension(400, 460));
        
        // Logo - 人民币符号
        JPanel logoPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                int size = 56;
                int x = (getWidth() - size) / 2;
                int y = 0;
                
                // 绘制圆形背景
                GradientPaint gradient = new GradientPaint(
                    x, y, UIComponents.PRIMARY,
                    x + size, y + size, UIComponents.PRIMARY_DARK
                );
                g2.setPaint(gradient);
                g2.fillOval(x, y, size, size);
                
                // 绘制图标
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Arial", Font.BOLD, 28));
                FontMetrics fm = g2.getFontMetrics();
                String icon = "¥";
                int textX = x + (size - fm.stringWidth(icon)) / 2;
                int textY = y + (size + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(icon, textX, textY);
                
                g2.dispose();
            }
            
            @Override
            public Dimension getPreferredSize() {
                return new Dimension(300, 56);
            }
        };
        logoPanel.setOpaque(false);
        logoPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginCard.add(logoPanel);
        loginCard.add(Box.createVerticalStrut(16));
        
        // 标题
        JLabel titleLabel = new JLabel("银行储蓄管理系统");
        titleLabel.setFont(new Font("Microsoft YaHei", Font.BOLD, 22));
        titleLabel.setForeground(UIComponents.TEXT_TITLE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginCard.add(titleLabel);
        loginCard.add(Box.createVerticalStrut(6));
        
        JLabel subtitleLabel = new JLabel("Bank Savings Management System");
        subtitleLabel.setFont(UIComponents.FONT_SMALL);
        subtitleLabel.setForeground(UIComponents.TEXT_SECONDARY);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginCard.add(subtitleLabel);
        loginCard.add(Box.createVerticalStrut(32));
        
        // 柜员编号
        JLabel tellerLabel = new JLabel("柜员编号");
        tellerLabel.setFont(UIComponents.FONT_BODY);
        tellerLabel.setForeground(UIComponents.TEXT_PRIMARY);
        tellerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginCard.add(tellerLabel);
        loginCard.add(Box.createVerticalStrut(8));
        
        tellerIdField = UIComponents.createIconTextField("请输入柜员编号", "👤");
        tellerIdField.setMaximumSize(new Dimension(280, UIComponents.INPUT_HEIGHT));
        tellerIdField.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginCard.add(tellerIdField);
        loginCard.add(Box.createVerticalStrut(18));
        
        // 密码
        JLabel passwordLabel = new JLabel("密码");
        passwordLabel.setFont(UIComponents.FONT_BODY);
        passwordLabel.setForeground(UIComponents.TEXT_PRIMARY);
        passwordLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginCard.add(passwordLabel);
        loginCard.add(Box.createVerticalStrut(8));
        
        passwordField = UIComponents.createIconPasswordField("请输入密码");
        passwordField.setMaximumSize(new Dimension(280, UIComponents.INPUT_HEIGHT));
        passwordField.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginCard.add(passwordField);
        loginCard.add(Box.createVerticalStrut(10));
        
        // 错误提示
        errorLabel = new JLabel(" ");
        errorLabel.setFont(UIComponents.FONT_SMALL);
        errorLabel.setForeground(UIComponents.ERROR);
        errorLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginCard.add(errorLabel);
        loginCard.add(Box.createVerticalStrut(16));
        
        // 登录按钮
        JButton loginButton = UIComponents.createPrimaryButton("登录", 280);
        loginButton.setMaximumSize(new Dimension(280, UIComponents.BUTTON_HEIGHT));
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginButton.addActionListener(e -> doLogin());
        loginCard.add(loginButton);
        
        // 回车登录
        KeyAdapter enterKeyListener = new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    if (e.getSource() == tellerIdField) {
                        passwordField.requestFocus();
                    } else {
                        doLogin();
                    }
                }
            }
        };
        tellerIdField.addKeyListener(enterKeyListener);
        passwordField.addKeyListener(enterKeyListener);
        
        bgPanel.add(loginCard);
        
        setLayout(new BorderLayout());
        add(bgPanel, BorderLayout.CENTER);
    }
    
    private void doLogin() {
        String tellerId = tellerIdField.getText().trim();
        String password = new String(passwordField.getPassword());
        
        if (tellerId.isEmpty()) {
            showError("请输入柜员编号");
            tellerIdField.requestFocus();
            return;
        }
        
        if (password.isEmpty()) {
            showError("请输入密码");
            passwordField.requestFocus();
            return;
        }
        
        if (TELLER_ID.equals(tellerId) && TELLER_PASSWORD.equals(password)) {
            errorLabel.setText(" ");
            parent.showMainPanel(tellerId);
            passwordField.setText("");
            UIComponents.Toast.success(this, "登录成功，欢迎回来！");
        } else {
            showError("柜员编号或密码错误");
            LOGGER.warning("登录失败: " + tellerId);
        }
    }
    
    private void showError(String message) {
        errorLabel.setText(message);
    }
}

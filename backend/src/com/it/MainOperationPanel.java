package com.it;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;

/**
 * 主操作面板
 */
public class MainOperationPanel extends JPanel {
    private BankSavingsSystem parent;
    private CardLayout contentCardLayout;
    private JPanel contentPanel;
    private JButton[] navButtons;
    private int selectedIndex = 0;
    
    private static final String[] NAV_NAMES = {"开户", "存款", "取款", "查询", "计息", "销户"};
    
    public MainOperationPanel(BankSavingsSystem parent) {
        this.parent = parent;
        initUI();
    }
    
    private void initUI() {
        setLayout(new BorderLayout());
        setBackground(UIComponents.BG_PAGE);
        
        add(createTopBar(), BorderLayout.NORTH);
        add(createSideNav(), BorderLayout.WEST);
        add(createContentArea(), BorderLayout.CENTER);
    }
    
    private JPanel createTopBar() {
        JPanel topBar = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // 渐变背景
                GradientPaint gradient = new GradientPaint(
                    0, 0, UIComponents.PRIMARY,
                    getWidth(), 0, UIComponents.PRIMARY_DARK
                );
                g2.setPaint(gradient);
                g2.fillRect(0, 0, getWidth(), getHeight());
                
                // 底部阴影线
                g2.setColor(new Color(0, 0, 0, 30));
                g2.fillRect(0, getHeight() - 2, getWidth(), 2);
                
                g2.dispose();
            }
        };
        topBar.setPreferredSize(new Dimension(0, 56));
        topBar.setBorder(new EmptyBorder(0, 20, 0, 20));
        
        // 左侧标题
        JPanel leftPanel = new JPanel(new GridBagLayout());
        leftPanel.setOpaque(false);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(0, 0, 0, 10);
        
        JLabel logoLabel = new JLabel("$");
        logoLabel.setFont(new Font("Arial", Font.BOLD, 24));
        logoLabel.setForeground(Color.WHITE);
        leftPanel.add(logoLabel, gbc);
        
        JLabel titleLabel = new JLabel("银行储蓄管理系统");
        titleLabel.setFont(new Font("Microsoft YaHei", Font.BOLD, 17));
        titleLabel.setForeground(Color.WHITE);
        leftPanel.add(titleLabel, gbc);
        
        // 右侧用户信息
        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setOpaque(false);
        
        gbc.insets = new Insets(0, 10, 0, 0);
        
        String tellerName = parent.getCurrentTeller() != null ? parent.getCurrentTeller() : "admin";
        JLabel userLabel = new JLabel("柜员: " + tellerName);
        userLabel.setFont(UIComponents.FONT_BODY);
        userLabel.setForeground(new Color(255, 255, 255, 220));
        rightPanel.add(userLabel, gbc);
        
        JButton logoutButton = new JButton("退出") {
            private boolean isHovered = false;
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(isHovered ? new Color(255, 255, 255, 50) : new Color(255, 255, 255, 30));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 6, 6);
                g2.setColor(Color.WHITE);
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(getText(), (getWidth() - fm.stringWidth(getText())) / 2, 
                    (getHeight() + fm.getAscent() - fm.getDescent()) / 2);
                g2.dispose();
            }
            {
                setContentAreaFilled(false);
                setBorderPainted(false);
                addMouseListener(new MouseAdapter() {
                    public void mouseEntered(MouseEvent e) { isHovered = true; repaint(); }
                    public void mouseExited(MouseEvent e) { isHovered = false; repaint(); }
                });
            }
        };
        logoutButton.setFont(UIComponents.FONT_SMALL);
        logoutButton.setPreferredSize(new Dimension(56, 30));
        logoutButton.setFocusPainted(false);
        logoutButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logoutButton.addActionListener(e -> {
            if (UIComponents.ConfirmDialog.show(this, "退出登录", "确定要退出登录吗？")) {
                parent.showLoginPanel();
            }
        });
        rightPanel.add(logoutButton, gbc);
        
        topBar.add(leftPanel, BorderLayout.WEST);
        topBar.add(rightPanel, BorderLayout.EAST);
        
        return topBar;
    }
    
    private JPanel createSideNav() {
        JPanel sideNav = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(Color.WHITE);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.setColor(new Color(0, 0, 0, 15));
                g2.fillRect(getWidth() - 1, 0, 1, getHeight());
                g2.dispose();
            }
        };
        sideNav.setLayout(new BorderLayout());
        sideNav.setPreferredSize(new Dimension(120, 0));
        
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setOpaque(false);
        menuPanel.setBorder(new EmptyBorder(12, 0, 12, 0));
        
        navButtons = new JButton[NAV_NAMES.length];
        
        for (int i = 0; i < NAV_NAMES.length; i++) {
            final int index = i;
            JButton btn = new JButton(NAV_NAMES[i]) {
                private boolean isHovered = false;
                
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                    
                    boolean isSelected = (index == selectedIndex);
                    
                    // 背景
                    if (isSelected) {
                        g2.setColor(UIComponents.PRIMARY_BG);
                        g2.fillRoundRect(6, 2, getWidth() - 12, getHeight() - 4, 6, 6);
                        // 左侧指示条
                        g2.setColor(UIComponents.PRIMARY);
                        g2.fillRoundRect(0, 6, 3, getHeight() - 12, 2, 2);
                    } else if (isHovered) {
                        g2.setColor(new Color(245, 247, 250));
                        g2.fillRoundRect(6, 2, getWidth() - 12, getHeight() - 4, 6, 6);
                    }
                    
                    // 文字
                    g2.setFont(isSelected ? UIComponents.FONT_BODY_BOLD : UIComponents.FONT_BODY);
                    g2.setColor(isSelected ? UIComponents.PRIMARY : UIComponents.TEXT_PRIMARY);
                    FontMetrics fm = g2.getFontMetrics();
                    int textX = (getWidth() - fm.stringWidth(getText())) / 2;
                    int textY = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                    g2.drawString(getText(), textX, textY);
                    
                    g2.dispose();
                }
                
                {
                    setContentAreaFilled(false);
                    setBorderPainted(false);
                    addMouseListener(new MouseAdapter() {
                        public void mouseEntered(MouseEvent e) { isHovered = true; repaint(); }
                        public void mouseExited(MouseEvent e) { isHovered = false; repaint(); }
                    });
                }
            };
            btn.setFont(UIComponents.FONT_BODY);
            btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
            btn.setPreferredSize(new Dimension(120, 42));
            btn.setFocusPainted(false);
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btn.setOpaque(false);
            
            btn.addActionListener(e -> selectNav(index));
            
            navButtons[i] = btn;
            menuPanel.add(btn);
            menuPanel.add(Box.createVerticalStrut(2));
        }
        
        sideNav.add(menuPanel, BorderLayout.NORTH);
        
        // 版本号在底部
        JLabel versionLabel = new JLabel("v1.0.0", SwingConstants.CENTER);
        versionLabel.setFont(UIComponents.FONT_TINY);
        versionLabel.setForeground(UIComponents.TEXT_PLACEHOLDER);
        versionLabel.setBorder(new EmptyBorder(10, 0, 12, 0));
        sideNav.add(versionLabel, BorderLayout.SOUTH);
        
        return sideNav;
    }
    
    private JPanel createContentArea() {
        contentCardLayout = new CardLayout();
        contentPanel = new JPanel(contentCardLayout);
        contentPanel.setBackground(UIComponents.BG_PAGE);
        contentPanel.setBorder(new EmptyBorder(16, 20, 16, 20));
        
        contentPanel.add(new OpenAccountPanel(parent), "开户");
        contentPanel.add(new DepositPanel(parent), "存款");
        contentPanel.add(new WithdrawPanel(parent), "取款");
        contentPanel.add(new QueryPanel(parent), "查询");
        contentPanel.add(new InterestPanel(parent), "计息");
        contentPanel.add(new CloseAccountPanel(parent), "销户");
        
        return contentPanel;
    }
    
    private void selectNav(int index) {
        int oldIndex = selectedIndex;
        selectedIndex = index;
        
        navButtons[oldIndex].repaint();
        navButtons[index].repaint();
        
        contentCardLayout.show(contentPanel, NAV_NAMES[index]);
    }
}

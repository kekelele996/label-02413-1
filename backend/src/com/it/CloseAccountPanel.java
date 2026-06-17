package com.it;

import javax.swing.*;
import java.awt.*;
import java.util.logging.Logger;

/**
 * 销户面板
 */
public class CloseAccountPanel extends JPanel {
    private static final Logger LOGGER = Logger.getLogger(CloseAccountPanel.class.getName());
    
    private BankSavingsSystem parent;
    private JTextField accountIdField;
    private JLabel accountError;
    private JLabel accountInfoLabel;
    private UIComponents.ResultPanel resultPanel;
    
    private static final int FIELD_WIDTH = 400;
    
    public CloseAccountPanel(BankSavingsSystem parent) {
        this.parent = parent;
        initUI();
    }
    
    private void initUI() {
        setLayout(new BorderLayout(0, 16));
        setBackground(UIComponents.BG_PAGE);
        
        add(UIComponents.createTitleLabel("销户"), BorderLayout.NORTH);
        
        JPanel mainContent = new JPanel(new GridLayout(1, 2, 20, 0));
        mainContent.setOpaque(false);
        
        mainContent.add(createFormCard());
        mainContent.add(createResultCard());
        
        add(mainContent, BorderLayout.CENTER);
    }
    
    private JPanel createFormCard() {
        JPanel card = UIComponents.createCard(20);
        card.setLayout(new BorderLayout());
        
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setOpaque(false);
        
        // 标题
        JLabel headerLabel = new JLabel("账户销户");
        headerLabel.setFont(UIComponents.FONT_SUBTITLE);
        headerLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(headerLabel);
        formPanel.add(Box.createVerticalStrut(4));
        
        JLabel descLabel = new JLabel("销户后账户将被关闭，余额将结清");
        descLabel.setFont(UIComponents.FONT_SMALL);
        descLabel.setForeground(UIComponents.TEXT_SECONDARY);
        descLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(descLabel);
        formPanel.add(Box.createVerticalStrut(12));
        
        JSeparator sep = new JSeparator();
        sep.setAlignmentX(Component.LEFT_ALIGNMENT);
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        formPanel.add(sep);
        formPanel.add(Box.createVerticalStrut(16));
        
        // 账号
        JLabel accountLabel = new JLabel("账号 *");
        accountLabel.setFont(UIComponents.FONT_BODY);
        accountLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(accountLabel);
        formPanel.add(Box.createVerticalStrut(6));
        
        // 账号输入行
        JPanel accountInputRow = new JPanel();
        accountInputRow.setLayout(new BoxLayout(accountInputRow, BoxLayout.X_AXIS));
        accountInputRow.setOpaque(false);
        accountInputRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        accountInputRow.setMaximumSize(new Dimension(FIELD_WIDTH + 80, 38));
        
        accountIdField = createTextField(FIELD_WIDTH - 80);
        accountInputRow.add(accountIdField);
        accountInputRow.add(Box.createHorizontalStrut(8));
        
        JButton queryBtn = UIComponents.createDefaultButton("查询");
        queryBtn.setPreferredSize(new Dimension(70, 38));
        queryBtn.setMaximumSize(new Dimension(70, 38));
        queryBtn.addActionListener(e -> queryAccount());
        accountInputRow.add(queryBtn);
        
        formPanel.add(accountInputRow);
        formPanel.add(Box.createVerticalStrut(2));
        
        accountError = createErrorLabel();
        formPanel.add(accountError);
        
        // 账户信息显示
        accountInfoLabel = new JLabel(" ");
        accountInfoLabel.setFont(UIComponents.FONT_SMALL);
        accountInfoLabel.setForeground(UIComponents.TEXT_SECONDARY);
        accountInfoLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(accountInfoLabel);
        formPanel.add(Box.createVerticalStrut(16));
        
        // 警告提示
        JPanel warningPanel = new JPanel();
        warningPanel.setLayout(new BoxLayout(warningPanel, BoxLayout.X_AXIS));
        warningPanel.setBackground(UIComponents.WARNING_BG);
        warningPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIComponents.WARNING, 1),
            BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));
        warningPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        warningPanel.setMaximumSize(new Dimension(FIELD_WIDTH, 45));
        
        JLabel warningLabel = new JLabel("⚠ 警告: 销户操作不可逆，请谨慎操作！");
        warningLabel.setFont(UIComponents.FONT_BODY);
        warningLabel.setForeground(UIComponents.WARNING);
        warningPanel.add(warningLabel);
        
        formPanel.add(warningPanel);
        formPanel.add(Box.createVerticalStrut(20));
        
        // 按钮
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.X_AXIS));
        buttonPanel.setOpaque(false);
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JButton closeButton = UIComponents.createDangerButton("确认销户");
        closeButton.setPreferredSize(new Dimension(110, UIComponents.BUTTON_HEIGHT));
        closeButton.addActionListener(e -> doCloseAccount());
        buttonPanel.add(closeButton);
        buttonPanel.add(Box.createHorizontalStrut(10));
        
        JButton clearButton = UIComponents.createDefaultButton("重置");
        clearButton.addActionListener(e -> clearForm());
        buttonPanel.add(clearButton);
        
        formPanel.add(buttonPanel);
        
        card.add(formPanel, BorderLayout.NORTH);
        return card;
    }
    
    private JTextField createTextField(int width) {
        JTextField field = new JTextField();
        field.setFont(UIComponents.FONT_BODY);
        field.setPreferredSize(new Dimension(width, 38));
        field.setMaximumSize(new Dimension(width, 38));
        field.setMinimumSize(new Dimension(width, 38));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIComponents.BORDER, 1),
            BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
        field.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent e) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(UIComponents.PRIMARY, 2),
                    BorderFactory.createEmptyBorder(5, 9, 5, 9)
                ));
            }
            public void focusLost(java.awt.event.FocusEvent e) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(UIComponents.BORDER, 1),
                    BorderFactory.createEmptyBorder(6, 10, 6, 10)
                ));
            }
        });
        return field;
    }
    
    private JLabel createErrorLabel() {
        JLabel label = new JLabel(" ");
        label.setFont(UIComponents.FONT_SMALL);
        label.setForeground(UIComponents.ERROR);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }
    
    private JPanel createResultCard() {
        JPanel card = UIComponents.createCard(20);
        card.setLayout(new BorderLayout(0, 12));
        
        JLabel headerLabel = new JLabel("操作结果");
        headerLabel.setFont(UIComponents.FONT_SUBTITLE);
        card.add(headerLabel, BorderLayout.NORTH);
        
        resultPanel = new UIComponents.ResultPanel();
        card.add(resultPanel, BorderLayout.CENTER);
        
        return card;
    }
    
    private void queryAccount() {
        String accountId = accountIdField.getText().trim();
        if (accountId.isEmpty()) {
            accountError.setText("请输入账号");
            return;
        }
        if (!UIComponents.PATTERN_ACCOUNT.matcher(accountId).matches()) {
            accountError.setText("账号格式不正确（6位数字）");
            return;
        }
        accountError.setText(" ");
        
        Account account = parent.getAccountManager().getAccount(accountId);
        if (account == null) {
            accountInfoLabel.setText("❌ 账户不存在");
            accountInfoLabel.setForeground(UIComponents.ERROR);
            return;
        }
        if (account.getStatus() == Account.AccountStatus.CLOSED) {
            accountInfoLabel.setText("❌ 该账户已销户");
            accountInfoLabel.setForeground(UIComponents.ERROR);
            resultPanel.showError("账户已销户", "该账户已销户，无法再次销户");
            return;
        }
        
        accountInfoLabel.setText("✓ " + account.getCustomerName() + " | 结清金额: ¥" + String.format("%.2f", account.getBalance()));
        accountInfoLabel.setForeground(UIComponents.SUCCESS);
        resultPanel.showInfo("账户信息", "账号: " + accountId + "\n姓名: " + account.getCustomerName() + "\n身份证: " + account.getIdCard() + "\n当前余额: ¥" + String.format("%.2f", account.getBalance()) + "\n\n销户后将结清余额");
    }
    
    private void doCloseAccount() {
        String accountId = accountIdField.getText().trim();
        if (accountId.isEmpty()) {
            accountError.setText("请输入账号");
            UIComponents.Toast.error(this, "请输入账号");
            return;
        }
        if (!UIComponents.PATTERN_ACCOUNT.matcher(accountId).matches()) {
            accountError.setText("账号格式不正确");
            UIComponents.Toast.error(this, "账号格式不正确");
            return;
        }
        accountError.setText(" ");
        
        try {
            Account account = parent.getAccountManager().getAccount(accountId);
            if (account == null) {
                UIComponents.Toast.error(this, "账户不存在");
                return;
            }
            if (account.getStatus() == Account.AccountStatus.CLOSED) {
                UIComponents.Toast.error(this, "该账户已销户");
                return;
            }
            
            if (!UIComponents.ConfirmDialog.showDanger(this, "确认销户", 
                "确认销户？\n\n账号: " + accountId + "\n客户: " + account.getCustomerName() + "\n结清金额: ¥" + String.format("%.2f", account.getBalance()) + "\n\n此操作不可逆！")) {
                return;
            }
            
            double finalBalance = parent.getAccountManager().closeAccount(accountId);
            
            StringBuilder sb = new StringBuilder();
            sb.append("═══════════════════════════════════════\n");
            sb.append("              销户成功\n");
            sb.append("═══════════════════════════════════════\n\n");
            sb.append("  账号:      ").append(accountId).append("\n");
            sb.append("  客户姓名:  ").append(account.getCustomerName()).append("\n");
            sb.append("  结清金额:  ¥").append(String.format("%.2f", finalBalance)).append("\n\n");
            sb.append("═══════════════════════════════════════\n");
            sb.append("\n请将结清金额支付给客户");
            
            resultPanel.showSuccess("销户成功", sb.toString());
            UIComponents.Toast.success(this, "销户成功！");
            accountInfoLabel.setText("✓ 账户已销户");
            accountInfoLabel.setForeground(UIComponents.TEXT_SECONDARY);
            
            LOGGER.info("销户成功: 账户" + accountId);
        } catch (Exception e) {
            resultPanel.showError("销户失败", e.getMessage());
            UIComponents.Toast.error(this, e.getMessage());
        }
    }
    
    private void clearForm() {
        accountIdField.setText("");
        accountError.setText(" ");
        accountInfoLabel.setText(" ");
        resultPanel.clear();
    }
}

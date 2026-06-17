package com.it;

import javax.swing.*;
import java.awt.*;
import java.util.logging.Logger;

/**
 * 计息面板
 */
public class InterestPanel extends JPanel {
    private static final Logger LOGGER = Logger.getLogger(InterestPanel.class.getName());
    
    private BankSavingsSystem parent;
    private JTextField accountIdField;
    private JTextField monthsField;
    private JLabel accountError, monthsError;
    private JLabel accountInfoLabel;
    private UIComponents.ResultPanel resultPanel;
    
    private static final int FIELD_WIDTH = 400;
    
    public InterestPanel(BankSavingsSystem parent) {
        this.parent = parent;
        initUI();
    }
    
    private void initUI() {
        setLayout(new BorderLayout(0, 16));
        setBackground(UIComponents.BG_PAGE);
        
        add(UIComponents.createTitleLabel("计算利息"), BorderLayout.NORTH);
        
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
        
        JLabel headerLabel = new JLabel("利息计算");
        headerLabel.setFont(UIComponents.FONT_SUBTITLE);
        headerLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(headerLabel);
        formPanel.add(Box.createVerticalStrut(4));
        
        JLabel descLabel = new JLabel("公式: 利息 = 本金 × 年利率 × (月数/12)");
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
        
        accountInfoLabel = new JLabel(" ");
        accountInfoLabel.setFont(UIComponents.FONT_SMALL);
        accountInfoLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(accountInfoLabel);
        formPanel.add(Box.createVerticalStrut(12));
        
        // 计息周期
        JLabel monthsLabel = new JLabel("计息周期 *");
        monthsLabel.setFont(UIComponents.FONT_BODY);
        monthsLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(monthsLabel);
        formPanel.add(Box.createVerticalStrut(6));
        
        JPanel monthsInputRow = new JPanel();
        monthsInputRow.setLayout(new BoxLayout(monthsInputRow, BoxLayout.X_AXIS));
        monthsInputRow.setOpaque(false);
        monthsInputRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        monthsInputRow.setMaximumSize(new Dimension(FIELD_WIDTH, 38));
        
        monthsField = createTextField(120);
        monthsField.setText("12");
        monthsInputRow.add(monthsField);
        monthsInputRow.add(Box.createHorizontalStrut(8));
        
        JLabel unitLabel = new JLabel("个月 (年利率: 2.25%)");
        unitLabel.setFont(UIComponents.FONT_SMALL);
        unitLabel.setForeground(UIComponents.INFO);
        monthsInputRow.add(unitLabel);
        
        formPanel.add(monthsInputRow);
        formPanel.add(Box.createVerticalStrut(2));
        
        monthsError = createErrorLabel();
        formPanel.add(monthsError);
        formPanel.add(Box.createVerticalStrut(16));
        
        // 按钮
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.X_AXIS));
        buttonPanel.setOpaque(false);
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JButton calcButton = UIComponents.createDefaultButton("计算利息");
        calcButton.addActionListener(e -> calculateInterest());
        buttonPanel.add(calcButton);
        buttonPanel.add(Box.createHorizontalStrut(10));
        
        JButton settleButton = UIComponents.createPrimaryButton("结算利息", 100);
        settleButton.addActionListener(e -> settleInterest());
        buttonPanel.add(settleButton);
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
        JLabel headerLabel = new JLabel("计息结果");
        headerLabel.setFont(UIComponents.FONT_SUBTITLE);
        card.add(headerLabel, BorderLayout.NORTH);
        resultPanel = new UIComponents.ResultPanel();
        card.add(resultPanel, BorderLayout.CENTER);
        return card;
    }
    
    private void queryAccount() {
        String accountId = accountIdField.getText().trim();
        if (accountId.isEmpty() || !UIComponents.PATTERN_ACCOUNT.matcher(accountId).matches()) {
            accountError.setText("请输入正确的账号");
            return;
        }
        accountError.setText(" ");
        
        Account account = parent.getAccountManager().getAccount(accountId);
        if (account == null) {
            accountInfoLabel.setText("❌ 账户不存在");
            accountInfoLabel.setForeground(UIComponents.ERROR);
            return;
        }
        if (account.getStatus() != Account.AccountStatus.ACTIVE) {
            accountInfoLabel.setText("❌ 账户状态异常");
            accountInfoLabel.setForeground(UIComponents.ERROR);
            return;
        }
        
        accountInfoLabel.setText("✓ " + account.getCustomerName() + " | 本金: ¥" + String.format("%.2f", account.getBalance()));
        accountInfoLabel.setForeground(UIComponents.SUCCESS);
        resultPanel.showInfo("账户信息", "账号: " + accountId + "\n姓名: " + account.getCustomerName() + "\n本金: ¥" + String.format("%.2f", account.getBalance()) + "\n年利率: 2.25%");
    }
    
    private boolean validateForm() {
        boolean valid = true;
        String accountId = accountIdField.getText().trim();
        String monthsStr = monthsField.getText().trim();
        
        if (accountId.isEmpty() || !UIComponents.PATTERN_ACCOUNT.matcher(accountId).matches()) {
            accountError.setText("请输入正确的账号");
            valid = false;
        } else {
            accountError.setText(" ");
        }
        
        if (monthsStr.isEmpty() || !UIComponents.PATTERN_POSITIVE_INT.matcher(monthsStr).matches()) {
            monthsError.setText("请输入正整数");
            valid = false;
        } else {
            monthsError.setText(" ");
        }
        
        return valid;
    }
    
    private void calculateInterest() {
        if (!validateForm()) return;
        
        try {
            String accountId = accountIdField.getText().trim();
            int months = Integer.parseInt(monthsField.getText().trim());
            
            Account account = parent.getAccountManager().getAccount(accountId);
            if (account == null) {
                UIComponents.Toast.error(this, "账户不存在");
                return;
            }
            
            double interest = parent.getAccountManager().calculateInterest(accountId, months);
            
            StringBuilder sb = new StringBuilder();
            sb.append("═══════════════════════════════════════\n");
            sb.append("            利息计算结果\n");
            sb.append("═══════════════════════════════════════\n\n");
            sb.append("  账号:      ").append(accountId).append("\n");
            sb.append("  当前本金:  ¥").append(String.format("%.2f", account.getBalance())).append("\n");
            sb.append("  计息周期:  ").append(months).append(" 个月\n");
            sb.append("  年利率:    2.25%\n");
            sb.append("─────────────────────────────────────\n");
            sb.append("  预计利息:  ¥").append(String.format("%.2f", interest)).append("\n");
            sb.append("  结算后余额: ¥").append(String.format("%.2f", account.getBalance() + interest)).append("\n\n");
            sb.append("═══════════════════════════════════════\n");
            
            resultPanel.showInfo("利息计算结果", sb.toString());
            UIComponents.Toast.success(this, "预计利息: ¥" + String.format("%.2f", interest));
        } catch (Exception e) {
            UIComponents.Toast.error(this, e.getMessage());
        }
    }
    
    private void settleInterest() {
        if (!validateForm()) return;
        
        try {
            String accountId = accountIdField.getText().trim();
            int months = Integer.parseInt(monthsField.getText().trim());
            
            Account account = parent.getAccountManager().getAccount(accountId);
            if (account == null) {
                UIComponents.Toast.error(this, "账户不存在");
                return;
            }
            
            double interest = account.calculateInterest(months);
            if (!UIComponents.ConfirmDialog.show(this, "确认结算", "确认结算利息 ¥" + String.format("%.2f", interest) + "？")) {
                return;
            }
            
            double balanceBefore = account.getBalance();
            parent.getAccountManager().settleInterest(accountId, months);
            
            StringBuilder sb = new StringBuilder();
            sb.append("═══════════════════════════════════════\n");
            sb.append("            利息结算成功\n");
            sb.append("═══════════════════════════════════════\n\n");
            sb.append("  账号:      ").append(accountId).append("\n");
            sb.append("  结算前余额: ¥").append(String.format("%.2f", balanceBefore)).append("\n");
            sb.append("  结算利息:  ¥").append(String.format("%.2f", interest)).append("\n");
            sb.append("  结算后余额: ¥").append(String.format("%.2f", account.getBalance())).append("\n\n");
            sb.append("═══════════════════════════════════════\n");
            
            resultPanel.showSuccess("利息结算成功", sb.toString());
            UIComponents.Toast.success(this, "结算成功！");
            accountInfoLabel.setText("✓ " + account.getCustomerName() + " | 本金: ¥" + String.format("%.2f", account.getBalance()));
            
            LOGGER.info("利息结算: 账户" + accountId + ", 利息: " + interest);
        } catch (Exception e) {
            UIComponents.Toast.error(this, e.getMessage());
        }
    }
    
    private void clearForm() {
        accountIdField.setText("");
        monthsField.setText("12");
        accountError.setText(" ");
        monthsError.setText(" ");
        accountInfoLabel.setText(" ");
        resultPanel.clear();
    }
}

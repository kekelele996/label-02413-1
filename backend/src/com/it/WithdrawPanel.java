package com.it;

import javax.swing.*;
import java.awt.*;
import java.util.logging.Logger;

/**
 * 取款面板
 */
public class WithdrawPanel extends JPanel {
    private static final Logger LOGGER = Logger.getLogger(WithdrawPanel.class.getName());
    
    private BankSavingsSystem parent;
    private JTextField accountIdField;
    private JTextField amountField;
    private JTextField remarkField;
    private JLabel accountError, amountError;
    private JLabel accountInfoLabel;
    private UIComponents.ResultPanel resultPanel;
    
    private static final int FIELD_WIDTH = 400;
    
    public WithdrawPanel(BankSavingsSystem parent) {
        this.parent = parent;
        initUI();
    }
    
    private void initUI() {
        setLayout(new BorderLayout(0, 16));
        setBackground(UIComponents.BG_PAGE);
        
        add(UIComponents.createTitleLabel("取款"), BorderLayout.NORTH);
        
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
        
        JLabel headerLabel = new JLabel("取款信息");
        headerLabel.setFont(UIComponents.FONT_SUBTITLE);
        headerLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(headerLabel);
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
        
        // 账号输入行 - 使用BoxLayout水平布局确保对齐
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
        
        // 取款金额
        formPanel.add(createFormRow("取款金额 *", amountField = createTextField(FIELD_WIDTH), amountError = createErrorLabel()));
        formPanel.add(Box.createVerticalStrut(12));
        
        // 备注
        JLabel remarkErrorPlaceholder = new JLabel(" ");
        remarkErrorPlaceholder.setFont(UIComponents.FONT_SMALL);
        remarkErrorPlaceholder.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(createFormRow("备注", remarkField = createTextField(FIELD_WIDTH), remarkErrorPlaceholder));
        formPanel.add(Box.createVerticalStrut(20));
        
        // 按钮
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.X_AXIS));
        buttonPanel.setOpaque(false);
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JButton submitButton = UIComponents.createPrimaryButton("确认取款", 110);
        submitButton.addActionListener(e -> doWithdraw());
        buttonPanel.add(submitButton);
        buttonPanel.add(Box.createHorizontalStrut(10));
        
        JButton clearButton = UIComponents.createDefaultButton("重置");
        clearButton.addActionListener(e -> clearForm());
        buttonPanel.add(clearButton);
        
        formPanel.add(buttonPanel);
        
        card.add(formPanel, BorderLayout.NORTH);
        return card;
    }
    
    private JPanel createFormRow(String labelText, JTextField field, JLabel errorLabel) {
        JPanel row = new JPanel();
        row.setLayout(new BoxLayout(row, BoxLayout.Y_AXIS));
        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));
        
        JLabel label = new JLabel(labelText);
        label.setFont(UIComponents.FONT_BODY);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.add(label);
        row.add(Box.createVerticalStrut(6));
        
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.add(field);
        row.add(Box.createVerticalStrut(2));
        
        errorLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.add(errorLabel);
        
        return row;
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
        
        accountInfoLabel.setText("✓ " + account.getCustomerName() + " | 可用: ¥" + String.format("%.2f", account.getBalance()));
        accountInfoLabel.setForeground(UIComponents.SUCCESS);
        resultPanel.showInfo("账户信息", "账号: " + accountId + "\n姓名: " + account.getCustomerName() + "\n可用余额: ¥" + String.format("%.2f", account.getBalance()));
    }
    
    private void doWithdraw() {
        String accountId = accountIdField.getText().trim();
        String amountStr = amountField.getText().trim();
        
        boolean valid = true;
        if (accountId.isEmpty() || !UIComponents.PATTERN_ACCOUNT.matcher(accountId).matches()) {
            accountError.setText("请输入正确的账号");
            valid = false;
        } else {
            accountError.setText(" ");
        }
        
        if (amountStr.isEmpty() || !UIComponents.PATTERN_AMOUNT.matcher(amountStr).matches()) {
            amountError.setText("请输入正确的金额");
            valid = false;
        } else {
            amountError.setText(" ");
        }
        
        if (!valid) return;
        
        try {
            double amount = Double.parseDouble(amountStr);
            if (amount <= 0) {
                UIComponents.Toast.error(this, "取款金额必须大于0");
                return;
            }
            
            Account account = parent.getAccountManager().getAccount(accountId);
            if (account == null) {
                UIComponents.Toast.error(this, "账户不存在");
                return;
            }
            if (amount > account.getBalance()) {
                UIComponents.Toast.error(this, "余额不足");
                return;
            }
            
            if (!UIComponents.ConfirmDialog.show(this, "确认取款", "确认取款 ¥" + String.format("%.2f", amount) + "？")) {
                return;
            }
            
            String remark = remarkField.getText().trim();
            parent.getAccountManager().withdraw(accountId, amount, remark.isEmpty() ? "现金取款" : remark);
            account = parent.getAccountManager().getAccount(accountId);
            
            StringBuilder sb = new StringBuilder();
            sb.append("═══════════════════════════════════════\n");
            sb.append("              取款成功\n");
            sb.append("═══════════════════════════════════════\n\n");
            sb.append("  账号:      ").append(accountId).append("\n");
            sb.append("  客户姓名:  ").append(account.getCustomerName()).append("\n");
            sb.append("  取款金额:  ¥").append(String.format("%.2f", amount)).append("\n");
            sb.append("  剩余余额:  ¥").append(String.format("%.2f", account.getBalance())).append("\n\n");
            sb.append("═══════════════════════════════════════\n");
            sb.append("\n请支付现金: ¥").append(String.format("%.2f", amount));
            
            resultPanel.showSuccess("取款成功", sb.toString());
            UIComponents.Toast.success(this, "取款成功！");
            accountInfoLabel.setText("✓ " + account.getCustomerName() + " | 可用: ¥" + String.format("%.2f", account.getBalance()));
            accountInfoLabel.setForeground(UIComponents.SUCCESS);
            
            LOGGER.info("取款成功: 账户" + accountId + ", 金额: " + amount);
        } catch (Exception e) {
            resultPanel.showError("取款失败", e.getMessage());
            UIComponents.Toast.error(this, e.getMessage());
        }
    }
    
    private void clearForm() {
        accountIdField.setText("");
        amountField.setText("");
        remarkField.setText("");
        accountError.setText(" ");
        amountError.setText(" ");
        accountInfoLabel.setText(" ");
        resultPanel.clear();
    }
}

package com.it;

import javax.swing.*;
import java.awt.*;
import java.util.logging.Logger;

/**
 * 交易面板抽象基类
 * 统一维护存款/取款等交易类面板的公共UI和逻辑
 */
public abstract class AbstractTransactionPanel extends JPanel {

    protected BankSavingsSystem parent;
    protected JTextField accountIdField;
    protected JTextField amountField;
    protected JTextField remarkField;
    protected JLabel accountError, amountError;
    protected JLabel accountInfoLabel;
    protected UIComponents.ResultPanel resultPanel;

    protected static final int FIELD_WIDTH = 400;

    public AbstractTransactionPanel(BankSavingsSystem parent) {
        this.parent = parent;
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(0, 16));
        setBackground(UIComponents.BG_PAGE);

        add(UIComponents.createTitleLabel(getTitle()), BorderLayout.NORTH);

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

        JLabel headerLabel = new JLabel(getFormTitle());
        headerLabel.setFont(UIComponents.FONT_SUBTITLE);
        headerLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(headerLabel);
        formPanel.add(Box.createVerticalStrut(12));

        JSeparator sep = new JSeparator();
        sep.setAlignmentX(Component.LEFT_ALIGNMENT);
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        formPanel.add(sep);
        formPanel.add(Box.createVerticalStrut(16));

        JLabel accountLabel = new JLabel("账号 *");
        accountLabel.setFont(UIComponents.FONT_BODY);
        accountLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(accountLabel);
        formPanel.add(Box.createVerticalStrut(6));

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
        accountInfoLabel.setForeground(UIComponents.TEXT_SECONDARY);
        accountInfoLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(accountInfoLabel);
        formPanel.add(Box.createVerticalStrut(12));

        formPanel.add(createFormRow(getAmountLabel(), amountField = createTextField(FIELD_WIDTH), amountError = createErrorLabel()));
        formPanel.add(Box.createVerticalStrut(12));

        JLabel remarkErrorPlaceholder = new JLabel(" ");
        remarkErrorPlaceholder.setFont(UIComponents.FONT_SMALL);
        remarkErrorPlaceholder.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(createFormRow("备注", remarkField = createTextField(FIELD_WIDTH), remarkErrorPlaceholder));
        formPanel.add(Box.createVerticalStrut(20));

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.X_AXIS));
        buttonPanel.setOpaque(false);
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton submitButton = UIComponents.createPrimaryButton(getSubmitButtonText(), 110);
        submitButton.addActionListener(e -> doSubmit());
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

    protected void queryAccount() {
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
        if (account.getStatus() != Account.AccountStatus.ACTIVE) {
            accountInfoLabel.setText("❌ 账户状态异常");
            accountInfoLabel.setForeground(UIComponents.ERROR);
            return;
        }

        String balanceLabel = getBalanceLabelPrefix() + ": ¥" + String.format("%.2f", account.getBalance());
        accountInfoLabel.setText("✓ " + account.getCustomerName() + " | " + balanceLabel);
        accountInfoLabel.setForeground(UIComponents.SUCCESS);
        resultPanel.showInfo("账户信息", "账号: " + accountId + "\n姓名: " + account.getCustomerName() + "\n" + balanceLabel);
    }

    protected boolean validateForm() {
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

        if (!valid) {
            UIComponents.Toast.error(this, "请检查表单");
        }

        return valid;
    }

    protected void clearForm() {
        accountIdField.setText("");
        amountField.setText("");
        remarkField.setText("");
        accountError.setText(" ");
        amountError.setText(" ");
        accountInfoLabel.setText(" ");
        resultPanel.clear();
    }

    protected void updateAccountInfoAfterTransaction(Account account) {
        String balanceLabel = getBalanceLabelPrefix() + ": ¥" + String.format("%.2f", account.getBalance());
        accountInfoLabel.setText("✓ " + account.getCustomerName() + " | " + balanceLabel);
        accountInfoLabel.setForeground(UIComponents.SUCCESS);
    }

    protected final void doSubmit() {
        if (!validateForm()) {
            return;
        }

        String accountId = accountIdField.getText().trim();
        String amountStr = amountField.getText().trim();

        try {
            double amount = Double.parseDouble(amountStr);
            if (amount <= 0) {
                UIComponents.Toast.error(this, getTitle() + "金额必须大于0");
                return;
            }

            Account account = parent.getAccountManager().getAccount(accountId);
            if (!preTransactionCheck(account, amount)) {
                return;
            }

            if (!confirmTransaction(amount)) {
                return;
            }

            String remark = remarkField.getText().trim();
            executeTransaction(accountId, amount, remark.isEmpty() ? getDefaultRemark() : remark);

            account = parent.getAccountManager().getAccount(accountId);

            String content = buildSuccessContent(accountId, account, amount);
            String successTitle = getTitle() + "成功";
            resultPanel.showSuccess(successTitle, content);
            UIComponents.Toast.success(this, successTitle + "！");
            updateAccountInfoAfterTransaction(account);

            getLogger().info(getLogAction() + ": 账户" + accountId + ", 金额: " + amount);
        } catch (Exception e) {
            resultPanel.showError(getTitle() + "失败", e.getMessage());
            UIComponents.Toast.error(this, e.getMessage());
        }
    }

    protected boolean preTransactionCheck(Account account, double amount) {
        return true;
    }

    protected boolean confirmTransaction(double amount) {
        return true;
    }

    protected abstract String getTitle();

    protected abstract String getFormTitle();

    protected abstract String getAmountLabel();

    protected abstract String getSubmitButtonText();

    protected abstract String getBalanceLabelPrefix();

    protected abstract String getDefaultRemark();

    protected abstract String getLogAction();

    protected abstract void executeTransaction(String accountId, double amount, String remark);

    protected abstract String buildSuccessContent(String accountId, Account account, double amount);

    protected abstract Logger getLogger();
}

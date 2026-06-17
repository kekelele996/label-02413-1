package com.it;

import javax.swing.*;
import java.awt.*;
import java.util.logging.Logger;

/**
 * 交易面板基类 - 统一维护存款/取款的公共布局与逻辑
 */
public abstract class TransactionPanel extends JPanel {

    protected BankSavingsSystem parent;
    protected UIComponents.AccountQueryField accountQueryField;
    protected JTextField amountField;
    protected JTextField remarkField;
    protected JLabel amountError;
    protected UIComponents.ResultPanel resultPanel;

    protected static final int FIELD_WIDTH = 400;

    public TransactionPanel(BankSavingsSystem parent) {
        this.parent = parent;
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(0, 16));
        setBackground(UIComponents.BG_PAGE);

        add(UIComponents.createTitleLabel(getPageTitle()), BorderLayout.NORTH);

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

        JLabel headerLabel = new JLabel(getFormCardTitle());
        headerLabel.setFont(UIComponents.FONT_SUBTITLE);
        headerLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(headerLabel);
        formPanel.add(Box.createVerticalStrut(12));

        JSeparator sep = new JSeparator();
        sep.setAlignmentX(Component.LEFT_ALIGNMENT);
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        formPanel.add(sep);
        formPanel.add(Box.createVerticalStrut(16));

        accountQueryField = new UIComponents.AccountQueryField(FIELD_WIDTH);
        accountQueryField.setQueryCallback(accountId -> queryAccount());
        formPanel.add(accountQueryField);
        formPanel.add(Box.createVerticalStrut(12));

        formPanel.add(createAmountRow());
        formPanel.add(Box.createVerticalStrut(12));

        JLabel remarkErrorPlaceholder = new JLabel(" ");
        remarkErrorPlaceholder.setFont(UIComponents.FONT_SMALL);
        remarkErrorPlaceholder.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(createFormRow("备注", remarkField = UIComponents.createSimpleTextField(FIELD_WIDTH), remarkErrorPlaceholder));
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

    private JPanel createAmountRow() {
        JPanel row = new JPanel();
        row.setLayout(new BoxLayout(row, BoxLayout.Y_AXIS));
        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));

        JLabel label = new JLabel(getAmountLabel());
        label.setFont(UIComponents.FONT_BODY);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.add(label);
        row.add(Box.createVerticalStrut(6));

        amountField = UIComponents.createSimpleTextField(FIELD_WIDTH);
        amountField.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.add(amountField);
        row.add(Box.createVerticalStrut(2));

        amountError = UIComponents.createErrorLabel();
        row.add(amountError);

        return row;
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
        String accountId = accountQueryField.getAccountId();
        if (accountId.isEmpty()) {
            accountQueryField.showError("请输入账号");
            return;
        }
        if (!UIComponents.PATTERN_ACCOUNT.matcher(accountId).matches()) {
            accountQueryField.showError("账号格式不正确（6位数字）");
            return;
        }
        accountQueryField.clearError();

        Account account = parent.getAccountManager().getAccount(accountId);
        if (account == null) {
            accountQueryField.setInfo("❌ 账户不存在", UIComponents.ERROR);
            return;
        }
        if (account.getStatus() != Account.AccountStatus.ACTIVE) {
            accountQueryField.setInfo("❌ 账户状态异常", UIComponents.ERROR);
            return;
        }

        accountQueryField.setInfo("✓ " + account.getCustomerName() + " | " + getBalanceLabelPrefix() +
                String.format("%.2f", account.getBalance()), UIComponents.SUCCESS);
        resultPanel.showInfo("账户信息", "账号: " + accountId + "\n姓名: " + account.getCustomerName() +
                "\n" + getResultBalanceLabel() + ": ¥" + String.format("%.2f", account.getBalance()));
    }

    protected void doSubmit() {
        String accountId = accountQueryField.getAccountId();
        String amountStr = amountField.getText().trim();

        boolean valid = true;
        if (accountId.isEmpty() || !UIComponents.PATTERN_ACCOUNT.matcher(accountId).matches()) {
            accountQueryField.showError("请输入正确的账号");
            valid = false;
        } else {
            accountQueryField.clearError();
        }

        if (amountStr.isEmpty() || !UIComponents.PATTERN_AMOUNT.matcher(amountStr).matches()) {
            amountError.setText("请输入正确的金额");
            valid = false;
        } else {
            amountError.setText(" ");
        }

        if (!valid) {
            onValidationFailed();
            return;
        }

        try {
            double amount = Double.parseDouble(amountStr);
            if (amount <= 0) {
                UIComponents.Toast.error(this, getAmountMustBePositiveMsg());
                return;
            }

            Account account = parent.getAccountManager().getAccount(accountId);
            if (account == null) {
                UIComponents.Toast.error(this, "账户不存在");
                return;
            }

            if (!preTransactionCheck(account, amount)) {
                return;
            }

            if (needsConfirm() && !UIComponents.ConfirmDialog.show(this, getConfirmTitle(), getConfirmMessage(amount))) {
                return;
            }

            String remark = remarkField.getText().trim();
            executeTransaction(accountId, amount, remark.isEmpty() ? getDefaultRemark() : remark);

            Account updatedAccount = parent.getAccountManager().getAccount(accountId);

            resultPanel.showSuccess(getSuccessTitle(), buildSuccessContent(updatedAccount, amount));
            UIComponents.Toast.success(this, getSuccessToast());
            accountQueryField.setInfo("✓ " + updatedAccount.getCustomerName() + " | " + getBalanceLabelPrefix() +
                    String.format("%.2f", updatedAccount.getBalance()), UIComponents.SUCCESS);

            getLogger().info(getTransactionType() + "成功: 账户" + accountId + ", 金额: " + amount);
        } catch (Exception e) {
            resultPanel.showError(getFailTitle(), e.getMessage());
            UIComponents.Toast.error(this, e.getMessage());
        }
    }

    protected void clearForm() {
        accountQueryField.clear();
        amountField.setText("");
        remarkField.setText("");
        amountError.setText(" ");
        resultPanel.clear();
    }

    protected abstract String getPageTitle();

    protected abstract String getFormCardTitle();

    protected abstract String getAmountLabel();

    protected abstract String getSubmitButtonText();

    protected abstract String getBalanceLabelPrefix();

    protected abstract String getResultBalanceLabel();

    protected abstract String getAmountMustBePositiveMsg();

    protected abstract boolean preTransactionCheck(Account account, double amount);

    protected abstract boolean needsConfirm();

    protected abstract String getConfirmTitle();

    protected abstract String getConfirmMessage(double amount);

    protected abstract void executeTransaction(String accountId, double amount, String remark) throws Exception;

    protected abstract String getDefaultRemark();

    protected abstract String getSuccessTitle();

    protected abstract String getSuccessToast();

    protected abstract String getFailTitle();

    protected abstract String buildSuccessContent(Account account, double amount);

    protected abstract String getTransactionType();

    protected abstract Logger getLogger();

    protected void onValidationFailed() {
        UIComponents.Toast.error(this, "请检查表单");
    }
}

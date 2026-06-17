package com.it;

import javax.swing.*;
import java.awt.*;
import java.util.logging.Logger;

/**
 * 存款面板
 */
public class DepositPanel extends JPanel {
    private static final Logger LOGGER = Logger.getLogger(DepositPanel.class.getName());

    public DepositPanel(BankSavingsSystem parent) {
        setLayout(new BorderLayout());
        setOpaque(false);

        UIComponents.TransactionFormPanel formPanel = new UIComponents.TransactionFormPanel(
            new UIComponents.TransactionFormPanel.TransactionCallback() {
                @Override
                public String getPageTitle() {
                    return "存款";
                }

                @Override
                public String getFormTitle() {
                    return "存款信息";
                }

                @Override
                public String getAmountLabel() {
                    return "存款金额 *";
                }

                @Override
                public String getSubmitButtonText() {
                    return "确认存款";
                }

                @Override
                public String getSuccessTitle() {
                    return "存款成功";
                }

                @Override
                public String getSuccessToast() {
                    return "存款成功！";
                }

                @Override
                public String getErrorTitle() {
                    return "存款失败";
                }

                @Override
                public String getDefaultRemark() {
                    return "现金存款";
                }

                @Override
                public String getAmountPositiveError() {
                    return "存款金额必须大于0";
                }

                @Override
                public String getBalanceText(Account account) {
                    return account.getCustomerName() + " | 余额: ¥" + String.format("%.2f", account.getBalance());
                }

                @Override
                public String getStatusErrorText() {
                    return "账户状态异常";
                }

                @Override
                public String getQueryResultInfo(Account account, String accountId) {
                    return "账号: " + accountId + "\n姓名: " + account.getCustomerName() + "\n余额: ¥" + String.format("%.2f", account.getBalance());
                }

                @Override
                public String buildSuccessResult(String accountId, Account account, double amount) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("═══════════════════════════════════════\n");
                    sb.append("              存款成功\n");
                    sb.append("═══════════════════════════════════════\n\n");
                    sb.append("  账号:      ").append(accountId).append("\n");
                    sb.append("  客户姓名:  ").append(account.getCustomerName()).append("\n");
                    sb.append("  存款金额:  ¥").append(String.format("%.2f", amount)).append("\n");
                    sb.append("  当前余额:  ¥").append(String.format("%.2f", account.getBalance())).append("\n\n");
                    sb.append("═══════════════════════════════════════\n");
                    return sb.toString();
                }

                @Override
                public String getLogSuccessMessage(String accountId, double amount) {
                    return "存款成功: 账户" + accountId + ", 金额: " + amount;
                }

                @Override
                public Account queryAccount(String accountId) {
                    return parent.getAccountManager().getAccount(accountId);
                }

                @Override
                public String validateExtra(Account account, double amount) {
                    return null;
                }

                @Override
                public boolean needConfirm() {
                    return false;
                }

                @Override
                public String getConfirmTitle() {
                    return null;
                }

                @Override
                public String getConfirmMessage(double amount) {
                    return null;
                }

                @Override
                public Account executeTransaction(String accountId, double amount, String remark) throws Exception {
                    parent.getAccountManager().deposit(accountId, amount, remark);
                    return parent.getAccountManager().getAccount(accountId);
                }

                @Override
                public UIComponents.TransactionFormPanel.LoggerWrapper getLogger() {
                    return LOGGER::info;
                }
            }
        );

        add(formPanel, BorderLayout.CENTER);
    }
}

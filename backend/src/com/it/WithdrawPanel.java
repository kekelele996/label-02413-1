package com.it;

import javax.swing.*;
import java.awt.*;
import java.util.logging.Logger;

/**
 * 取款面板
 */
public class WithdrawPanel extends JPanel {
    private static final Logger LOGGER = Logger.getLogger(WithdrawPanel.class.getName());

    public WithdrawPanel(BankSavingsSystem parent) {
        setLayout(new BorderLayout());
        setOpaque(false);

        UIComponents.TransactionFormPanel formPanel = new UIComponents.TransactionFormPanel(
            new UIComponents.TransactionFormPanel.TransactionCallback() {
                @Override
                public String getPageTitle() {
                    return "取款";
                }

                @Override
                public String getFormTitle() {
                    return "取款信息";
                }

                @Override
                public String getAmountLabel() {
                    return "取款金额 *";
                }

                @Override
                public String getSubmitButtonText() {
                    return "确认取款";
                }

                @Override
                public String getSuccessTitle() {
                    return "取款成功";
                }

                @Override
                public String getSuccessToast() {
                    return "取款成功！";
                }

                @Override
                public String getErrorTitle() {
                    return "取款失败";
                }

                @Override
                public String getDefaultRemark() {
                    return "现金取款";
                }

                @Override
                public String getAmountPositiveError() {
                    return "取款金额必须大于0";
                }

                @Override
                public String getBalanceText(Account account) {
                    return account.getCustomerName() + " | 可用: ¥" + String.format("%.2f", account.getBalance());
                }

                @Override
                public String getStatusErrorText() {
                    return "账户状态异常";
                }

                @Override
                public String getQueryResultInfo(Account account, String accountId) {
                    return "账号: " + accountId + "\n姓名: " + account.getCustomerName() + "\n可用余额: ¥" + String.format("%.2f", account.getBalance());
                }

                @Override
                public String buildSuccessResult(String accountId, Account account, double amount) {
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
                    return sb.toString();
                }

                @Override
                public String getLogSuccessMessage(String accountId, double amount) {
                    return "取款成功: 账户" + accountId + ", 金额: " + amount;
                }

                @Override
                public Account queryAccount(String accountId) {
                    return parent.getAccountManager().getAccount(accountId);
                }

                @Override
                public String validateExtra(Account account, double amount) {
                    if (amount > account.getBalance()) {
                        return "余额不足";
                    }
                    return null;
                }

                @Override
                public boolean needConfirm() {
                    return true;
                }

                @Override
                public String getConfirmTitle() {
                    return "确认取款";
                }

                @Override
                public String getConfirmMessage(double amount) {
                    return "确认取款 ¥" + String.format("%.2f", amount) + "？";
                }

                @Override
                public Account executeTransaction(String accountId, double amount, String remark) throws Exception {
                    parent.getAccountManager().withdraw(accountId, amount, remark);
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

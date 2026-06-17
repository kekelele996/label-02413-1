package com.it;

import java.util.logging.Logger;

/**
 * 存款面板
 */
public class DepositPanel extends TransactionPanel {
    private static final Logger LOGGER = Logger.getLogger(DepositPanel.class.getName());

    public DepositPanel(BankSavingsSystem parent) {
        super(parent);
    }

    @Override
    protected String getPageTitle() {
        return "存款";
    }

    @Override
    protected String getFormCardTitle() {
        return "存款信息";
    }

    @Override
    protected String getAmountLabel() {
        return "存款金额 *";
    }

    @Override
    protected String getSubmitButtonText() {
        return "确认存款";
    }

    @Override
    protected String getBalanceLabelPrefix() {
        return "余额: ¥";
    }

    @Override
    protected String getResultBalanceLabel() {
        return "余额";
    }

    @Override
    protected String getAmountMustBePositiveMsg() {
        return "存款金额必须大于0";
    }

    @Override
    protected boolean preTransactionCheck(Account account, double amount) {
        return true;
    }

    @Override
    protected boolean needsConfirm() {
        return false;
    }

    @Override
    protected String getConfirmTitle() {
        return "";
    }

    @Override
    protected String getConfirmMessage(double amount) {
        return "";
    }

    @Override
    protected void executeTransaction(String accountId, double amount, String remark) throws Exception {
        parent.getAccountManager().deposit(accountId, amount, remark);
    }

    @Override
    protected String getDefaultRemark() {
        return "现金存款";
    }

    @Override
    protected String getSuccessTitle() {
        return "存款成功";
    }

    @Override
    protected String getSuccessToast() {
        return "存款成功！";
    }

    @Override
    protected String getFailTitle() {
        return "存款失败";
    }

    @Override
    protected String buildSuccessContent(Account account, double amount) {
        StringBuilder sb = new StringBuilder();
        sb.append("═══════════════════════════════════════\n");
        sb.append("              存款成功\n");
        sb.append("═══════════════════════════════════════\n\n");
        sb.append("  账号:      ").append(account.getAccountId()).append("\n");
        sb.append("  客户姓名:  ").append(account.getCustomerName()).append("\n");
        sb.append("  存款金额:  ¥").append(String.format("%.2f", amount)).append("\n");
        sb.append("  当前余额:  ¥").append(String.format("%.2f", account.getBalance())).append("\n\n");
        sb.append("═══════════════════════════════════════\n");
        return sb.toString();
    }

    @Override
    protected String getTransactionType() {
        return "存款";
    }

    @Override
    protected Logger getLogger() {
        return LOGGER;
    }
}

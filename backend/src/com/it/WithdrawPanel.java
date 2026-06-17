package com.it;

import java.util.logging.Logger;

/**
 * 取款面板
 */
public class WithdrawPanel extends TransactionPanel {
    private static final Logger LOGGER = Logger.getLogger(WithdrawPanel.class.getName());

    public WithdrawPanel(BankSavingsSystem parent) {
        super(parent);
    }

    @Override
    protected void queryAccount() {
        String accountId = accountQueryField.getAccountId();
        if (accountId.isEmpty() || !UIComponents.PATTERN_ACCOUNT.matcher(accountId).matches()) {
            accountQueryField.showError("请输入正确的账号");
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

        accountQueryField.setInfo("✓ " + account.getCustomerName() + " | 可用: ¥" +
                String.format("%.2f", account.getBalance()), UIComponents.SUCCESS);
        resultPanel.showInfo("账户信息", "账号: " + accountId + "\n姓名: " + account.getCustomerName() +
                "\n可用余额: ¥" + String.format("%.2f", account.getBalance()));
    }

    @Override
    protected String getPageTitle() {
        return "取款";
    }

    @Override
    protected String getFormCardTitle() {
        return "取款信息";
    }

    @Override
    protected String getAmountLabel() {
        return "取款金额 *";
    }

    @Override
    protected String getSubmitButtonText() {
        return "确认取款";
    }

    @Override
    protected String getBalanceLabelPrefix() {
        return "可用: ¥";
    }

    @Override
    protected String getResultBalanceLabel() {
        return "可用余额";
    }

    @Override
    protected String getAmountMustBePositiveMsg() {
        return "取款金额必须大于0";
    }

    @Override
    protected boolean preTransactionCheck(Account account, double amount) {
        if (amount > account.getBalance()) {
            UIComponents.Toast.error(this, "余额不足");
            return false;
        }
        return true;
    }

    @Override
    protected boolean needsConfirm() {
        return true;
    }

    @Override
    protected String getConfirmTitle() {
        return "确认取款";
    }

    @Override
    protected String getConfirmMessage(double amount) {
        return "确认取款 ¥" + String.format("%.2f", amount) + "？";
    }

    @Override
    protected void executeTransaction(String accountId, double amount, String remark) throws Exception {
        parent.getAccountManager().withdraw(accountId, amount, remark);
    }

    @Override
    protected String getDefaultRemark() {
        return "现金取款";
    }

    @Override
    protected String getSuccessTitle() {
        return "取款成功";
    }

    @Override
    protected String getSuccessToast() {
        return "取款成功！";
    }

    @Override
    protected String getFailTitle() {
        return "取款失败";
    }

    @Override
    protected String buildSuccessContent(Account account, double amount) {
        StringBuilder sb = new StringBuilder();
        sb.append("═══════════════════════════════════════\n");
        sb.append("              取款成功\n");
        sb.append("═══════════════════════════════════════\n\n");
        sb.append("  账号:      ").append(account.getAccountId()).append("\n");
        sb.append("  客户姓名:  ").append(account.getCustomerName()).append("\n");
        sb.append("  取款金额:  ¥").append(String.format("%.2f", amount)).append("\n");
        sb.append("  剩余余额:  ¥").append(String.format("%.2f", account.getBalance())).append("\n\n");
        sb.append("═══════════════════════════════════════\n");
        sb.append("\n请支付现金: ¥").append(String.format("%.2f", amount));
        return sb.toString();
    }

    @Override
    protected String getTransactionType() {
        return "取款";
    }

    @Override
    protected Logger getLogger() {
        return LOGGER;
    }

    @Override
    protected void onValidationFailed() {
    }
}

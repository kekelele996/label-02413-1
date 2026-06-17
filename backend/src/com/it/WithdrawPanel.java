package com.it;

public class WithdrawPanel extends TransactionPanel {

    public WithdrawPanel(BankSavingsSystem parent) {
        super(parent);
    }

    @Override
    protected String getTransactionType() {
        return "取款";
    }

    @Override
    protected String getDefaultRemark() {
        return "现金取款";
    }

    @Override
    protected String getBalanceLabel() {
        return "可用";
    }

    @Override
    protected String getBalanceDetailLabel() {
        return "可用余额";
    }

    @Override
    protected String getBalanceReceiptLabel() {
        return "剩余余额";
    }

    @Override
    protected void executeTransaction(String accountId, double amount, String remark) throws Exception {
        parent.getAccountManager().withdraw(accountId, amount, remark);
    }

    @Override
    protected boolean performPreSubmitChecks(String accountId, double amount) {
        Account account = parent.getAccountManager().getAccount(accountId);
        if (account == null) {
            UIComponents.Toast.error(this, "账户不存在");
            return false;
        }
        if (amount > account.getBalance()) {
            UIComponents.Toast.error(this, "余额不足");
            return false;
        }
        return UIComponents.ConfirmDialog.show(this, "确认取款", "确认取款 ¥" + String.format("%.2f", amount) + "？");
    }

    @Override
    protected void appendExtraReceiptContent(StringBuilder sb, double amount) {
        sb.append("\n请支付现金: ¥").append(String.format("%.2f", amount));
    }
}

package com.it;

public class DepositPanel extends TransactionPanel {

    public DepositPanel(BankSavingsSystem parent) {
        super(parent);
    }

    @Override
    protected String getTransactionType() {
        return "存款";
    }

    @Override
    protected String getDefaultRemark() {
        return "现金存款";
    }

    @Override
    protected void executeTransaction(String accountId, double amount, String remark) throws Exception {
        parent.getAccountManager().deposit(accountId, amount, remark);
    }
}

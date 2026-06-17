package com.it;

import java.util.logging.Logger;

/**
 * 取款面板
 */
public class WithdrawPanel extends AbstractTransactionPanel {
    private static final Logger LOGGER = Logger.getLogger(WithdrawPanel.class.getName());
    
    public WithdrawPanel(BankSavingsSystem parent) {
        super(parent);
    }
    
    @Override
    protected String getTitle() {
        return "取款";
    }
    
    @Override
    protected String getFormTitle() {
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
        return "可用";
    }
    
    @Override
    protected String getDefaultRemark() {
        return "现金取款";
    }
    
    @Override
    protected String getLogAction() {
        return "取款成功";
    }
    
    @Override
    protected boolean preTransactionCheck(Account account, double amount) {
        if (account == null) {
            UIComponents.Toast.error(this, "账户不存在");
            return false;
        }
        if (amount > account.getBalance()) {
            UIComponents.Toast.error(this, "余额不足");
            return false;
        }
        return true;
    }
    
    @Override
    protected boolean confirmTransaction(double amount) {
        return UIComponents.ConfirmDialog.show(this, "确认取款", "确认取款 ¥" + String.format("%.2f", amount) + "？");
    }
    
    @Override
    protected void executeTransaction(String accountId, double amount, String remark) {
        parent.getAccountManager().withdraw(accountId, amount, remark);
    }
    
    @Override
    protected String buildSuccessContent(String accountId, Account account, double amount) {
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
    protected Logger getLogger() {
        return LOGGER;
    }
}

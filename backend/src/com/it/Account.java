package com.it;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * 账户实体类
 */
public class Account implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String accountId;          // 账户ID
    private String customerName;       // 客户姓名
    private String idCard;             // 身份证号
    private String phone;              // 联系电话
    private String address;            // 地址
    private double balance;            // 余额
    private double interestRate;       // 年利率
    private LocalDateTime createTime;  // 开户时间
    private LocalDateTime lastTransactionTime; // 最后交易时间
    private AccountStatus status;      // 账户状态
    private List<Transaction> transactions; // 交易记录
    
    public enum AccountStatus {
        ACTIVE("正常"),
        FROZEN("冻结"),
        CLOSED("已销户");
        
        private String description;
        
        AccountStatus(String description) {
            this.description = description;
        }
        
        public String getDescription() {
            return description;
        }
    }
    
    public Account(String customerName, String idCard, String phone, String address, double initialDeposit) {
        this.accountId = generateAccountId();
        this.customerName = customerName;
        this.idCard = idCard;
        this.phone = phone;
        this.address = address;
        this.balance = initialDeposit;
        this.interestRate = 0.0225; // 默认年利率2.25%
        this.createTime = LocalDateTime.now();
        this.lastTransactionTime = LocalDateTime.now();
        this.status = AccountStatus.ACTIVE;
        this.transactions = new ArrayList<>();
        
        // 记录开户交易
        addTransaction(Transaction.TransactionType.OPEN_ACCOUNT, initialDeposit, "开户存款");
    }
    
    private String generateAccountId() {
        // 生成6位数字账号
        return String.format("%06d", (int)(Math.random() * 1000000));
    }
    
    public void deposit(double amount, String remark) {
        if (amount <= 0) {
            throw new IllegalArgumentException("存款金额必须大于0");
        }
        if (status != AccountStatus.ACTIVE) {
            throw new IllegalStateException("账户状态异常，无法存款");
        }
        this.balance += amount;
        this.lastTransactionTime = LocalDateTime.now();
        addTransaction(Transaction.TransactionType.DEPOSIT, amount, remark);
    }
    
    public void withdraw(double amount, String remark) {
        if (amount <= 0) {
            throw new IllegalArgumentException("取款金额必须大于0");
        }
        if (status != AccountStatus.ACTIVE) {
            throw new IllegalStateException("账户状态异常，无法取款");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("余额不足");
        }
        this.balance -= amount;
        this.lastTransactionTime = LocalDateTime.now();
        addTransaction(Transaction.TransactionType.WITHDRAW, amount, remark);
    }
    
    public double calculateInterest(int months) {
        if (months <= 0) {
            throw new IllegalArgumentException("计息周期必须大于0");
        }
        // 简单利息计算: 本金 * 年利率 * (月数/12)
        return balance * interestRate * months / 12.0;
    }
    
    public void addInterest(int months) {
        double interest = calculateInterest(months);
        this.balance += interest;
        this.lastTransactionTime = LocalDateTime.now();
        addTransaction(Transaction.TransactionType.INTEREST, interest, months + "个月利息");
    }
    
    public void closeAccount() {
        if (status == AccountStatus.CLOSED) {
            throw new IllegalStateException("账户已销户");
        }
        this.status = AccountStatus.CLOSED;
        this.lastTransactionTime = LocalDateTime.now();
        addTransaction(Transaction.TransactionType.CLOSE_ACCOUNT, balance, "销户结清");
        this.balance = 0;
    }
    
    private void addTransaction(Transaction.TransactionType type, double amount, String remark) {
        transactions.add(new Transaction(type, amount, balance, remark));
    }
    
    // Getters and Setters
    public String getAccountId() { return accountId; }
    public String getCustomerName() { return customerName; }
    public String getIdCard() { return idCard; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
    public double getBalance() { return balance; }
    public double getInterestRate() { return interestRate; }
    public LocalDateTime getCreateTime() { return createTime; }
    public LocalDateTime getLastTransactionTime() { return lastTransactionTime; }
    public AccountStatus getStatus() { return status; }
    public List<Transaction> getTransactions() { return new ArrayList<>(transactions); }
    
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setAddress(String address) { this.address = address; }
    public void setInterestRate(double interestRate) { this.interestRate = interestRate; }
    
    public String getCreateTimeFormatted() {
        return createTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
    
    @Override
    public String toString() {
        return String.format("账号: %s, 姓名: %s, 余额: %.2f, 状态: %s", 
            accountId, customerName, balance, status.getDescription());
    }
}

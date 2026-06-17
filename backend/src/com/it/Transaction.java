package com.it;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 交易记录类
 */
public class Transaction implements Serializable {
    private static final long serialVersionUID = 1L;
    
    public enum TransactionType {
        OPEN_ACCOUNT("开户"),
        DEPOSIT("存款"),
        WITHDRAW("取款"),
        INTEREST("利息"),
        CLOSE_ACCOUNT("销户");
        
        private String description;
        
        TransactionType(String description) {
            this.description = description;
        }
        
        public String getDescription() {
            return description;
        }
    }
    
    private String transactionId;
    private TransactionType type;
    private double amount;
    private double balanceAfter;
    private LocalDateTime transactionTime;
    private String remark;
    
    public Transaction(TransactionType type, double amount, double balanceAfter, String remark) {
        this.transactionId = generateTransactionId();
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.transactionTime = LocalDateTime.now();
        this.remark = remark;
    }
    
    private String generateTransactionId() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS")) 
            + String.format("%04d", (int)(Math.random() * 10000));
    }
    
    // Getters
    public String getTransactionId() { return transactionId; }
    public TransactionType getType() { return type; }
    public double getAmount() { return amount; }
    public double getBalanceAfter() { return balanceAfter; }
    public LocalDateTime getTransactionTime() { return transactionTime; }
    public String getRemark() { return remark; }
    
    public String getTransactionTimeFormatted() {
        return transactionTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
    
    @Override
    public String toString() {
        return String.format("[%s] %s: %.2f, 余额: %.2f, 备注: %s",
            getTransactionTimeFormatted(), type.getDescription(), amount, balanceAfter, remark);
    }
}

package com.it;

import java.io.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * 账户管理器
 * 负责账户的增删改查和持久化
 */
public class AccountManager {
    private static final Logger LOGGER = Logger.getLogger(AccountManager.class.getName());
    private static final String DATA_FILE = "accounts.dat";
    
    private Map<String, Account> accounts;
    
    public AccountManager() {
        accounts = new ConcurrentHashMap<>();
        loadAccounts();
    }
    
    /**
     * 开户
     */
    public Account openAccount(String customerName, String idCard, String phone, 
                               String address, double initialDeposit) {
        // 验证参数
        if (customerName == null || customerName.trim().isEmpty()) {
            throw new IllegalArgumentException("客户姓名不能为空");
        }
        if (idCard == null || !isValidIdCard(idCard)) {
            throw new IllegalArgumentException("身份证号格式不正确");
        }
        if (phone == null || !isValidPhone(phone)) {
            throw new IllegalArgumentException("手机号格式不正确");
        }
        if (initialDeposit < 0) {
            throw new IllegalArgumentException("初始存款不能为负数");
        }
        
        // 检查身份证是否已开户
        for (Account acc : accounts.values()) {
            if (acc.getIdCard().equals(idCard) && acc.getStatus() == Account.AccountStatus.ACTIVE) {
                throw new IllegalArgumentException("该身份证已有活跃账户");
            }
        }
        
        Account account = new Account(customerName, idCard, phone, address, initialDeposit);
        accounts.put(account.getAccountId(), account);
        saveAccounts();
        
        LOGGER.info("开户成功: " + account.getAccountId() + ", 客户: " + customerName);
        return account;
    }
    
    /**
     * 存款
     */
    public void deposit(String accountId, double amount, String remark) {
        Account account = getAccount(accountId);
        if (account == null) {
            throw new IllegalArgumentException("账户不存在");
        }
        account.deposit(amount, remark);
        saveAccounts();
        LOGGER.info("存款成功: 账户" + accountId + ", 金额: " + amount);
    }
    
    /**
     * 取款
     */
    public void withdraw(String accountId, double amount, String remark) {
        Account account = getAccount(accountId);
        if (account == null) {
            throw new IllegalArgumentException("账户不存在");
        }
        account.withdraw(amount, remark);
        saveAccounts();
        LOGGER.info("取款成功: 账户" + accountId + ", 金额: " + amount);
    }
    
    /**
     * 查询余额
     */
    public double getBalance(String accountId) {
        Account account = getAccount(accountId);
        if (account == null) {
            throw new IllegalArgumentException("账户不存在");
        }
        return account.getBalance();
    }
    
    /**
     * 计算利息
     */
    public double calculateInterest(String accountId, int months) {
        Account account = getAccount(accountId);
        if (account == null) {
            throw new IllegalArgumentException("账户不存在");
        }
        return account.calculateInterest(months);
    }
    
    /**
     * 结算利息
     */
    public void settleInterest(String accountId, int months) {
        Account account = getAccount(accountId);
        if (account == null) {
            throw new IllegalArgumentException("账户不存在");
        }
        account.addInterest(months);
        saveAccounts();
        LOGGER.info("利息结算成功: 账户" + accountId + ", 周期: " + months + "个月");
    }
    
    /**
     * 销户
     */
    public double closeAccount(String accountId) {
        Account account = getAccount(accountId);
        if (account == null) {
            throw new IllegalArgumentException("账户不存在");
        }
        double finalBalance = account.getBalance();
        account.closeAccount();
        saveAccounts();
        LOGGER.info("销户成功: 账户" + accountId + ", 结清金额: " + finalBalance);
        return finalBalance;
    }
    
    /**
     * 获取账户
     */
    public Account getAccount(String accountId) {
        return accounts.get(accountId);
    }
    
    /**
     * 获取所有账户
     */
    public List<Account> getAllAccounts() {
        return new ArrayList<>(accounts.values());
    }
    
    /**
     * 获取活跃账户
     */
    public List<Account> getActiveAccounts() {
        List<Account> activeAccounts = new ArrayList<>();
        for (Account acc : accounts.values()) {
            if (acc.getStatus() == Account.AccountStatus.ACTIVE) {
                activeAccounts.add(acc);
            }
        }
        return activeAccounts;
    }
    
    /**
     * 根据身份证查询账户
     */
    public Account findByIdCard(String idCard) {
        for (Account acc : accounts.values()) {
            if (acc.getIdCard().equals(idCard) && acc.getStatus() == Account.AccountStatus.ACTIVE) {
                return acc;
            }
        }
        return null;
    }
    
    /**
     * 根据姓名模糊查询
     */
    public List<Account> findByName(String name) {
        List<Account> result = new ArrayList<>();
        for (Account acc : accounts.values()) {
            if (acc.getCustomerName().contains(name)) {
                result.add(acc);
            }
        }
        return result;
    }
    
    private boolean isValidIdCard(String idCard) {
        return idCard != null && idCard.matches("^\\d{17}[\\dXx]$");
    }
    
    private boolean isValidPhone(String phone) {
        return phone != null && phone.matches("^1[3-9]\\d{9}$");
    }
    
    @SuppressWarnings("unchecked")
    private void loadAccounts() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            LOGGER.info("数据文件不存在，创建新的账户存储");
            return;
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            accounts = (Map<String, Account>) ois.readObject();
            LOGGER.info("加载账户数据成功，共 " + accounts.size() + " 个账户");
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "加载账户数据失败", e);
            accounts = new ConcurrentHashMap<>();
        }
    }
    
    private void saveAccounts() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(new HashMap<>(accounts));
            LOGGER.fine("保存账户数据成功");
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "保存账户数据失败", e);
        }
    }
}

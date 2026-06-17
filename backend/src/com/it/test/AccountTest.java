package com.it.test;

import com.it.Account;
import com.it.Transaction;

/**
 * 账户类单元测试
 */
public class AccountTest {
    private static int passed = 0;
    private static int failed = 0;
    
    public static void main(String[] args) {
        System.out.println("========== 账户类单元测试 ==========\n");
        
        testAccountCreation();
        testDeposit();
        testWithdraw();
        testCalculateInterest();
        testCloseAccount();
        testTransactionHistory();
        
        System.out.println("\n========== 测试结果 ==========");
        System.out.println("通过: " + passed);
        System.out.println("失败: " + failed);
        System.out.println("总计: " + (passed + failed));
        
        System.exit(failed > 0 ? 1 : 0);
    }
    
    private static void testAccountCreation() {
        System.out.println("--- 测试账户创建 ---");
        
        try {
            Account account = new Account("张三", "110101199001011234", "13800138000", "北京市", 1000);
            
            assertEqual("客户姓名", "张三", account.getCustomerName());
            assertEqual("身份证号", "110101199001011234", account.getIdCard());
            assertEqual("联系电话", "13800138000", account.getPhone());
            assertEqual("初始余额", 1000.0, account.getBalance());
            assertEqual("账户状态", Account.AccountStatus.ACTIVE, account.getStatus());
            assertNotNull("账户ID", account.getAccountId());
            
            System.out.println("✓ 账户创建测试通过\n");
        } catch (Exception e) {
            System.out.println("✗ 账户创建测试失败: " + e.getMessage() + "\n");
            failed++;
        }
    }

    private static void testDeposit() {
        System.out.println("--- 测试存款功能 ---");
        
        try {
            Account account = new Account("李四", "110101199002022345", "13900139000", "上海市", 500);
            
            account.deposit(300, "现金存款");
            assertEqual("存款后余额", 800.0, account.getBalance());
            
            account.deposit(200.50, "转账存款");
            assertEqual("再次存款后余额", 1000.50, account.getBalance());
            
            // 测试非法存款
            try {
                account.deposit(-100, "非法存款");
                System.out.println("✗ 应该抛出异常");
                failed++;
            } catch (IllegalArgumentException e) {
                System.out.println("✓ 正确拒绝负数存款");
                passed++;
            }
            
            System.out.println("✓ 存款功能测试通过\n");
        } catch (Exception e) {
            System.out.println("✗ 存款功能测试失败: " + e.getMessage() + "\n");
            failed++;
        }
    }
    
    private static void testWithdraw() {
        System.out.println("--- 测试取款功能 ---");
        
        try {
            Account account = new Account("王五", "110101199003033456", "13700137000", "广州市", 1000);
            
            account.withdraw(300, "现金取款");
            assertEqual("取款后余额", 700.0, account.getBalance());
            
            // 测试余额不足
            try {
                account.withdraw(1000, "超额取款");
                System.out.println("✗ 应该抛出余额不足异常");
                failed++;
            } catch (IllegalArgumentException e) {
                System.out.println("✓ 正确拒绝超额取款");
                passed++;
            }
            
            // 测试非法取款
            try {
                account.withdraw(-100, "非法取款");
                System.out.println("✗ 应该抛出异常");
                failed++;
            } catch (IllegalArgumentException e) {
                System.out.println("✓ 正确拒绝负数取款");
                passed++;
            }
            
            System.out.println("✓ 取款功能测试通过\n");
        } catch (Exception e) {
            System.out.println("✗ 取款功能测试失败: " + e.getMessage() + "\n");
            failed++;
        }
    }
    
    private static void testCalculateInterest() {
        System.out.println("--- 测试利息计算 ---");
        
        try {
            Account account = new Account("赵六", "110101199004044567", "13600136000", "深圳市", 10000);
            
            // 默认年利率2.25%，12个月利息 = 10000 * 0.0225 * 1 = 225
            double interest12 = account.calculateInterest(12);
            assertEqual("12个月利息", 225.0, interest12);
            
            // 6个月利息 = 10000 * 0.0225 * 0.5 = 112.5
            double interest6 = account.calculateInterest(6);
            assertEqual("6个月利息", 112.5, interest6);
            
            // 测试结算利息
            account.addInterest(12);
            assertEqual("结算后余额", 10225.0, account.getBalance());
            
            System.out.println("✓ 利息计算测试通过\n");
        } catch (Exception e) {
            System.out.println("✗ 利息计算测试失败: " + e.getMessage() + "\n");
            failed++;
        }
    }
    
    private static void testCloseAccount() {
        System.out.println("--- 测试销户功能 ---");
        
        try {
            Account account = new Account("钱七", "110101199005055678", "13500135000", "杭州市", 500);
            
            account.closeAccount();
            assertEqual("销户后状态", Account.AccountStatus.CLOSED, account.getStatus());
            assertEqual("销户后余额", 0.0, account.getBalance());
            
            // 测试重复销户
            try {
                account.closeAccount();
                System.out.println("✗ 应该抛出异常");
                failed++;
            } catch (IllegalStateException e) {
                System.out.println("✓ 正确拒绝重复销户");
                passed++;
            }
            
            System.out.println("✓ 销户功能测试通过\n");
        } catch (Exception e) {
            System.out.println("✗ 销户功能测试失败: " + e.getMessage() + "\n");
            failed++;
        }
    }
    
    private static void testTransactionHistory() {
        System.out.println("--- 测试交易记录 ---");
        
        try {
            Account account = new Account("孙八", "110101199006066789", "13400134000", "南京市", 1000);
            
            account.deposit(500, "存款1");
            account.withdraw(200, "取款1");
            account.addInterest(6);
            
            // 应该有4条记录: 开户、存款、取款、利息
            assertEqual("交易记录数", 4, account.getTransactions().size());
            
            Transaction firstTx = account.getTransactions().get(0);
            assertEqual("首条记录类型", Transaction.TransactionType.OPEN_ACCOUNT, firstTx.getType());
            
            System.out.println("✓ 交易记录测试通过\n");
        } catch (Exception e) {
            System.out.println("✗ 交易记录测试失败: " + e.getMessage() + "\n");
            failed++;
        }
    }
    
    private static void assertEqual(String name, Object expected, Object actual) {
        if (expected.equals(actual)) {
            System.out.println("  ✓ " + name + ": " + actual);
            passed++;
        } else {
            System.out.println("  ✗ " + name + ": 期望 " + expected + ", 实际 " + actual);
            failed++;
        }
    }
    
    private static void assertNotNull(String name, Object value) {
        if (value != null) {
            System.out.println("  ✓ " + name + ": 非空");
            passed++;
        } else {
            System.out.println("  ✗ " + name + ": 为空");
            failed++;
        }
    }
}

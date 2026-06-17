package com.it.test;

import com.it.Account;
import com.it.AccountManager;

/**
 * 账户管理器单元测试
 */
public class AccountManagerTest {
    private static int passed = 0;
    private static int failed = 0;
    
    public static void main(String[] args) {
        System.out.println("========== 账户管理器单元测试 ==========\n");
        
        testOpenAccount();
        testDepositAndWithdraw();
        testQueryFunctions();
        testCloseAccount();
        testValidation();
        
        System.out.println("\n========== 测试结果 ==========");
        System.out.println("通过: " + passed);
        System.out.println("失败: " + failed);
        System.out.println("总计: " + (passed + failed));
        
        System.exit(failed > 0 ? 1 : 0);
    }
    
    private static void testOpenAccount() {
        System.out.println("--- 测试开户功能 ---");
        
        try {
            AccountManager manager = new AccountManager();
            
            Account account = manager.openAccount("测试用户1", "110101199901011111", "13800000001", "测试地址", 1000);
            
            assertNotNull("账户对象", account);
            assertEqual("客户姓名", "测试用户1", account.getCustomerName());
            assertEqual("初始余额", 1000.0, account.getBalance());
            
            System.out.println("✓ 开户功能测试通过\n");
        } catch (Exception e) {
            System.out.println("✗ 开户功能测试失败: " + e.getMessage() + "\n");
            failed++;
        }
    }

    private static void testDepositAndWithdraw() {
        System.out.println("--- 测试存取款功能 ---");
        
        try {
            AccountManager manager = new AccountManager();
            Account account = manager.openAccount("测试用户2", "110101199902022222", "13800000002", "测试地址", 500);
            String accountId = account.getAccountId();
            
            manager.deposit(accountId, 300, "测试存款");
            assertEqual("存款后余额", 800.0, manager.getBalance(accountId));
            
            manager.withdraw(accountId, 200, "测试取款");
            assertEqual("取款后余额", 600.0, manager.getBalance(accountId));
            
            System.out.println("✓ 存取款功能测试通过\n");
        } catch (Exception e) {
            System.out.println("✗ 存取款功能测试失败: " + e.getMessage() + "\n");
            failed++;
        }
    }
    
    private static void testQueryFunctions() {
        System.out.println("--- 测试查询功能 ---");
        
        try {
            AccountManager manager = new AccountManager();
            Account account = manager.openAccount("查询测试", "110101199903033333", "13800000003", "测试地址", 1000);
            String accountId = account.getAccountId();
            
            // 按账号查询
            Account found = manager.getAccount(accountId);
            assertNotNull("按账号查询", found);
            
            // 按身份证查询
            Account foundByIdCard = manager.findByIdCard("110101199903033333");
            assertNotNull("按身份证查询", foundByIdCard);
            
            // 按姓名查询
            var foundByName = manager.findByName("查询");
            assertTrue("按姓名查询", foundByName.size() > 0);
            
            System.out.println("✓ 查询功能测试通过\n");
        } catch (Exception e) {
            System.out.println("✗ 查询功能测试失败: " + e.getMessage() + "\n");
            failed++;
        }
    }
    
    private static void testCloseAccount() {
        System.out.println("--- 测试销户功能 ---");
        
        try {
            AccountManager manager = new AccountManager();
            Account account = manager.openAccount("销户测试", "110101199904044444", "13800000004", "测试地址", 500);
            String accountId = account.getAccountId();
            
            double finalBalance = manager.closeAccount(accountId);
            assertEqual("结清金额", 500.0, finalBalance);
            
            Account closed = manager.getAccount(accountId);
            assertEqual("销户后状态", Account.AccountStatus.CLOSED, closed.getStatus());
            
            System.out.println("✓ 销户功能测试通过\n");
        } catch (Exception e) {
            System.out.println("✗ 销户功能测试失败: " + e.getMessage() + "\n");
            failed++;
        }
    }
    
    private static void testValidation() {
        System.out.println("--- 测试参数验证 ---");
        
        AccountManager manager = new AccountManager();
        
        // 测试空姓名
        try {
            manager.openAccount("", "110101199905055555", "13800000005", "测试", 100);
            System.out.println("  ✗ 应该拒绝空姓名");
            failed++;
        } catch (IllegalArgumentException e) {
            System.out.println("  ✓ 正确拒绝空姓名");
            passed++;
        }
        
        // 测试无效身份证
        try {
            manager.openAccount("测试", "123456", "13800000006", "测试", 100);
            System.out.println("  ✗ 应该拒绝无效身份证");
            failed++;
        } catch (IllegalArgumentException e) {
            System.out.println("  ✓ 正确拒绝无效身份证");
            passed++;
        }
        
        // 测试无效手机号
        try {
            manager.openAccount("测试", "110101199906066666", "12345", "测试", 100);
            System.out.println("  ✗ 应该拒绝无效手机号");
            failed++;
        } catch (IllegalArgumentException e) {
            System.out.println("  ✓ 正确拒绝无效手机号");
            passed++;
        }
        
        System.out.println("✓ 参数验证测试通过\n");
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
    
    private static void assertTrue(String name, boolean condition) {
        if (condition) {
            System.out.println("  ✓ " + name);
            passed++;
        } else {
            System.out.println("  ✗ " + name);
            failed++;
        }
    }
}

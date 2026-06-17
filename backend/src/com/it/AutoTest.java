package com.it;

import javax.swing.*;

public class AutoTest {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BankSavingsSystem system = new BankSavingsSystem();
            system.setVisible(true);
            
            // 延迟后自动登录并测试开户
            Timer timer = new Timer(2000, e -> {
                system.showMainPanel("admin");
                
                // 再延迟2秒后测试开户
                Timer testTimer = new Timer(2000, evt -> {
                    try {
                        // 测试开户
                        Account acc = system.getAccountManager().openAccount(
                            "张三", "110101199001011234", "13800138000", "北京市朝阳区", 1000.0
                        );
                        System.out.println("开户成功！账号: " + acc.getAccountId());
                        
                        // 测试存款
                        system.getAccountManager().deposit(acc.getAccountId(), 500.0, "现金存款");
                        System.out.println("存款成功！余额: " + acc.getBalance());
                        
                        // 测试取款
                        system.getAccountManager().withdraw(acc.getAccountId(), 200.0, "现金取款");
                        System.out.println("取款成功！余额: " + acc.getBalance());
                        
                        // 测试计息
                        double interest = system.getAccountManager().calculateInterest(acc.getAccountId(), 12);
                        System.out.println("12个月利息: " + interest);
                        
                        // 测试查询
                        Account found = system.getAccountManager().getAccount(acc.getAccountId());
                        System.out.println("查询账户: " + found.getCustomerName() + ", 余额: " + found.getBalance());
                        
                        System.out.println("\n=== 所有功能测试通过！===");
                    } catch (Exception ex) {
                        System.err.println("测试失败: " + ex.getMessage());
                        ex.printStackTrace();
                    }
                });
                testTimer.setRepeats(false);
                testTimer.start();
            });
            timer.setRepeats(false);
            timer.start();
        });
    }
}

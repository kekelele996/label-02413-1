package com.it;

import javax.swing.*;
import java.awt.*;
import java.util.logging.Logger;

/**
 * 开户面板
 */
public class OpenAccountPanel extends JPanel {
    private static final Logger LOGGER = Logger.getLogger(OpenAccountPanel.class.getName());
    
    private BankSavingsSystem parent;
    private JTextField nameField;
    private JTextField idCardField;
    private JTextField phoneField;
    private JTextField addressField;
    private JTextField depositField;
    private JLabel nameError, idCardError, phoneError, depositError;
    private UIComponents.ResultPanel resultPanel;
    
    private static final int FIELD_WIDTH = 400;
    
    public OpenAccountPanel(BankSavingsSystem parent) {
        this.parent = parent;
        initUI();
    }
    
    private void initUI() {
        setLayout(new BorderLayout(0, 16));
        setBackground(UIComponents.BG_PAGE);
        
        add(UIComponents.createTitleLabel("开户"), BorderLayout.NORTH);
        
        // 主内容区 - 左右分栏
        JPanel mainContent = new JPanel(new GridLayout(1, 2, 20, 0));
        mainContent.setOpaque(false);
        
        mainContent.add(createFormCard());
        mainContent.add(createResultCard());
        
        add(mainContent, BorderLayout.CENTER);
    }
    
    private JPanel createFormCard() {
        JPanel card = UIComponents.createCard(20);
        card.setLayout(new BorderLayout());
        
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setOpaque(false);
        
        // 标题
        JLabel headerLabel = new JLabel("客户信息");
        headerLabel.setFont(UIComponents.FONT_SUBTITLE);
        headerLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(headerLabel);
        formPanel.add(Box.createVerticalStrut(4));
        
        JLabel descLabel = new JLabel("请填写新客户的基本信息，带 * 为必填项");
        descLabel.setFont(UIComponents.FONT_SMALL);
        descLabel.setForeground(UIComponents.TEXT_SECONDARY);
        descLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(descLabel);
        formPanel.add(Box.createVerticalStrut(12));
        
        JSeparator sep = new JSeparator();
        sep.setAlignmentX(Component.LEFT_ALIGNMENT);
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        formPanel.add(sep);
        formPanel.add(Box.createVerticalStrut(16));
        
        // 客户姓名
        formPanel.add(createFormRow("客户姓名 *", nameField = createTextField(FIELD_WIDTH), nameError = createErrorLabel()));
        formPanel.add(Box.createVerticalStrut(10));
        
        // 身份证号
        formPanel.add(createFormRow("身份证号 *", idCardField = createTextField(FIELD_WIDTH), idCardError = createErrorLabel()));
        formPanel.add(Box.createVerticalStrut(10));
        
        // 联系电话
        formPanel.add(createFormRow("联系电话 *", phoneField = createTextField(FIELD_WIDTH), phoneError = createErrorLabel()));
        formPanel.add(Box.createVerticalStrut(10));
        
        // 联系地址
        JLabel addrErrorPlaceholder = new JLabel(" ");
        addrErrorPlaceholder.setFont(UIComponents.FONT_SMALL);
        addrErrorPlaceholder.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(createFormRow("联系地址", addressField = createTextField(FIELD_WIDTH), addrErrorPlaceholder));
        formPanel.add(Box.createVerticalStrut(10));
        
        // 初始存款
        formPanel.add(createFormRow("初始存款", depositField = createTextField(FIELD_WIDTH), depositError = createErrorLabel()));
        formPanel.add(Box.createVerticalStrut(16));
        
        // 按钮
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.X_AXIS));
        buttonPanel.setOpaque(false);
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JButton submitButton = UIComponents.createPrimaryButton("确认开户", 110);
        submitButton.addActionListener(e -> doOpenAccount());
        buttonPanel.add(submitButton);
        buttonPanel.add(Box.createHorizontalStrut(10));
        
        JButton clearButton = UIComponents.createDefaultButton("重置");
        clearButton.addActionListener(e -> clearForm());
        buttonPanel.add(clearButton);
        
        formPanel.add(buttonPanel);
        
        // 放入滚动面板以防内容过多
        JScrollPane scrollPane = new JScrollPane(formPanel);
        scrollPane.setBorder(null);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        
        card.add(scrollPane, BorderLayout.CENTER);
        
        return card;
    }
    
    private JPanel createFormRow(String labelText, JTextField field, JLabel errorLabel) {
        JPanel row = new JPanel();
        row.setLayout(new BoxLayout(row, BoxLayout.Y_AXIS));
        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 68));
        
        JLabel label = new JLabel(labelText);
        label.setFont(UIComponents.FONT_BODY);
        label.setForeground(UIComponents.TEXT_PRIMARY);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.add(label);
        row.add(Box.createVerticalStrut(6));
        
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.add(field);
        row.add(Box.createVerticalStrut(2));
        
        errorLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.add(errorLabel);
        
        return row;
    }
    
    private JTextField createTextField(int width) {
        JTextField field = new JTextField();
        field.setFont(UIComponents.FONT_BODY);
        field.setPreferredSize(new Dimension(width, 38));
        field.setMaximumSize(new Dimension(width, 38));
        field.setMinimumSize(new Dimension(width, 38));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIComponents.BORDER, 1),
            BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
        
        field.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent e) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(UIComponents.PRIMARY, 2),
                    BorderFactory.createEmptyBorder(5, 9, 5, 9)
                ));
            }
            public void focusLost(java.awt.event.FocusEvent e) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(UIComponents.BORDER, 1),
                    BorderFactory.createEmptyBorder(6, 10, 6, 10)
                ));
            }
        });
        
        return field;
    }
    
    private JLabel createErrorLabel() {
        JLabel label = new JLabel(" ");
        label.setFont(UIComponents.FONT_SMALL);
        label.setForeground(UIComponents.ERROR);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }
    
    private JPanel createResultCard() {
        JPanel card = UIComponents.createCard(20);
        card.setLayout(new BorderLayout(0, 12));
        
        JLabel headerLabel = new JLabel("开户结果");
        headerLabel.setFont(UIComponents.FONT_SUBTITLE);
        card.add(headerLabel, BorderLayout.NORTH);
        
        resultPanel = new UIComponents.ResultPanel();
        card.add(resultPanel, BorderLayout.CENTER);
        
        return card;
    }
    
    private boolean validateForm() {
        boolean valid = true;
        
        if (nameField.getText().trim().isEmpty()) {
            nameError.setText("请输入客户姓名");
            valid = false;
        } else {
            nameError.setText(" ");
        }
        
        String idCard = idCardField.getText().trim();
        if (idCard.isEmpty()) {
            idCardError.setText("请输入身份证号");
            valid = false;
        } else if (!UIComponents.PATTERN_IDCARD.matcher(idCard).matches()) {
            idCardError.setText("身份证号格式不正确");
            valid = false;
        } else {
            idCardError.setText(" ");
        }
        
        String phone = phoneField.getText().trim();
        if (phone.isEmpty()) {
            phoneError.setText("请输入联系电话");
            valid = false;
        } else if (!UIComponents.PATTERN_PHONE.matcher(phone).matches()) {
            phoneError.setText("手机号格式不正确");
            valid = false;
        } else {
            phoneError.setText(" ");
        }
        
        String deposit = depositField.getText().trim();
        if (!deposit.isEmpty() && !UIComponents.PATTERN_AMOUNT.matcher(deposit).matches()) {
            depositError.setText("金额格式不正确");
            valid = false;
        } else {
            depositError.setText(" ");
        }
        
        return valid;
    }
    
    private void doOpenAccount() {
        if (!validateForm()) {
            UIComponents.Toast.error(this, "请检查表单填写是否正确");
            return;
        }
        
        try {
            String name = nameField.getText().trim();
            String idCard = idCardField.getText().trim();
            String phone = phoneField.getText().trim();
            String address = addressField.getText().trim();
            String depositStr = depositField.getText().trim();
            
            double deposit = depositStr.isEmpty() ? 0 : Double.parseDouble(depositStr);
            
            Account account = parent.getAccountManager().openAccount(name, idCard, phone, address, deposit);
            
            StringBuilder sb = new StringBuilder();
            sb.append("═══════════════════════════════════════\n");
            sb.append("              开户成功\n");
            sb.append("═══════════════════════════════════════\n\n");
            sb.append("  账号:      ").append(account.getAccountId()).append("\n");
            sb.append("  客户姓名:  ").append(account.getCustomerName()).append("\n");
            sb.append("  身份证号:  ").append(account.getIdCard()).append("\n");
            sb.append("  联系电话:  ").append(account.getPhone()).append("\n");
            sb.append("  联系地址:  ").append(account.getAddress().isEmpty() ? "-" : account.getAddress()).append("\n");
            sb.append("  初始存款:  ¥").append(String.format("%.2f", account.getBalance())).append("\n");
            sb.append("  开户时间:  ").append(account.getCreateTimeFormatted()).append("\n\n");
            sb.append("═══════════════════════════════════════\n");
            
            resultPanel.showSuccess("开户成功", sb.toString());
            UIComponents.Toast.success(this, "开户成功！账号: " + account.getAccountId());
            
            LOGGER.info("开户成功: " + account.getAccountId());
            
        } catch (Exception e) {
            resultPanel.showError("开户失败", e.getMessage());
            UIComponents.Toast.error(this, "开户失败: " + e.getMessage());
            LOGGER.severe("开户失败: " + e.getMessage());
        }
    }
    
    private void clearForm() {
        nameField.setText("");
        idCardField.setText("");
        phoneField.setText("");
        addressField.setText("");
        depositField.setText("");
        nameError.setText(" ");
        idCardError.setText(" ");
        phoneError.setText(" ");
        depositError.setText(" ");
        resultPanel.clear();
    }
}

package com.it;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

/**
 * 查询面板
 */
public class QueryPanel extends JPanel {
    private BankSavingsSystem parent;
    private JTextField searchField;
    private JComboBox<String> searchTypeCombo;
    private JTable accountTable;
    private DefaultTableModel tableModel;
    private JTextArea detailArea;
    
    public QueryPanel(BankSavingsSystem parent) {
        this.parent = parent;
        initUI();
    }
    
    private void initUI() {
        setLayout(new BorderLayout(0, 12));
        setBackground(UIComponents.BG_PAGE);
        
        add(UIComponents.createTitleLabel("查询余额"), BorderLayout.NORTH);
        
        JPanel mainContent = new JPanel(new BorderLayout(0, 12));
        mainContent.setOpaque(false);
        
        mainContent.add(createSearchCard(), BorderLayout.NORTH);
        mainContent.add(createContentCard(), BorderLayout.CENTER);
        
        add(mainContent, BorderLayout.CENTER);
    }
    
    private JPanel createSearchCard() {
        JPanel card = UIComponents.createCard(20);
        card.setLayout(new BorderLayout());
        
        // 搜索区域容器
        JPanel searchContainer = new JPanel();
        searchContainer.setLayout(new BoxLayout(searchContainer, BoxLayout.X_AXIS));
        searchContainer.setOpaque(false);
        
        // 搜索图标
        JLabel searchIcon = new JLabel("🔍");
        searchIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 16));
        searchContainer.add(searchIcon);
        searchContainer.add(Box.createHorizontalStrut(12));
        
        // 查询方式下拉框 - Web 风格样式
        searchTypeCombo = new JComboBox<>(new String[]{"按账号查询", "按姓名查询", "按身份证查询"});
        searchTypeCombo.setFont(UIComponents.FONT_BODY);
        searchTypeCombo.setBackground(Color.WHITE);
        searchTypeCombo.setFocusable(false);
        
        // 自定义 UI 实现 Web 风格
        searchTypeCombo.setUI(new javax.swing.plaf.basic.BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                JButton button = new JButton() {
                    @Override
                    public void paint(Graphics g) {
                        Graphics2D g2 = (Graphics2D) g.create();
                        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                        g2.setColor(UIComponents.TEXT_SECONDARY);
                        int x = getWidth() / 2;
                        int y = getHeight() / 2;
                        int[] xPoints = {x - 4, x + 4, x};
                        int[] yPoints = {y - 2, y - 2, y + 3};
                        g2.fillPolygon(xPoints, yPoints, 3);
                        g2.dispose();
                    }
                };
                button.setBorder(BorderFactory.createEmptyBorder());
                button.setContentAreaFilled(false);
                button.setFocusPainted(false);
                button.setPreferredSize(new Dimension(30, 40));
                return button;
            }
            
            @Override
            public void paintCurrentValueBackground(Graphics g, Rectangle bounds, boolean hasFocus) {
                // 不绘制默认背景
            }
        });
        
        // 自定义渲染器
        searchTypeCombo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, 
                    int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                setFont(UIComponents.FONT_BODY);
                if (index == -1) {
                    // 选中显示的项 - 左侧内边距
                    setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 0));
                    setBackground(Color.WHITE);
                    setForeground(UIComponents.TEXT_PRIMARY);
                } else {
                    // 下拉列表项
                    setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));
                    if (isSelected) {
                        setBackground(UIComponents.PRIMARY_BG);
                        setForeground(UIComponents.PRIMARY);
                    } else {
                        setBackground(Color.WHITE);
                        setForeground(UIComponents.TEXT_PRIMARY);
                    }
                }
                return this;
            }
        });
        
        // 包装下拉框以添加边框
        JPanel comboWrapper = new JPanel(new BorderLayout());
        comboWrapper.setBackground(Color.WHITE);
        comboWrapper.setBorder(BorderFactory.createLineBorder(UIComponents.BORDER, 1));
        comboWrapper.setPreferredSize(new Dimension(140, 40));
        comboWrapper.setMaximumSize(new Dimension(140, 40));
        comboWrapper.add(searchTypeCombo, BorderLayout.CENTER);
        comboWrapper.setCursor(new Cursor(Cursor.HAND_CURSOR));
        searchContainer.add(comboWrapper);
        searchContainer.add(Box.createHorizontalStrut(12));
        
        // 搜索输入框 - 更宽更美观
        searchField = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (getText().isEmpty() && !hasFocus()) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(UIComponents.TEXT_PLACEHOLDER);
                    g2.setFont(getFont());
                    g2.drawString("请输入查询关键字...", 12, getHeight() / 2 + 5);
                    g2.dispose();
                }
            }
        };
        searchField.setFont(UIComponents.FONT_BODY);
        searchField.setPreferredSize(new Dimension(280, 40));
        searchField.setMaximumSize(new Dimension(280, 40));
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIComponents.BORDER_LIGHT, 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        searchField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent e) {
                searchField.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(UIComponents.PRIMARY, 2),
                    BorderFactory.createEmptyBorder(7, 11, 7, 11)
                ));
                searchField.repaint();
            }
            public void focusLost(java.awt.event.FocusEvent e) {
                searchField.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(UIComponents.BORDER_LIGHT, 1),
                    BorderFactory.createEmptyBorder(8, 12, 8, 12)
                ));
                searchField.repaint();
            }
        });
        searchField.addActionListener(e -> doSearch());
        searchContainer.add(searchField);
        searchContainer.add(Box.createHorizontalStrut(16));
        
        // 查询按钮
        JButton searchButton = UIComponents.createPrimaryButton("查询", 90);
        searchButton.setPreferredSize(new Dimension(90, 40));
        searchButton.setMaximumSize(new Dimension(90, 40));
        searchButton.addActionListener(e -> doSearch());
        searchContainer.add(searchButton);
        searchContainer.add(Box.createHorizontalStrut(10));
        
        // 显示全部按钮
        JButton listAllButton = UIComponents.createDefaultButton("显示全部");
        listAllButton.setPreferredSize(new Dimension(100, 40));
        listAllButton.setMaximumSize(new Dimension(100, 40));
        listAllButton.addActionListener(e -> listAllAccounts());
        searchContainer.add(listAllButton);
        
        searchContainer.add(Box.createHorizontalGlue());
        
        card.add(searchContainer, BorderLayout.CENTER);
        
        return card;
    }
    
    private JPanel createContentCard() {
        JPanel card = UIComponents.createCard(20);
        card.setLayout(new BorderLayout(0, 16));
        
        // 表格标题栏 - 垂直居中 + 左侧间距
        JPanel tableTitlePanel = new JPanel(new BorderLayout());
        tableTitlePanel.setOpaque(false);
        tableTitlePanel.setPreferredSize(new Dimension(0, 50));
        JLabel tableTitle = new JLabel("查询结果");
        tableTitle.setFont(UIComponents.FONT_SUBTITLE);
        tableTitle.setForeground(UIComponents.TEXT_PRIMARY);
        tableTitle.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 0));
        tableTitlePanel.add(tableTitle, BorderLayout.CENTER);
        
        // 表格
        String[] columns = {"账号", "客户姓名", "身份证号", "余额", "状态", "开户时间"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        
        accountTable = new JTable(tableModel);
        accountTable.setFont(UIComponents.FONT_BODY);
        accountTable.setRowHeight(52);
        accountTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        accountTable.setShowGrid(false);
        accountTable.setIntercellSpacing(new Dimension(0, 0));
        accountTable.setSelectionBackground(UIComponents.PRIMARY_BG);
        accountTable.setSelectionForeground(UIComponents.TEXT_PRIMARY);
        accountTable.setBackground(Color.WHITE);
        accountTable.setFillsViewportHeight(true);
        
        // 表头样式
        JTableHeader header = accountTable.getTableHeader();
        header.setFont(UIComponents.FONT_BODY_BOLD);
        header.setBackground(new Color(245, 247, 250));
        header.setForeground(UIComponents.TEXT_SECONDARY);
        header.setPreferredSize(new Dimension(0, 50));
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, UIComponents.BORDER_LIGHT));
        header.setReorderingAllowed(false);
        
        // 表头渲染器 - 垂直居中 + 左侧间距
        header.setDefaultRenderer(new TableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                JPanel panel = new JPanel(new BorderLayout());
                panel.setBackground(new Color(245, 247, 250));
                panel.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 1, 0, UIComponents.BORDER_LIGHT),
                    BorderFactory.createEmptyBorder(0, 16, 0, 12)
                ));
                
                JLabel label = new JLabel(value != null ? value.toString() : "");
                label.setFont(UIComponents.FONT_BODY_BOLD);
                label.setForeground(UIComponents.TEXT_SECONDARY);
                label.setHorizontalAlignment(column == 3 ? SwingConstants.RIGHT : SwingConstants.LEFT);
                label.setVerticalAlignment(SwingConstants.CENTER);
                
                panel.add(label, BorderLayout.CENTER);
                return panel;
            }
        });
        
        // 自定义单元格渲染器 - 斑马纹 + 垂直居中
        accountTable.setDefaultRenderer(Object.class, new TableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, 
                    boolean isSelected, boolean hasFocus, int row, int column) {
                JPanel panel = new JPanel(new BorderLayout());
                panel.setBorder(BorderFactory.createEmptyBorder(0, 16, 0, 12));
                
                if (isSelected) {
                    panel.setBackground(UIComponents.PRIMARY_BG);
                } else {
                    panel.setBackground(row % 2 == 0 ? Color.WHITE : new Color(250, 251, 253));
                }
                
                JLabel label = new JLabel(value != null ? value.toString() : "");
                label.setFont(UIComponents.FONT_BODY);
                label.setForeground(UIComponents.TEXT_PRIMARY);
                label.setHorizontalAlignment(column == 3 ? SwingConstants.RIGHT : SwingConstants.LEFT);
                label.setVerticalAlignment(SwingConstants.CENTER);
                
                // 状态列特殊样式
                if (column == 4 && value != null) {
                    String status = value.toString();
                    if ("正常".equals(status)) {
                        label.setForeground(UIComponents.SUCCESS);
                    } else if ("已销户".equals(status)) {
                        label.setForeground(UIComponents.TEXT_DISABLED);
                    } else if ("冻结".equals(status)) {
                        label.setForeground(UIComponents.ERROR);
                    }
                }
                
                // 余额列加粗
                if (column == 3) {
                    label.setFont(UIComponents.FONT_BODY_BOLD);
                }
                
                panel.add(label, BorderLayout.CENTER);
                return panel;
            }
        });
        
        // 设置列宽
        accountTable.getColumnModel().getColumn(0).setPreferredWidth(100);
        accountTable.getColumnModel().getColumn(1).setPreferredWidth(100);
        accountTable.getColumnModel().getColumn(2).setPreferredWidth(180);
        accountTable.getColumnModel().getColumn(3).setPreferredWidth(120);
        accountTable.getColumnModel().getColumn(4).setPreferredWidth(80);
        accountTable.getColumnModel().getColumn(5).setPreferredWidth(160);
        
        accountTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) showSelectedAccountDetail();
        });
        
        JScrollPane tableScroll = new JScrollPane(accountTable);
        tableScroll.setBorder(BorderFactory.createLineBorder(UIComponents.BORDER_LIGHT));
        tableScroll.getViewport().setBackground(Color.WHITE);
        tableScroll.setPreferredSize(new Dimension(0, 280));
        
        JPanel tableWrapper = new JPanel(new BorderLayout(0, 0));
        tableWrapper.setOpaque(false);
        tableWrapper.add(tableTitlePanel, BorderLayout.NORTH);
        tableWrapper.add(tableScroll, BorderLayout.CENTER);
        
        // 详情区
        JPanel detailPanel = new JPanel(new BorderLayout(0, 0));
        detailPanel.setOpaque(false);
        
        JPanel detailTitlePanel = new JPanel(new BorderLayout());
        detailTitlePanel.setOpaque(false);
        detailTitlePanel.setPreferredSize(new Dimension(0, 50));
        JLabel detailTitle = new JLabel("账户详情");
        detailTitle.setFont(UIComponents.FONT_SUBTITLE);
        detailTitle.setForeground(UIComponents.TEXT_PRIMARY);
        detailTitle.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 0));
        detailTitlePanel.add(detailTitle, BorderLayout.CENTER);
        detailPanel.add(detailTitlePanel, BorderLayout.NORTH);
        
        detailArea = new JTextArea();
        detailArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        detailArea.setTabSize(8);
        detailArea.setEditable(false);
        detailArea.setLineWrap(true);
        detailArea.setWrapStyleWord(true);
        detailArea.setBackground(new Color(248, 249, 252));
        detailArea.setForeground(UIComponents.TEXT_PLACEHOLDER);
        detailArea.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        detailArea.setText("请在上方表格中选择一个账户查看详细信息...");
        
        JScrollPane detailScroll = new JScrollPane(detailArea);
        detailScroll.setBorder(BorderFactory.createLineBorder(UIComponents.BORDER_LIGHT));
        detailScroll.setPreferredSize(new Dimension(0, 180));
        
        detailPanel.add(detailScroll, BorderLayout.CENTER);
        
        // 使用分割面板
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, tableWrapper, detailPanel);
        splitPane.setDividerLocation(300);
        splitPane.setResizeWeight(0.6);
        splitPane.setBorder(null);
        splitPane.setDividerSize(10);
        splitPane.setUI(new javax.swing.plaf.basic.BasicSplitPaneUI() {
            @Override
            public javax.swing.plaf.basic.BasicSplitPaneDivider createDefaultDivider() {
                return new javax.swing.plaf.basic.BasicSplitPaneDivider(this) {
                    @Override
                    public void paint(Graphics g) {
                        g.setColor(UIComponents.BG_PAGE);
                        g.fillRect(0, 0, getWidth(), getHeight());
                    }
                };
            }
        });
        
        card.add(splitPane, BorderLayout.CENTER);
        
        return card;
    }
    
    private void doSearch() {
        String keyword = searchField.getText().trim();
        if (keyword.isEmpty()) {
            UIComponents.Toast.warning(this, "请输入查询关键字");
            return;
        }
        
        tableModel.setRowCount(0);
        int searchType = searchTypeCombo.getSelectedIndex();
        
        try {
            if (searchType == 0) {
                Account account = parent.getAccountManager().getAccount(keyword);
                if (account != null) {
                    addAccountToTable(account);
                    UIComponents.Toast.success(this, "查询到 1 条记录");
                } else {
                    UIComponents.Toast.warning(this, "未找到账号: " + keyword);
                }
            } else if (searchType == 1) {
                List<Account> accounts = parent.getAccountManager().findByName(keyword);
                if (accounts.isEmpty()) {
                    UIComponents.Toast.warning(this, "未找到");
                } else {
                    for (Account acc : accounts) addAccountToTable(acc);
                    UIComponents.Toast.success(this, "查询到 " + accounts.size() + " 条记录");
                }
            } else {
                Account account = parent.getAccountManager().findByIdCard(keyword);
                if (account != null) {
                    addAccountToTable(account);
                    UIComponents.Toast.success(this, "查询到 1 条记录");
                } else {
                    UIComponents.Toast.warning(this, "未找到");
                }
            }
        } catch (Exception e) {
            UIComponents.Toast.error(this, "查询失败: " + e.getMessage());
        }
    }
    
    private void listAllAccounts() {
        tableModel.setRowCount(0);
        List<Account> accounts = parent.getAccountManager().getAllAccounts();
        
        if (accounts.isEmpty()) {
            UIComponents.Toast.info(this, "暂无账户数据");
            return;
        }
        
        for (Account acc : accounts) addAccountToTable(acc);
        UIComponents.Toast.success(this, "共 " + accounts.size() + " 个账户");
    }
    
    private void addAccountToTable(Account account) {
        tableModel.addRow(new Object[]{
            account.getAccountId(),
            account.getCustomerName(),
            account.getIdCard(),
            "¥" + String.format("%,.2f", account.getBalance()),
            account.getStatus().getDescription(),
            account.getCreateTimeFormatted()
        });
    }
    
    private void showSelectedAccountDetail() {
        int selectedRow = accountTable.getSelectedRow();
        if (selectedRow < 0) return;
        
        String accountId = (String) tableModel.getValueAt(selectedRow, 0);
        Account account = parent.getAccountManager().getAccount(accountId);
        if (account == null) return;
        
        StringBuilder sb = new StringBuilder();
        sb.append("═══════════════════════════════════════════════════════════\n");
        sb.append("                        账户详细信息\n");
        sb.append("═══════════════════════════════════════════════════════════\n\n");
        sb.append("  账　　号：  ").append(account.getAccountId()).append("\n");
        sb.append("  客户姓名：  ").append(account.getCustomerName()).append("\n");
        sb.append("  身份证号：  ").append(account.getIdCard()).append("\n");
        sb.append("  联系电话：  ").append(account.getPhone()).append("\n");
        sb.append("  联系地址：  ").append(account.getAddress().isEmpty() ? "-" : account.getAddress()).append("\n");
        sb.append("  当前余额：  ¥").append(String.format("%,.2f", account.getBalance())).append("\n");
        sb.append("  年化利率：  ").append(String.format("%.2f%%", account.getInterestRate() * 100)).append("\n");
        sb.append("  账户状态：  ").append(account.getStatus().getDescription()).append("\n");
        sb.append("  开户时间：  ").append(account.getCreateTimeFormatted()).append("\n\n");
        
        sb.append("───────────────────────────────────────────────────────────\n");
        sb.append("                      交易记录 (最近10条)\n");
        sb.append("───────────────────────────────────────────────────────────\n\n");
        
        List<Transaction> transactions = account.getTransactions();
        if (transactions.isEmpty()) {
            sb.append("  暂无交易记录\n");
        } else {
            int start = Math.max(0, transactions.size() - 10);
            for (int i = transactions.size() - 1; i >= start; i--) {
                Transaction t = transactions.get(i);
                sb.append(String.format("  %s | %-6s | %12s | 余额: %12s\n",
                    t.getTransactionTimeFormatted(),
                    t.getType().getDescription(),
                    "¥" + String.format("%,.2f", t.getAmount()),
                    "¥" + String.format("%,.2f", t.getBalanceAfter())));
            }
        }
        
        detailArea.setText(sb.toString());
        detailArea.setForeground(UIComponents.TEXT_PRIMARY);
        detailArea.setCaretPosition(0);
    }
}

package com.it;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.util.regex.Pattern;

/**
 * 现代化UI组件库 - 银行级专业设计
 */
public class UIComponents {
    
    // ==================== 色彩系统 ====================
    public static final Color PRIMARY = new Color(22, 119, 255);
    public static final Color PRIMARY_LIGHT = new Color(64, 150, 255);
    public static final Color PRIMARY_DARK = new Color(0, 87, 217);
    public static final Color PRIMARY_BG = new Color(230, 244, 255);
    
    public static final Color SUCCESS = new Color(52, 199, 89);
    public static final Color SUCCESS_BG = new Color(237, 250, 241);
    public static final Color WARNING = new Color(255, 149, 0);
    public static final Color WARNING_BG = new Color(255, 248, 232);
    public static final Color ERROR = new Color(255, 59, 48);
    public static final Color ERROR_BG = new Color(255, 241, 240);
    public static final Color INFO = new Color(0, 122, 255);
    
    public static final Color TEXT_TITLE = new Color(23, 23, 23);
    public static final Color TEXT_PRIMARY = new Color(51, 51, 51);
    public static final Color TEXT_SECONDARY = new Color(102, 102, 102);
    public static final Color TEXT_PLACEHOLDER = new Color(179, 179, 179);
    public static final Color TEXT_DISABLED = new Color(204, 204, 204);
    
    public static final Color BORDER = new Color(200, 200, 200);
    public static final Color BORDER_LIGHT = new Color(230, 230, 230);
    public static final Color DIVIDER = new Color(238, 238, 238);
    public static final Color BG_PAGE = new Color(245, 247, 250);
    public static final Color BG_CARD = Color.WHITE;
    public static final Color BG_INPUT = new Color(255, 255, 255);
    public static final Color BG_HOVER = new Color(245, 245, 245);
    
    // ==================== 字体系统 ====================
    public static final Font FONT_TITLE_LARGE = new Font("Microsoft YaHei", Font.BOLD, 26);
    public static final Font FONT_TITLE = new Font("Microsoft YaHei", Font.BOLD, 20);
    public static final Font FONT_SUBTITLE = new Font("Microsoft YaHei", Font.BOLD, 16);
    public static final Font FONT_BODY = new Font("Microsoft YaHei", Font.PLAIN, 14);
    public static final Font FONT_BODY_BOLD = new Font("Microsoft YaHei", Font.BOLD, 14);
    public static final Font FONT_SMALL = new Font("Microsoft YaHei", Font.PLAIN, 12);
    public static final Font FONT_TINY = new Font("Microsoft YaHei", Font.PLAIN, 11);
    
    // ==================== 尺寸系统 ====================
    public static final int SPACING_XS = 4;
    public static final int SPACING_SM = 8;
    public static final int SPACING_MD = 16;
    public static final int SPACING_LG = 24;
    public static final int SPACING_XL = 32;
    
    public static final int INPUT_HEIGHT = 40;
    public static final int BUTTON_HEIGHT = 40;
    public static final int CARD_RADIUS = 8;
    public static final int INPUT_RADIUS = 6;
    public static final int BUTTON_RADIUS = 6;
    
    // ==================== 验证正则 ====================
    public static final Pattern PATTERN_IDCARD = Pattern.compile("^\\d{17}[\\dXx]$");
    public static final Pattern PATTERN_PHONE = Pattern.compile("^1[3-9]\\d{9}$");
    public static final Pattern PATTERN_AMOUNT = Pattern.compile("^\\d+(\\.\\d{1,2})?$");
    public static final Pattern PATTERN_ACCOUNT = Pattern.compile("^\\d{6}$");
    public static final Pattern PATTERN_POSITIVE_INT = Pattern.compile("^[1-9]\\d*$");

    // ==================== 主按钮 ====================
    public static JButton createPrimaryButton(String text) {
        JButton btn = new JButton(text) {
            private boolean isHovered = false;
            private boolean isPressed = false;
            
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                Color bgColor = isPressed ? PRIMARY_DARK : (isHovered ? PRIMARY_LIGHT : PRIMARY);
                
                // 绘制阴影
                if (!isPressed) {
                    g2.setColor(new Color(22, 119, 255, 40));
                    g2.fillRoundRect(1, 2, getWidth() - 2, getHeight() - 2, BUTTON_RADIUS, BUTTON_RADIUS);
                }
                
                // 绘制按钮背景
                g2.setColor(bgColor);
                g2.fillRoundRect(0, isPressed ? 1 : 0, getWidth() - 1, getHeight() - 2, BUTTON_RADIUS, BUTTON_RADIUS);
                
                // 绘制文字
                g2.setColor(Color.WHITE);
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                int textX = (getWidth() - fm.stringWidth(getText())) / 2;
                int textY = (getHeight() + fm.getAscent() - fm.getDescent()) / 2 - (isPressed ? 0 : 1);
                g2.drawString(getText(), textX, textY);
                
                g2.dispose();
            }
            
            {
                setContentAreaFilled(false);
                setBorderPainted(false);
                addMouseListener(new MouseAdapter() {
                    public void mouseEntered(MouseEvent e) { isHovered = true; repaint(); }
                    public void mouseExited(MouseEvent e) { isHovered = false; isPressed = false; repaint(); }
                    public void mousePressed(MouseEvent e) { isPressed = true; repaint(); }
                    public void mouseReleased(MouseEvent e) { isPressed = false; repaint(); }
                });
            }
        };
        btn.setFont(FONT_BODY_BOLD);
        btn.setForeground(Color.WHITE);
        btn.setPreferredSize(new Dimension(100, BUTTON_HEIGHT));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setOpaque(false);
        return btn;
    }
    
    public static JButton createPrimaryButton(String text, int width) {
        JButton btn = createPrimaryButton(text);
        btn.setPreferredSize(new Dimension(width, BUTTON_HEIGHT));
        return btn;
    }
    
    // ==================== 默认按钮 ====================
    public static JButton createDefaultButton(String text) {
        JButton btn = new JButton(text) {
            private boolean isHovered = false;
            private boolean isPressed = false;
            
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // 绘制背景
                g2.setColor(isPressed ? BG_HOVER : (isHovered ? new Color(250, 250, 250) : Color.WHITE));
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, BUTTON_RADIUS, BUTTON_RADIUS);
                
                // 绘制边框
                g2.setColor(isHovered ? PRIMARY : BORDER);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, BUTTON_RADIUS, BUTTON_RADIUS);
                
                // 绘制文字
                g2.setColor(isHovered ? PRIMARY : TEXT_PRIMARY);
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                int textX = (getWidth() - fm.stringWidth(getText())) / 2;
                int textY = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(getText(), textX, textY);
                
                g2.dispose();
            }
            
            {
                setContentAreaFilled(false);
                setBorderPainted(false);
                addMouseListener(new MouseAdapter() {
                    public void mouseEntered(MouseEvent e) { isHovered = true; repaint(); }
                    public void mouseExited(MouseEvent e) { isHovered = false; isPressed = false; repaint(); }
                    public void mousePressed(MouseEvent e) { isPressed = true; repaint(); }
                    public void mouseReleased(MouseEvent e) { isPressed = false; repaint(); }
                });
            }
        };
        btn.setFont(FONT_BODY);
        btn.setPreferredSize(new Dimension(100, BUTTON_HEIGHT));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setOpaque(false);
        return btn;
    }
    
    // ==================== 危险按钮 ====================
    public static JButton createDangerButton(String text) {
        final Color errorColor = ERROR;
        JButton btn = new JButton(text) {
            private boolean isHovered = false;
            private boolean isPressed = false;
            
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                Color bgColor = isPressed ? new Color(200, 38, 38) : (isHovered ? new Color(220, 50, 50) : errorColor);
                
                // 绘制阴影
                if (!isPressed) {
                    g2.setColor(new Color(255, 59, 48, 40));
                    g2.fillRoundRect(1, 2, getWidth() - 2, getHeight() - 2, BUTTON_RADIUS, BUTTON_RADIUS);
                }
                
                // 绘制按钮背景
                g2.setColor(bgColor);
                g2.fillRoundRect(0, isPressed ? 1 : 0, getWidth() - 1, getHeight() - 2, BUTTON_RADIUS, BUTTON_RADIUS);
                
                // 绘制文字
                g2.setColor(Color.WHITE);
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                int textX = (getWidth() - fm.stringWidth(getText())) / 2;
                int textY = (getHeight() + fm.getAscent() - fm.getDescent()) / 2 - (isPressed ? 0 : 1);
                g2.drawString(getText(), textX, textY);
                
                g2.dispose();
            }
            
            {
                setContentAreaFilled(false);
                setBorderPainted(false);
                addMouseListener(new MouseAdapter() {
                    public void mouseEntered(MouseEvent e) { isHovered = true; repaint(); }
                    public void mouseExited(MouseEvent e) { isHovered = false; isPressed = false; repaint(); }
                    public void mousePressed(MouseEvent e) { isPressed = true; repaint(); }
                    public void mouseReleased(MouseEvent e) { isPressed = false; repaint(); }
                });
            }
        };
        btn.setFont(FONT_BODY_BOLD);
        btn.setPreferredSize(new Dimension(100, BUTTON_HEIGHT));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setOpaque(false);
        return btn;
    }

    // ==================== 带图标的输入框 ====================
    public static JTextField createIconTextField(String placeholder, String iconText) {
        JTextField field = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                
                // 绘制图标
                g2.setColor(TEXT_PLACEHOLDER);
                g2.setFont(new Font("Arial", Font.PLAIN, 14));
                g2.drawString(iconText, 12, getHeight() / 2 + 5);
                
                // 绘制 placeholder
                if (getText().isEmpty() && !hasFocus()) {
                    g2.setColor(TEXT_PLACEHOLDER);
                    g2.setFont(getFont());
                    g2.drawString(placeholder, 36, getHeight() / 2 + 5);
                }
                g2.dispose();
            }
        };
        field.setFont(FONT_BODY);
        field.setForeground(TEXT_PRIMARY);
        field.setBackground(BG_INPUT);
        field.setPreferredSize(new Dimension(280, INPUT_HEIGHT));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            BorderFactory.createEmptyBorder(6, 36, 6, 12)
        ));
        field.setCaretColor(PRIMARY);
        
        field.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(PRIMARY, 2),
                    BorderFactory.createEmptyBorder(5, 35, 5, 11)
                ));
                field.repaint();
            }
            public void focusLost(FocusEvent e) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(BORDER, 1),
                    BorderFactory.createEmptyBorder(6, 36, 6, 12)
                ));
                field.repaint();
            }
        });
        
        return field;
    }
    
    // ==================== 带图标的密码框 ====================
    public static JPasswordField createIconPasswordField(String placeholder) {
        JPasswordField field = new JPasswordField() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                
                // 绘制锁图标
                g2.setColor(TEXT_PLACEHOLDER);
                g2.setFont(new Font("Arial", Font.PLAIN, 14));
                g2.drawString("🔒", 10, getHeight() / 2 + 5);
                
                // 绘制 placeholder
                if (getPassword().length == 0 && !hasFocus()) {
                    g2.setColor(TEXT_PLACEHOLDER);
                    g2.setFont(getFont());
                    g2.drawString(placeholder, 36, getHeight() / 2 + 5);
                }
                g2.dispose();
            }
        };
        field.setFont(FONT_BODY);
        field.setPreferredSize(new Dimension(280, INPUT_HEIGHT));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            BorderFactory.createEmptyBorder(6, 36, 6, 12)
        ));
        field.setCaretColor(PRIMARY);
        
        field.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(PRIMARY, 2),
                    BorderFactory.createEmptyBorder(5, 35, 5, 11)
                ));
                field.repaint();
            }
            public void focusLost(FocusEvent e) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(BORDER, 1),
                    BorderFactory.createEmptyBorder(6, 36, 6, 12)
                ));
                field.repaint();
            }
        });
        
        return field;
    }

    // ==================== 输入框 ====================
    public static JTextField createTextField(String placeholder) {
        return createTextField(placeholder, 280);
    }
    
    public static JTextField createTextField(String placeholder, int width) {
        JTextField field = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (getText().isEmpty() && !hasFocus()) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                    g2.setColor(TEXT_PLACEHOLDER);
                    g2.setFont(getFont());
                    Insets insets = getInsets();
                    g2.drawString(placeholder, insets.left, getHeight() / 2 + g2.getFontMetrics().getAscent() / 2 - 2);
                    g2.dispose();
                }
            }
        };
        field.setFont(FONT_BODY);
        field.setForeground(TEXT_PRIMARY);
        field.setBackground(BG_INPUT);
        field.setPreferredSize(new Dimension(width, INPUT_HEIGHT));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            BorderFactory.createEmptyBorder(6, 12, 6, 12)
        ));
        field.setCaretColor(PRIMARY);
        
        field.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(PRIMARY, 2),
                    BorderFactory.createEmptyBorder(5, 11, 5, 11)
                ));
                field.repaint();
            }
            public void focusLost(FocusEvent e) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(BORDER, 1),
                    BorderFactory.createEmptyBorder(6, 12, 6, 12)
                ));
                field.repaint();
            }
        });
        
        return field;
    }
    
    // ==================== 简单文本框（无占位符，38px高度） ====================
    public static JTextField createSimpleTextField(int width) {
        JTextField field = new JTextField();
        field.setFont(FONT_BODY);
        field.setPreferredSize(new Dimension(width, 38));
        field.setMaximumSize(new Dimension(width, 38));
        field.setMinimumSize(new Dimension(width, 38));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
        field.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(PRIMARY, 2),
                    BorderFactory.createEmptyBorder(5, 9, 5, 9)
                ));
            }
            public void focusLost(FocusEvent e) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(BORDER, 1),
                    BorderFactory.createEmptyBorder(6, 10, 6, 10)
                ));
            }
        });
        return field;
    }

    // ==================== 错误提示标签 ====================
    public static JLabel createErrorLabel() {
        JLabel label = new JLabel(" ");
        label.setFont(FONT_SMALL);
        label.setForeground(ERROR);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    // ==================== 表单项（标签+输入框+错误提示） ====================
    public static JPanel createFormRow(String labelText, JTextField field, JLabel errorLabel) {
        JPanel row = new JPanel();
        row.setLayout(new BoxLayout(row, BoxLayout.Y_AXIS));
        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));

        JLabel label = new JLabel(labelText);
        label.setFont(FONT_BODY);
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

    // ==================== 密码输入框 ====================
    public static JPasswordField createPasswordField(String placeholder) {
        JPasswordField field = new JPasswordField();
        field.setFont(FONT_BODY);
        field.setPreferredSize(new Dimension(280, INPUT_HEIGHT));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            BorderFactory.createEmptyBorder(6, 12, 6, 12)
        ));
        
        field.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(PRIMARY, 2),
                    BorderFactory.createEmptyBorder(5, 11, 5, 11)
                ));
            }
            public void focusLost(FocusEvent e) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(BORDER, 1),
                    BorderFactory.createEmptyBorder(6, 12, 6, 12)
                ));
            }
        });
        
        return field;
    }


    // ==================== 带验证的表单项 ====================
    public static class FormField extends JPanel {
        private JTextField textField;
        private JLabel errorLabel;
        private Pattern pattern;
        private String errorMessage;
        private boolean required = false;
        
        public FormField(String label, String placeholder, boolean required) {
            this(label, placeholder, required, null, null);
        }
        
        public FormField(String label, String placeholder, boolean required, Pattern pattern, String errorMsg) {
            this.pattern = pattern;
            this.errorMessage = errorMsg;
            this.required = required;
            
            setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
            setOpaque(false);
            
            // 标签
            if (label != null && !label.isEmpty()) {
                JLabel labelComp = new JLabel();
                labelComp.setFont(FONT_BODY);
                labelComp.setForeground(TEXT_PRIMARY);
                labelComp.setAlignmentX(Component.LEFT_ALIGNMENT);
                if (required) {
                    labelComp.setText("<html>" + label + " <font color='#FF3B30'>*</font></html>");
                } else {
                    labelComp.setText(label);
                }
                add(labelComp);
                add(Box.createVerticalStrut(8));
            }
            
            // 输入框
            textField = new JTextField();
            textField.setFont(FONT_BODY);
            textField.setForeground(TEXT_PRIMARY);
            textField.setBackground(BG_INPUT);
            textField.setMaximumSize(new Dimension(Integer.MAX_VALUE, INPUT_HEIGHT));
            textField.setPreferredSize(new Dimension(320, INPUT_HEIGHT));
            textField.setAlignmentX(Component.LEFT_ALIGNMENT);
            textField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1),
                BorderFactory.createEmptyBorder(6, 12, 6, 12)
            ));
            
            textField.addFocusListener(new FocusAdapter() {
                public void focusGained(FocusEvent e) {
                    if (errorLabel.getText().trim().isEmpty()) {
                        textField.setBorder(BorderFactory.createCompoundBorder(
                            BorderFactory.createLineBorder(PRIMARY, 2),
                            BorderFactory.createEmptyBorder(5, 11, 5, 11)
                        ));
                    }
                }
                public void focusLost(FocusEvent e) {
                    validateInput();
                }
            });
            add(textField);
            add(Box.createVerticalStrut(4));
            
            // 错误提示
            errorLabel = new JLabel(" ");
            errorLabel.setFont(FONT_SMALL);
            errorLabel.setForeground(UIComponents.ERROR);
            errorLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            add(errorLabel);
        }
        
        public boolean validateInput() {
            String text = textField.getText().trim();
            
            if (required && text.isEmpty()) {
                showError("此项为必填项");
                return false;
            }
            
            if (!text.isEmpty() && pattern != null && !pattern.matcher(text).matches()) {
                showError(errorMessage);
                return false;
            }
            
            clearError();
            return true;
        }
        
        public void showError(String msg) {
            errorLabel.setText(msg);
            textField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UIComponents.ERROR, 2),
                BorderFactory.createEmptyBorder(5, 11, 5, 11)
            ));
        }
        
        public void clearError() {
            errorLabel.setText(" ");
            textField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1),
                BorderFactory.createEmptyBorder(6, 12, 6, 12)
            ));
        }
        
        public String getText() { return textField.getText().trim(); }
        public void setText(String text) { textField.setText(text); clearError(); }
        public JTextField getTextField() { return textField; }
        public boolean hasError() { return !errorLabel.getText().trim().isEmpty(); }
        
        public void setFieldWidth(int width) {
            textField.setPreferredSize(new Dimension(width, INPUT_HEIGHT));
            textField.setMaximumSize(new Dimension(width, INPUT_HEIGHT));
        }
    }

    // ==================== 卡片面板 ====================
    public static JPanel createCard() {
        return createCard(SPACING_LG);
    }
    
    public static JPanel createCard(int padding) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // 绘制阴影
                g2.setColor(new Color(0, 0, 0, 8));
                g2.fillRoundRect(2, 2, getWidth() - 2, getHeight() - 2, CARD_RADIUS, CARD_RADIUS);
                g2.setColor(new Color(0, 0, 0, 5));
                g2.fillRoundRect(1, 1, getWidth() - 1, getHeight() - 1, CARD_RADIUS, CARD_RADIUS);
                
                // 绘制卡片背景
                g2.setColor(BG_CARD);
                g2.fillRoundRect(0, 0, getWidth() - 3, getHeight() - 3, CARD_RADIUS, CARD_RADIUS);
                
                // 绘制边框
                g2.setColor(BORDER_LIGHT);
                g2.drawRoundRect(0, 0, getWidth() - 4, getHeight() - 4, CARD_RADIUS, CARD_RADIUS);
                
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(padding, padding, padding + 3, padding + 3));
        return card;
    }
    
    // ==================== 分组标题 ====================
    public static JPanel createSectionHeader(String title, String description) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(FONT_SUBTITLE);
        titleLabel.setForeground(TEXT_TITLE);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(titleLabel);
        
        if (description != null && !description.isEmpty()) {
            panel.add(Box.createVerticalStrut(4));
            JLabel descLabel = new JLabel(description);
            descLabel.setFont(FONT_SMALL);
            descLabel.setForeground(TEXT_SECONDARY);
            descLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            panel.add(descLabel);
        }
        
        return panel;
    }
    
    // ==================== 分割线 ====================
    public static JSeparator createDivider() {
        JSeparator sep = new JSeparator();
        sep.setForeground(DIVIDER);
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        return sep;
    }
    
    // ==================== 标签组件 ====================
    public static JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(FONT_BODY);
        label.setForeground(TEXT_PRIMARY);
        return label;
    }
    
    public static JLabel createTitleLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(FONT_TITLE);
        label.setForeground(TEXT_TITLE);
        return label;
    }
    
    public static JLabel createSecondaryLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(FONT_SMALL);
        label.setForeground(TEXT_SECONDARY);
        return label;
    }


    // ==================== Toast 消息提示 ====================
    public static class Toast {
        public enum Type { SUCCESS, ERROR, WARNING, INFO }
        
        public static void show(Component parent, String message, Type type) {
            Window window = SwingUtilities.getWindowAncestor(parent);
            if (window == null) return;
            
            Color bgColor, borderColor, iconColor;
            String icon;
            switch (type) {
                case SUCCESS: bgColor = SUCCESS_BG; borderColor = SUCCESS; iconColor = SUCCESS; icon = "✓"; break;
                case ERROR: bgColor = ERROR_BG; borderColor = ERROR; iconColor = ERROR; icon = "✕"; break;
                case WARNING: bgColor = WARNING_BG; borderColor = WARNING; iconColor = WARNING; icon = "!"; break;
                default: bgColor = PRIMARY_BG; borderColor = PRIMARY; iconColor = PRIMARY; icon = "i";
            }
            
            final Color finalBgColor = bgColor;
            final Color finalBorderColor = borderColor;
            final Color finalIconColor = iconColor;
            
            JDialog dialog = new JDialog(window);
            dialog.setUndecorated(true);
            dialog.setBackground(new Color(0, 0, 0, 0));
            
            JPanel panel = new JPanel(new BorderLayout(12, 0)) {
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    
                    // 绘制阴影
                    g2.setColor(new Color(0, 0, 0, 20));
                    g2.fillRoundRect(2, 3, getWidth() - 4, getHeight() - 4, 8, 8);
                    
                    // 绘制背景
                    g2.setColor(finalBgColor);
                    g2.fillRoundRect(0, 0, getWidth() - 4, getHeight() - 4, 8, 8);
                    
                    // 绘制左侧色条
                    g2.setColor(finalBorderColor);
                    g2.fillRoundRect(0, 0, 4, getHeight() - 4, 4, 4);
                    
                    g2.dispose();
                }
            };
            panel.setOpaque(false);
            panel.setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 22));
            
            // 图标
            JLabel iconLabel = new JLabel(icon);
            iconLabel.setFont(new Font("Arial", Font.BOLD, 16));
            iconLabel.setForeground(finalIconColor);
            panel.add(iconLabel, BorderLayout.WEST);
            
            // 消息
            JLabel msgLabel = new JLabel(message);
            msgLabel.setFont(FONT_BODY);
            msgLabel.setForeground(TEXT_PRIMARY);
            panel.add(msgLabel, BorderLayout.CENTER);
            
            dialog.setContentPane(panel);
            dialog.pack();
            
            int x = window.getX() + (window.getWidth() - dialog.getWidth()) / 2;
            int y = window.getY() + 70;
            dialog.setLocation(x, y);
            dialog.setVisible(true);
            
            // 简单定时关闭，不使用淡出动画（避免 setOpacity 兼容性问题）
            Timer closeTimer = new Timer(2500, e -> dialog.dispose());
            closeTimer.setRepeats(false);
            closeTimer.start();
        }
        
        public static void success(Component parent, String message) { show(parent, message, Type.SUCCESS); }
        public static void error(Component parent, String message) { show(parent, message, Type.ERROR); }
        public static void warning(Component parent, String message) { show(parent, message, Type.WARNING); }
        public static void info(Component parent, String message) { show(parent, message, Type.INFO); }
    }

    // ==================== 确认对话框 ====================
    public static class ConfirmDialog {
        public static boolean show(Component parent, String title, String message) {
            return JOptionPane.showConfirmDialog(parent, message, title, 
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION;
        }
        
        public static boolean showDanger(Component parent, String title, String message) {
            return JOptionPane.showConfirmDialog(parent, message, title, 
                JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE) == JOptionPane.YES_OPTION;
        }
    }

    // ==================== 结果展示面板 ====================
    public static class ResultPanel extends JPanel {
        private JLabel titleLabel;
        private JTextArea contentArea;
        
        public ResultPanel() {
            setLayout(new BorderLayout(0, SPACING_MD));
            setOpaque(false);
            
            titleLabel = new JLabel("操作结果");
            titleLabel.setFont(FONT_SUBTITLE);
            titleLabel.setForeground(TEXT_SECONDARY);
            add(titleLabel, BorderLayout.NORTH);
            
            contentArea = new JTextArea();
            contentArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
            contentArea.setEditable(false);
            contentArea.setLineWrap(true);
            contentArea.setWrapStyleWord(true);
            contentArea.setBackground(new Color(250, 250, 250));
            contentArea.setForeground(TEXT_PLACEHOLDER);
            contentArea.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
            contentArea.setText("请进行操作后查看结果...");
            
            JScrollPane scrollPane = new JScrollPane(contentArea);
            scrollPane.setBorder(BorderFactory.createLineBorder(BORDER_LIGHT, 1));
            add(scrollPane, BorderLayout.CENTER);
        }
        
        public void showSuccess(String title, String content) {
            titleLabel.setText("✓ " + title);
            titleLabel.setForeground(SUCCESS);
            contentArea.setText(content);
            contentArea.setForeground(TEXT_PRIMARY);
            contentArea.setCaretPosition(0);
        }
        
        public void showError(String title, String content) {
            titleLabel.setText("✕ " + title);
            titleLabel.setForeground(UIComponents.ERROR);
            contentArea.setText(content);
            contentArea.setForeground(TEXT_PRIMARY);
            contentArea.setCaretPosition(0);
        }
        
        public void showInfo(String title, String content) {
            titleLabel.setText("i " + title);
            titleLabel.setForeground(PRIMARY);
            contentArea.setText(content);
            contentArea.setForeground(TEXT_PRIMARY);
            contentArea.setCaretPosition(0);
        }
        
        public void clear() {
            titleLabel.setText("操作结果");
            titleLabel.setForeground(TEXT_SECONDARY);
            contentArea.setText("请进行操作后查看结果...");
            contentArea.setForeground(TEXT_PLACEHOLDER);
        }
    }

    // ==================== 账号查询组件 ====================
    public static class AccountQueryPanel extends JPanel {
        private JTextField accountIdField;
        private JLabel accountError;
        private JLabel accountInfoLabel;
        private JButton queryBtn;
        private AccountQueryCallback callback;

        public interface AccountQueryCallback {
            Account queryAccount(String accountId);
            String getBalanceText(Account account);
            String getStatusErrorText();
            void onQuerySuccess(Account account, String accountId);
        }

        public AccountQueryPanel(int fieldWidth, AccountQueryCallback callback) {
            this.callback = callback;
            setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
            setOpaque(false);
            setAlignmentX(Component.LEFT_ALIGNMENT);

            // 账号标签
            JLabel accountLabel = new JLabel("账号 *");
            accountLabel.setFont(FONT_BODY);
            accountLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            add(accountLabel);
            add(Box.createVerticalStrut(6));

            // 账号输入行
            JPanel accountInputRow = new JPanel();
            accountInputRow.setLayout(new BoxLayout(accountInputRow, BoxLayout.X_AXIS));
            accountInputRow.setOpaque(false);
            accountInputRow.setAlignmentX(Component.LEFT_ALIGNMENT);
            accountInputRow.setMaximumSize(new Dimension(fieldWidth + 80, 38));

            accountIdField = createSimpleTextField(fieldWidth - 80);
            accountInputRow.add(accountIdField);
            accountInputRow.add(Box.createHorizontalStrut(8));

            queryBtn = createDefaultButton("查询");
            queryBtn.setPreferredSize(new Dimension(70, 38));
            queryBtn.setMaximumSize(new Dimension(70, 38));
            queryBtn.addActionListener(e -> doQuery());
            accountInputRow.add(queryBtn);

            add(accountInputRow);
            add(Box.createVerticalStrut(2));

            accountError = createErrorLabel();
            add(accountError);

            // 账户信息显示
            accountInfoLabel = new JLabel(" ");
            accountInfoLabel.setFont(FONT_SMALL);
            accountInfoLabel.setForeground(TEXT_SECONDARY);
            accountInfoLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            add(accountInfoLabel);
        }

        private void doQuery() {
            String accountId = accountIdField.getText().trim();
            if (accountId.isEmpty()) {
                accountError.setText("请输入账号");
                return;
            }
            if (!PATTERN_ACCOUNT.matcher(accountId).matches()) {
                accountError.setText("账号格式不正确（6位数字）");
                return;
            }
            accountError.setText(" ");

            Account account = callback.queryAccount(accountId);
            if (account == null) {
                accountInfoLabel.setText("❌ 账户不存在");
                accountInfoLabel.setForeground(UIComponents.ERROR);
                return;
            }

            if (account.getStatus() != Account.AccountStatus.ACTIVE) {
                accountInfoLabel.setText("❌ " + callback.getStatusErrorText());
                accountInfoLabel.setForeground(UIComponents.ERROR);
                return;
            }

            accountInfoLabel.setText("✓ " + callback.getBalanceText(account));
            accountInfoLabel.setForeground(UIComponents.SUCCESS);
            callback.onQuerySuccess(account, accountId);
        }

        public String getAccountId() {
            return accountIdField.getText().trim();
        }

        public void setAccountError(String text) {
            accountError.setText(text);
        }

        public void clearAccountError() {
            accountError.setText(" ");
        }

        public boolean hasAccountError() {
            return !accountError.getText().trim().isEmpty();
        }

        public void updateAccountInfo(Account account) {
            if (account != null && account.getStatus() == Account.AccountStatus.ACTIVE) {
                accountInfoLabel.setText("✓ " + callback.getBalanceText(account));
                accountInfoLabel.setForeground(UIComponents.SUCCESS);
            }
        }

        public void clear() {
            accountIdField.setText("");
            accountError.setText(" ");
            accountInfoLabel.setText(" ");
        }

        public JTextField getAccountIdField() {
            return accountIdField;
        }

        public JLabel getAccountInfoLabel() {
            return accountInfoLabel;
        }
    }

    // ==================== 交易表单面板（存款/取款通用） ====================
    public static class TransactionFormPanel extends JPanel {
        private JTextField amountField;
        private JTextField remarkField;
        private JLabel amountError;
        private AccountQueryPanel accountQueryPanel;
        private ResultPanel resultPanel;
        private TransactionCallback callback;

        public interface TransactionCallback {
            String getPageTitle();
            String getFormTitle();
            String getAmountLabel();
            String getSubmitButtonText();
            String getSuccessTitle();
            String getSuccessToast();
            String getErrorTitle();
            String getDefaultRemark();
            String getAmountPositiveError();
            String getBalanceText(Account account);
            String getStatusErrorText();
            String getQueryResultInfo(Account account, String accountId);
            String buildSuccessResult(String accountId, Account account, double amount);
            String getLogSuccessMessage(String accountId, double amount);
            Account queryAccount(String accountId);
            String validateExtra(Account account, double amount);
            boolean needConfirm();
            String getConfirmTitle();
            String getConfirmMessage(double amount);
            Account executeTransaction(String accountId, double amount, String remark) throws Exception;
            LoggerWrapper getLogger();
        }

        public interface LoggerWrapper {
            void info(String msg);
        }

        private static final int FIELD_WIDTH = 400;

        public TransactionFormPanel(TransactionCallback callback) {
            this.callback = callback;
            initUI();
        }

        private void initUI() {
            setLayout(new BorderLayout(0, 16));
            setBackground(UIComponents.BG_PAGE);

            add(createTitleLabel(callback.getPageTitle()), BorderLayout.NORTH);

            JPanel mainContent = new JPanel(new GridLayout(1, 2, 20, 0));
            mainContent.setOpaque(false);

            mainContent.add(createFormCard());
            mainContent.add(createResultCard());

            add(mainContent, BorderLayout.CENTER);
        }

        private JPanel createFormCard() {
            JPanel card = createCard(20);
            card.setLayout(new BorderLayout());

            JPanel formPanel = new JPanel();
            formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
            formPanel.setOpaque(false);

            // 标题
            JLabel headerLabel = new JLabel(callback.getFormTitle());
            headerLabel.setFont(FONT_SUBTITLE);
            headerLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            formPanel.add(headerLabel);
            formPanel.add(Box.createVerticalStrut(12));

            JSeparator sep = new JSeparator();
            sep.setAlignmentX(Component.LEFT_ALIGNMENT);
            sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
            formPanel.add(sep);
            formPanel.add(Box.createVerticalStrut(16));

            // 账号查询组件
            accountQueryPanel = new AccountQueryPanel(FIELD_WIDTH, new AccountQueryPanel.AccountQueryCallback() {
                @Override
                public Account queryAccount(String accountId) {
                    return callback.queryAccount(accountId);
                }

                @Override
                public String getBalanceText(Account account) {
                    return callback.getBalanceText(account);
                }

                @Override
                public String getStatusErrorText() {
                    return callback.getStatusErrorText();
                }

                @Override
                public void onQuerySuccess(Account account, String accountId) {
                    resultPanel.showInfo("账户信息", callback.getQueryResultInfo(account, accountId));
                }
            });
            formPanel.add(accountQueryPanel);
            formPanel.add(Box.createVerticalStrut(12));

            // 金额
            amountField = createSimpleTextField(FIELD_WIDTH);
            amountError = createErrorLabel();
            formPanel.add(createFormRow(callback.getAmountLabel(), amountField, amountError));
            formPanel.add(Box.createVerticalStrut(12));

            // 备注
            remarkField = createSimpleTextField(FIELD_WIDTH);
            JLabel remarkErrorPlaceholder = new JLabel(" ");
            remarkErrorPlaceholder.setFont(FONT_SMALL);
            remarkErrorPlaceholder.setAlignmentX(Component.LEFT_ALIGNMENT);
            formPanel.add(createFormRow("备注", remarkField, remarkErrorPlaceholder));
            formPanel.add(Box.createVerticalStrut(20));

            // 按钮
            JPanel buttonPanel = new JPanel();
            buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.X_AXIS));
            buttonPanel.setOpaque(false);
            buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

            JButton submitButton = createPrimaryButton(callback.getSubmitButtonText(), 110);
            submitButton.addActionListener(e -> doSubmit());
            buttonPanel.add(submitButton);
            buttonPanel.add(Box.createHorizontalStrut(10));

            JButton clearButton = createDefaultButton("重置");
            clearButton.addActionListener(e -> clearForm());
            buttonPanel.add(clearButton);

            formPanel.add(buttonPanel);

            card.add(formPanel, BorderLayout.NORTH);
            return card;
        }

        private JPanel createResultCard() {
            JPanel card = createCard(20);
            card.setLayout(new BorderLayout(0, 12));

            JLabel headerLabel = new JLabel("操作结果");
            headerLabel.setFont(FONT_SUBTITLE);
            card.add(headerLabel, BorderLayout.NORTH);

            resultPanel = new ResultPanel();
            card.add(resultPanel, BorderLayout.CENTER);

            return card;
        }

        private void doSubmit() {
            String accountId = accountQueryPanel.getAccountId();
            String amountStr = amountField.getText().trim();

            boolean valid = true;
            if (accountId.isEmpty() || !PATTERN_ACCOUNT.matcher(accountId).matches()) {
                accountQueryPanel.setAccountError("请输入正确的账号");
                valid = false;
            } else {
                accountQueryPanel.clearAccountError();
            }

            if (amountStr.isEmpty() || !PATTERN_AMOUNT.matcher(amountStr).matches()) {
                amountError.setText("请输入正确的金额");
                valid = false;
            } else {
                amountError.setText(" ");
            }

            if (!valid) {
                Toast.error(this, "请检查表单");
                return;
            }

            try {
                double amount = Double.parseDouble(amountStr);
                if (amount <= 0) {
                    Toast.error(this, callback.getAmountPositiveError());
                    return;
                }

                Account account = callback.queryAccount(accountId);
                if (account == null) {
                    Toast.error(this, "账户不存在");
                    return;
                }

                String extraError = callback.validateExtra(account, amount);
                if (extraError != null) {
                    Toast.error(this, extraError);
                    return;
                }

                if (callback.needConfirm()) {
                    if (!ConfirmDialog.show(this, callback.getConfirmTitle(), callback.getConfirmMessage(amount))) {
                        return;
                    }
                }

                String remark = remarkField.getText().trim();
                Account updatedAccount = callback.executeTransaction(
                    accountId, amount, remark.isEmpty() ? callback.getDefaultRemark() : remark
                );

                resultPanel.showSuccess(
                    callback.getSuccessTitle(),
                    callback.buildSuccessResult(accountId, updatedAccount, amount)
                );
                Toast.success(this, callback.getSuccessToast());
                accountQueryPanel.updateAccountInfo(updatedAccount);

                callback.getLogger().info(callback.getLogSuccessMessage(accountId, amount));
            } catch (Exception e) {
                resultPanel.showError(callback.getErrorTitle(), e.getMessage());
                Toast.error(this, e.getMessage());
            }
        }

        private void clearForm() {
            accountQueryPanel.clear();
            amountField.setText("");
            remarkField.setText("");
            amountError.setText(" ");
            resultPanel.clear();
        }
    }
    
    // ==================== 圆角边框 ====================
    public static class RoundBorder extends AbstractBorder {
        private Color color;
        private int radius;
        
        public RoundBorder(Color color, int radius) {
            this.color = color;
            this.radius = radius;
        }
        
        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
            g2.dispose();
        }
        
        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(2, 2, 2, 2);
        }
    }
}

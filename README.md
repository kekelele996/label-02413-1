# 银行储蓄管理系统

基于 Java Swing 的银行柜员储蓄业务管理系统，采用现代化 Material Design 风格界面设计。

## How to Run

### 方式一：Docker 运行

```bash
docker-compose up --build -d
```

**注意**: GUI 应用需要 X11 支持：
- macOS: 安装 XQuartz (`brew install --cask xquartz`)
- Linux: `xhost +local:docker`

### 方式二：启动脚本（推荐）

```bash
# macOS / Linux
./start.sh

# Windows
start.bat
```

### 方式三：手动编译运行

```bash
cd backend
javac -encoding UTF-8 -d out/com/it src/com/it/*.java
java -cp out/com/it com.it.BankSavingsSystem
```

## Services

| 服务 | 描述 | 端口 |
|------|------|------|
| backend | 银行储蓄系统主程序 (Java Swing GUI) | N/A (桌面应用) |

## 测试账号

| 角色 | 编号 | 密码 |
|------|------|------|
| 柜员 | admin | admin123 |

## 题目内容

设计一个银行柜员储蓄业务管理系统，实现以下功能：

- **开户**: 客户信息录入，初始存款设置
- **存款**: 为账户添加资金
- **取款**: 从账户提取资金
- **查询余额**: 查看账户当前余额及交易记录
- **计算利息**: 根据账户余额和周期计算利息（年利率 2.25%）
- **销户**: 关闭客户账户并结清余额

## 项目介绍

### 技术实现

- 使用 Java Swing 构建 GUI 界面
- 采用面向对象设计，模块化架构
- 实现了卡片式布局（CardLayout）
- 包含登录验证功能
- 统一的 UI 组件库和主题色系统

### 系统特点

- 面向银行柜员操作，而非普通客户自助服务
- 提供完整的储蓄业务流程
- 现代化 Material Design 风格界面
- 完善的表单验证和错误提示
- 操作日志记录

### 项目结构

```
.
├── backend/                    # 后端项目
│   ├── src/com/it/
│   │   ├── BankSavingsSystem.java # 主程序入口
│   │   ├── Account.java           # 账户实体类
│   │   ├── AccountManager.java    # 账户管理器
│   │   ├── Transaction.java       # 交易记录类
│   │   ├── UIComponents.java      # UI组件库
│   │   ├── LoginPanel.java        # 登录面板
│   │   ├── MainOperationPanel.java# 主操作面板
│   │   ├── OpenAccountPanel.java  # 开户面板
│   │   ├── DepositPanel.java      # 存款面板
│   │   ├── WithdrawPanel.java     # 取款面板
│   │   ├── QueryPanel.java        # 查询面板
│   │   ├── InterestPanel.java     # 计息面板
│   │   └── CloseAccountPanel.java # 销户面板
│   └── Dockerfile
├── docker-compose.yml
├── docs/                       # 文档目录
│   └── 标注规范.md
├── start.sh                    # Linux/macOS 启动脚本
├── start.bat                   # Windows 启动脚本
└── README.md
```

### 界面设计

- 主题色: #1677FF (蓝色)
- 卡片式布局，带阴影效果
- 左侧导航栏 + 右侧内容区
- 统一的表单样式和按钮风格
- 完善的交互反馈（Hover、Toast 提示等）

### 数据持久化

账户数据通过 Java 序列化保存到 `accounts.dat` 文件。

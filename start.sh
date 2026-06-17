#!/bin/bash
# 银行储蓄管理系统启动脚本

# 获取脚本所在目录
SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
cd "$SCRIPT_DIR/backend"

# 输出目录
OUT_DIR="out/production/AtmSystem"

# 编译函数
compile_project() {
    echo "正在编译项目..."
    mkdir -p "$OUT_DIR"
    
    # 编译主代码
    javac -encoding UTF-8 -d "$OUT_DIR" src/com/it/*.java
    if [ $? -ne 0 ]; then
        echo "编译失败！"
        exit 1
    fi
    
    # 编译测试代码
    javac -encoding UTF-8 -cp "$OUT_DIR" -d "$OUT_DIR" src/com/it/test/*.java
    if [ $? -ne 0 ]; then
        echo "测试代码编译失败！"
        exit 1
    fi
    
    echo "编译完成！"
}

# 每次启动都清理并重新编译
echo "清理编译缓存..."
rm -rf "$OUT_DIR"
compile_project

echo "启动银行储蓄管理系统..."
java -Dfile.encoding=UTF-8 -cp "$OUT_DIR" com.it.BankSavingsSystem

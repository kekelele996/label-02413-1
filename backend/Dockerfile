# 银行储蓄系统 Dockerfile
# 多阶段构建，支持 ARM64 和 AMD64 架构

# 构建阶段
FROM --platform=$BUILDPLATFORM eclipse-temurin:17-jdk AS builder

WORKDIR /app

# 复制源代码
COPY src/ src/

# 创建输出目录
RUN mkdir -p out/production/AtmSystem

# 编译Java源文件（先编译主代码，再编译测试代码）
RUN javac -encoding UTF-8 \
    -d out/production/AtmSystem \
    src/com/it/*.java && \
    javac -encoding UTF-8 \
    -cp out/production/AtmSystem \
    -d out/production/AtmSystem \
    src/com/it/test/*.java

# 运行测试
RUN echo "运行单元测试..." && \
    java -cp out/production/AtmSystem com.it.test.AccountTest && \
    java -cp out/production/AtmSystem com.it.test.AccountManagerTest

# 运行阶段
FROM eclipse-temurin:17-jre

LABEL maintainer="Bank Savings System"
LABEL description="银行储蓄管理系统 - Java Swing GUI Application"

WORKDIR /app

# 复制编译后的类文件
COPY --from=builder /app/out/production/AtmSystem/ ./classes/

# 设置环境变量
ENV DISPLAY=:0
ENV JAVA_OPTS="-Dfile.encoding=UTF-8"

# 创建启动脚本
RUN echo '#!/bin/bash\n\
echo "银行储蓄管理系统启动中..."\n\
echo "注意: 这是一个GUI应用程序，需要X11显示支持"\n\
echo ""\n\
echo "如果在Docker中运行，请确保:"\n\
echo "1. 设置 DISPLAY 环境变量"\n\
echo "2. 挂载 X11 socket: -v /tmp/.X11-unix:/tmp/.X11-unix"\n\
echo "3. 允许X11连接: xhost +local:docker"\n\
echo ""\n\
java $JAVA_OPTS -cp /app/classes com.it.BankSavingsSystem\n\
' > /app/start.sh && chmod +x /app/start.sh

# 健康检查
HEALTHCHECK --interval=30s --timeout=10s --start-period=5s --retries=3 \
    CMD java -version || exit 1

# 默认命令
CMD ["/app/start.sh"]

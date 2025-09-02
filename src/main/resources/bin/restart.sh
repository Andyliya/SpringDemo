#!/bin/bash

# 应用名称
APP_NAME="SpringDemo"

# 脚本目录
BASE_DIR=$(dirname "$0")
cd "$BASE_DIR"

# 日志文件和jar包路径
APP_JAR="boot/${APP_NAME}.jar"
LOG_FILE="logs/${APP_NAME}.log"
PID_FILE="${APP_NAME}.pid"

# 停止应用
stop_app() {
    if [ -f "$PID_FILE" ]; then
        PID=$(cat "$PID_FILE")
        echo "正在停止应用 '${APP_NAME}'..."
        kill "$PID"
        rm -f "$PID_FILE"
        echo "应用 '${APP_NAME}' 已停止。"
    else
        echo "应用 '${APP_NAME}' 没有运行。"
    fi
}

# 启动应用
start_app() {
    if [ ! -f "$PID_FILE" ]; then
        echo "正在启动应用 '${APP_NAME}'..."
        nohup java -jar $APP_JAR >$LOG_FILE 2>&1 &
        PID=$!
        echo $PID > "$PID_FILE"
        echo "应用 '${APP_NAME}' 已启动，进程ID为$PID。"
    else
        echo "应用 '${APP_NAME}' 已经在运行。"
    fi
}

# 重启应用
restart_app() {
    stop_app
    start_app
}

# 执行重启
restart_app

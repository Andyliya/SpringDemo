#!/bin/bash

# 应用名称
APP_NAME="SpringDemo"

# 脚本目录
BASE_DIR=$(dirname "$0")
cd "$BASE_DIR"

# 进程ID文件路径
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
        echo "应用 '${APP_NAME}' 没有运行或PID文件不存在。"
    fi
}

# 执行停止
stop_app

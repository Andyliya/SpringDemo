#!/bin/bash

# 应用名称
APP_NAME="SpringDemo"

# 脚本目录
BASE_DIR=$(dirname "$0")
cd "$BASE_DIR"

# 日志文件路径
LOG_FILE="logs/${APP_NAME}.log"

# 查看日志
view_log() {
    if [ -f "$LOG_FILE" ]; then
        # 使用 less 命令查看日志，按 'q' 退出查看
        less "$LOG_FILE"
    else
        echo "日志文件 '${LOG_FILE}' 不存在。"
    fi
}

# 执行查看日志
view_log

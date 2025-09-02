#!/bin/bash

# 应用名称
APP_NAME="SpringDemo"

# 脚本目录
BASE_DIR=$(dirname "$0")
cd "$BASE_DIR"

# 日志文件和jar包路径
APP_JAR="boot/${APP_NAME}.jar"
LOG_FILE="logs/${APP_NAME}.log"

# 默认值
DEFAULT_PORT=8080
DEFAULT_SPRING_PROFILE="dev"

# 使用说明
usage() {
    echo "使用方法: $0 [-p 端口号] [-e 环境]"
    echo "  -p: 指定监听的端口号（默认 $DEFAULT_PORT）"
    echo "  -e: 指定激活的Spring环境（默认 $DEFAULT_SPRING_PROFILE）"
    exit 1
}

# 参数解析
while getopts ":p:e:" opt; do
  case $opt in
    p)
      PORT=$OPTARG
      ;;
    e)
      SPRING_PROFILE=$OPTARG
      ;;
    \?)
      echo "无效的选项: -$OPTARG" >&2
      usage
      ;;
  esac
done

# 设置默认值
: ${PORT:=$DEFAULT_PORT}
: ${SPRING_PROFILE:=$DEFAULT_SPRING_PROFILE}

# 启动命令
JAVA_OPTS="-Dserver.port=$PORT -Dspring.profiles.active=$SPRING_PROFILE"
echo "正在启动应用 '${APP_NAME}'，监听端口$PORT，使用环境 $SPRING_PROFILE..."
nohup java $JAVA_OPTS -jar$APP_JAR > $LOG_FILE 2>&1 &

# 获取进程ID
PID=$!
echo $PID >${APP_NAME}.pid
echo "应用 '${APP_NAME}' 已启动，进程ID为$PID。日志文件位于 $LOG_FILE"

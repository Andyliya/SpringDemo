# 编辑服务文件
nano /etc/systemd/system/kafka.service
systemctl daemon-reload
# 查看存在的服务
systemctl list-unit-files --type=service
# 查看系统架构
uname -m
x86_64
# 
du -sh /path
# 查看目录下文件大小
df -h /path
# 查看目录下文件大小2
ls -lh

# 查看端口占用
lsof -iTCP -sTCP:LISTEN -n -P
netstat -an | grep 9876
# 查看端口占用2
ps p 1686 -L -o pcpu,pmem,pid,tid,time,tname,cmd

1panel mysql neo4j docker redis minio elasticsearch kibana zookeeper kafka flink hadoop spark






# 查看已安装的包
pkg list-installed
pkg list-all
~~~~



apt install unzip
/usr/lib/jvm/java-17-openjdk-amd64



# kafka




# Redis
```shell
cd /home/install/
tar -xzvf redis-7.0.0.tar.gz
cd redis-7.0.0
make
make install
nano redis.conf
```

```properties
daemonize yes：以守护进程方式运行Redis。
bind 0.0.0.0：允许所有网络接口连接，或者指定特定的IP地址。
protected-mode no：关闭保护模式，以便远程连接。
port 6379：设置Redis监听的端口。
requirepass yourpassword：设置访问密码。
```
src/redis-server redis.conf

nano /etc/systemd/system/redis.service

sudo systemctl daemon-reload


[Unit]
Description=Redis In-Memory Data Store
After=network.target

[Service]
User=root
Group=root
ExecStart=/home/install/redis-7.0.0/src/redis-server /home/install/redis-7.0.0/redis.conf --daemonize no
ExecStop=/home/install/redis-7.0.0/src/redis-cli shutdown
Restart=always
Type=forking

[Install]
WantedBy=multi-user.target

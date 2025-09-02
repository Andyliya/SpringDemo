## MySql
spring:
datasource:
    driver-class-name: com.mysql.cj.jdbc.Driver
    url: jdbc:mysql://localhost:3306/tmall
    username: root
    password: 123456

## Nacos
spring:
cloud:
nacos:
    discovery:
        server-addr: localhost:8848
    config:
        server-addr: localhost:8848
        file-extension: yaml
        namespace: 7b9d6d6b-9c6c-4e9f-9e8d-8a7f9e6b7b7b
        group: DEFAULT_GROUP

## Redis
data:
    redis:
    port: 3307
    host: localhost
    password: 123456

## Minio
minio:
    url: http://localhost:9000
    accessKey: minioadmin
    secretKey: minioadmin
    bucketName: demo
## Kafka
kafka:
    bootstrap-servers: localhost:9094
    consumer:
        group-id: demo
        key-deserializer: org.apache.kafka.common.serialization.StringDeserializer
        value-deserializer: org.apache.kafka.common.serialization.StringDeserializer
    producer:
        key-serializer: org.apache.kafka.common.serialization.StringSerializer
        value-serializer: org.apache.kafka.common.serialization.StringSerializer
    template:
        default-topic: test-topic
## 1Panel
http://localhost:9999/admin
admin/xqqtbma4

## OpenResty
80/443


## Cloudflare

## one-api
http://127.0.0.1:8099/
root/xqqtbma4

## PhpMyAdmin
http://127.0.0.1:9989
mysql:root/123456

## onlyoffice
http://127.0.0.1:8098/welcome/


## screego
http://127.0.0.1:8088/

## RabbitMQ
http://127.0.0.1:15672
admin/admin
guest/guest

## Neo4j
neo4j:
    uri: bolt://localhost:7687
    authentication:
    username: neo4j
    password: neo4jadmin
## Elasticsearch
elasticsearch:
    uris: http://localhost:9200
    username: elastic
    password: elastic

#查看端口
```shell
ss -tuln
netstat -tuln
ss -tulnp | grep :8080
```

## 版本信息
```shell
cat /etc/os-release
```
PRETTY_NAME="Ubuntu 22.04.3 LTS"
NAME="Ubuntu"
VERSION_ID="22.04"
VERSION="22.04.3 LTS (Jammy Jellyfish)"
VERSION_CODENAME=jammy
ID=ubuntu
ID_LIKE=debian
HOME_URL="https://www.ubuntu.com/"
SUPPORT_URL="https://help.ubuntu.com/"
BUG_REPORT_URL="https://bugs.launchpad.net/ubuntu/"
PRIVACY_POLICY_URL="https://www.ubuntu.com/legal/terms-and-policies/privacy-policy"
UBUNTU_CODENAME=jammy

```yaml
services:
  kafka:
    image: bitnami/kafka:3.8.0
    container_name: kafka
    restart: always
    environment:
        TZ: Asia/Shanghai
        KAFKA_CFG_NODE_ID: 0
        KAFKA_CFG_PROCESS_ROLES: controller,broker
        KAFKA_CFG_CONTROLLER_QUORUM_VOTERS: 0@kafka:9093
        KAFKA_CFG_LISTENERS: PLAINTEXT://:9092,CONTROLLER://:9093,EXTERNAL://:9094
        KAFKA_CFG_LISTENER_SECURITY_PROTOCOL_MAP: CONTROLLER:PLAINTEXT,PLAINTEXT:PLAINTEXT,EXTERNAL:PLAINTEXT
        KAFKA_CFG_CONTROLLER_LISTENER_NAMES: CONTROLLER
        ALLOW_PLAINTEXT_LISTENER: 'yes'
        KAFKA_CFG_LOG_RETENTION_MS: 60000
        KAFKA_CFG_MAX_REQUEST_SIZE: 524288000
        KAFKA_CFG_MESSAGE_MAX_BYTES: 524288000
        KAFKA_CFG_REPLICA_FETCH_MAX_BYTES: 524288000
        KAFKA_CFG_FETCH_MESSAGE_MAX_BYTES: 524288000
        KAFKA_CFG_PARTITION_FETCH_BYTES: 524288000
        KAFKA_CFG_ADVERTISED_LISTENERS: PLAINTEXT://kafka:9092,EXTERNAL://127.0.0.1:9094
        KAFKA_HEAP_OPTS: '-Xmx512m -Xms256m'
    networks:
      - 1panel-network
    ports:
      - '9092:9092'
      - "${PANEL_APP_PORT_HTTP}:9092"
      - '9094:9094'
    labels:
      createdBy: "Apps"
networks:
  1panel-network:
    external: true
```



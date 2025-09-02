package com.andy.springdemo.ware;

import com.andy.springdemo.service.impl.KafkaConsumerService;
import com.andy.springdemo.service.impl.KafkaProducerService;
import org.apache.commons.lang3.StringUtils;
import org.apache.kafka.clients.admin.AdminClient;
import org.apache.kafka.clients.admin.KafkaAdminClient;
import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.apache.kafka.common.serialization.StringSerializer;
import org.hamcrest.text.IsBlankString;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.test.annotation.DirtiesContext;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@SpringBootTest
@DirtiesContext
public class TestKafka {

    @Value("${spring.kafka.bootstrap-servers}")
    private String url;

    public static String topic = "demo";
    public static String message = "Hello, Kafka!";
    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @Autowired
    private KafkaConsumerService consumerService;

    @Test
    public void status() {
        String defaultTopic = kafkaTemplate.getDefaultTopic();
        String result = "Kafka@" + url + (StringUtils.isNotBlank(defaultTopic) ? "连接成功,默认主题:" + defaultTopic : "连接失败");
        System.out.println(result);

    }

    @Test
    public void Run() throws InterruptedException {
        for (int i = 0; i < 10; i++) {
            kafkaTemplate.send(topic, i + message);
            System.out.println("发送数据:" + i + message);
            TimeUnit.MILLISECONDS.sleep(1000);
        }
    }

    @Test
    public void testKafka() throws Exception {
        TestConsumer();
    }

    public void TestProducer() {
        //创建连接配置
        Map<String, Object> configMap = new HashMap<>();
        configMap.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, url);
        configMap.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
        configMap.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
        //创建生产者
        KafkaProducer<String, String> kafkaProducer = new KafkaProducer<String, String>(configMap);
        //创建发送数据
        System.out.println("正在发送数据");
        ProducerRecord<String, String> record = new ProducerRecord<>("demo", "key", "value");
        kafkaProducer.send(record);
        kafkaProducer.close();
    }

    public void TestConsumer() {
        //创建连接配置
        Map<String, Object> configMap = new HashMap<>();
        configMap.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, url);
        configMap.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName());
        configMap.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName());
        configMap.put(ConsumerConfig.GROUP_ID_CONFIG, StringDeserializer.class.getName());
        //创建消费者
        KafkaConsumer<String, String> kafkaConsumer = new KafkaConsumer<String, String>(configMap);
        //订阅主题
        kafkaConsumer.subscribe(Collections.singletonList("demo"));
        //拉取数据
        while (true) {
            ConsumerRecords<String, String> records = kafkaConsumer.poll(100);
            for (ConsumerRecord<String, String> record : records) {
                System.out.println("接收到数据" + record.value());
            }
        }
//        kafkaConsumer.close();
    }


}

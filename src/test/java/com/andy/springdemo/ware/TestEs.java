package com.andy.springdemo.ware;

import com.andy.springdemo.entity.entity.User;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.http.HttpHost;
import org.elasticsearch.action.admin.indices.delete.DeleteIndexRequest;
import org.elasticsearch.action.get.GetRequest;
import org.elasticsearch.action.get.GetResponse;
import org.elasticsearch.action.index.IndexRequest;
import org.elasticsearch.action.index.IndexResponse;
import org.elasticsearch.action.support.master.AcknowledgedResponse;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestClient;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.client.core.CountRequest;
import org.elasticsearch.client.core.CountResponse;
import org.elasticsearch.client.indices.CreateIndexRequest;
import org.elasticsearch.client.indices.CreateIndexResponse;
import org.elasticsearch.client.indices.GetIndexRequest;
import org.elasticsearch.client.indices.GetIndexResponse;
import org.elasticsearch.cluster.metadata.AliasMetadata;
import org.elasticsearch.cluster.metadata.MappingMetadata;
import org.elasticsearch.common.network.InetAddresses;
import org.elasticsearch.common.settings.Settings;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.xcontent.XContentType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class TestEs {
    @Value("${spring.elasticsearch.uris}")
    private String url;


    @Test
    public void status() throws IOException {
        RestHighLevelClient restHighLevelClient = new RestHighLevelClient(RestClient.builder(HttpHost.create(url)));
        // 构建一个简单的计数请求，用于测试连接
        CountRequest countRequest = new CountRequest("*");
        countRequest.query(QueryBuilders.matchAllQuery());
        CountResponse countResponse = restHighLevelClient.count(countRequest, RequestOptions.DEFAULT);
        long count = countResponse.getCount();
        String result= count>0?"连接成功"+",索引数量"+count:"连接失败";
        System.out.println("es@"+url+result);
        restHighLevelClient.close();
    }

    @Test
    public void index() throws IOException {
        // 创建客户端对象
        RestHighLevelClient restHighLevelClient = new RestHighLevelClient(RestClient.builder(HttpHost.create(url)));
        System.out.println("连接成功:" + restHighLevelClient);
        // 创建索引
        CreateIndexRequest createIndexRequest = new CreateIndexRequest("user");
        CreateIndexResponse createIndexResponse = restHighLevelClient.indices().create(createIndexRequest, RequestOptions.DEFAULT);
        boolean acknowledged = createIndexResponse.isAcknowledged();
        System.out.println("新建索引:" + acknowledged);

        // 删除索引
        DeleteIndexRequest deleteIndexRequest = new DeleteIndexRequest("user");
        AcknowledgedResponse delete = restHighLevelClient.indices().delete(deleteIndexRequest, RequestOptions.DEFAULT);
        System.out.println("删除索引" + delete.isAcknowledged());

        // 查询索引
        GetIndexRequest getIndexRequest = new GetIndexRequest("user");
        GetIndexResponse getIndexResponse = restHighLevelClient.indices().get(getIndexRequest, RequestOptions.DEFAULT);
        Map<String, List<AliasMetadata>> aliases = getIndexResponse.getAliases();
        System.out.println("aliases = " + aliases);
        Map<String, MappingMetadata> mappings = getIndexResponse.getMappings();
        System.out.println("mappings = " + mappings);
        Map<String, Settings> settings = getIndexResponse.getSettings();
        System.out.println("settings = " + settings);

        // 关闭客户端连接
        restHighLevelClient.close();
    }

    @Test
    public void doc() throws IOException {
        RestHighLevelClient client = new RestHighLevelClient(RestClient.builder(HttpHost.create(url)));
        System.out.println("连接成功:" + client);
        //数据格式为 JSON 格式
        ObjectMapper objectMapper = new ObjectMapper();
        String productJson = objectMapper.writeValueAsString(new User(1L, "andy"));
//        for (int i = 1; i <= 20; i++) {
//            IndexResponse indexResponse = client.index(new IndexRequest().index("user").id(i + "").source(new ObjectMapper().writeValueAsString(new User((long) i, "andy" + i)), XContentType.JSON), RequestOptions.DEFAULT);
//        }
//        IndexResponse indexResponse = client.index(new IndexRequest().index("user").id("1").source(productJson, XContentType.JSON), RequestOptions.DEFAULT);
//        UpdateResponse updateResponse = client.update(new UpdateRequest().index("user").id("1"), RequestOptions.DEFAULT);
//        DeleteResponse deleteResponse = client.delete(new DeleteRequest().index("user").id("1"), RequestOptions.DEFAULT);
        GetResponse getResponse = client.get(new GetRequest().index("user").id("1"), RequestOptions.DEFAULT);
        // 3.打印结果信息
//        System.out.println("新增数据:" + indexResponse);
//        System.out.println("修改数据:" + updateResponse);
        System.out.println("查询数据:" + getResponse);

    }

}

package com.andy.springdemo.Service;

import com.alibaba.fastjson.JSON;
import com.andy.springdemo.entity.entity.Hotel;
import com.andy.springdemo.entity.entity.HotelDoc;
import com.andy.springdemo.service.HotelService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.apache.http.HttpHost;
import org.elasticsearch.action.bulk.BulkRequest;
import org.elasticsearch.action.delete.DeleteRequest;
import org.elasticsearch.action.get.GetRequest;
import org.elasticsearch.action.get.GetResponse;
import org.elasticsearch.action.index.IndexRequest;
import org.elasticsearch.action.search.SearchRequest;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.action.update.UpdateRequest;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestClient;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.client.indices.CreateIndexRequest;
import org.elasticsearch.index.query.BoolQueryBuilder;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.search.SearchHit;
import org.elasticsearch.search.SearchHits;
import org.elasticsearch.search.fetch.subphase.highlight.HighlightBuilder;
import org.elasticsearch.search.fetch.subphase.highlight.HighlightField;
import org.elasticsearch.search.sort.SortOrder;
import org.elasticsearch.xcontent.XContentType;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.util.CollectionUtils;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import static com.andy.springdemo.entity.pojo.Constants.MAPPING_TEMPLATE;

@SpringBootTest
class HotelServiceTest {
    private RestHighLevelClient client;
    @Autowired
    private HotelService hotelService;

    @BeforeEach
    void setUp() {
        this.client = new RestHighLevelClient(RestClient.builder(HttpHost.create("http://192.168.0.66:9200")));
    }

    @AfterEach
    void tearDown() throws IOException {
        this.client.close();
    }

    @Test
    void createIndex() throws IOException {
        CreateIndexRequest request = new CreateIndexRequest("hotel");
        request.source(MAPPING_TEMPLATE, XContentType.JSON);
        client.indices().create(request, RequestOptions.DEFAULT);
    }

    @Test
    void addDocument() throws IOException {
        Hotel hotel = hotelService.getById(1L);
        HotelDoc hotelDoc = new HotelDoc(hotel);
        IndexRequest request = new IndexRequest("hotel").id(hotel.getId().toString());
        request.source(JSON.toJSONString(hotelDoc), XContentType.JSON);
        client.index(request, RequestOptions.DEFAULT);
    }

    @Test
    void getDocument() throws IOException {
        GetRequest request = new GetRequest("hotel", "1");
        GetResponse response = client.get(request, RequestOptions.DEFAULT);
        String json = response.getSourceAsString();
        HotelDoc hotelDoc = JSON.parseObject(json, HotelDoc.class);
        System.out.println(hotelDoc);
    }

    @Test
    void updateDocument() throws IOException {
        UpdateRequest request = new UpdateRequest("hotel", "36934");
        request.doc("price", 199);
        client.update(request, RequestOptions.DEFAULT);
    }

    @Test
    void deleteDocument() throws IOException {
        DeleteRequest request = new DeleteRequest("hotel", "1");
        client.delete(request, RequestOptions.DEFAULT);
    }

    @Test
    void bulk() throws IOException {
        List<Hotel> list = hotelService.list(new QueryWrapper<>());
        BulkRequest request = new BulkRequest();
        for (Hotel hotel : list) {
            request.add(new IndexRequest("hotel").id(hotel.getId().toString()).source(JSON.toJSONString(new HotelDoc(hotel)), XContentType.JSON));
        }
        client.bulk(request, RequestOptions.DEFAULT);
    }

    @Test
    void search() throws IOException {
        int page = 1, size = 5;
        SearchRequest request = new SearchRequest("hotel");
        //构建检索
        BoolQueryBuilder boolQueryBuilder = QueryBuilders.boolQuery();
        boolQueryBuilder.must(QueryBuilders.matchQuery("name", "如家"));
        boolQueryBuilder.must(QueryBuilders.termQuery("city", "上海"));
        boolQueryBuilder.filter(QueryBuilders.rangeQuery("price").gte(100).lte(300));
        //构建并发送请求
        request.source().query(boolQueryBuilder).sort("id", SortOrder.ASC).from((page - 1) * size).size(5).highlighter(new HighlightBuilder().field("name"));//排序
        SearchResponse response = client.search(request, RequestOptions.DEFAULT);
        //解析响应
        SearchHits hits = response.getHits();
        long value = hits.getTotalHits().value;
        System.out.println("总数:" + value);
        SearchHit[] hits1 = hits.getHits();
        for (SearchHit hit : hits1) {
            String json = hit.getSourceAsString();
            HotelDoc hotelDoc = JSON.parseObject(json, HotelDoc.class);
            //高亮处理
            Map<String, HighlightField> highlightFields = hit.getHighlightFields();
            if(CollectionUtils.isEmpty(highlightFields)){
                String name = highlightFields.get("name").fragments()[0].toString();
                hotelDoc.setName(name);
            }
            System.out.println(hotelDoc);
        }
    }

}

package com.andy.springdemo.ware;

import com.andy.springdemo.dao.PersonNeo4j;
import com.andy.springdemo.entity.entity.Person;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.Optional;

@SpringBootTest
public class TestNeo4j {
    @Autowired
    private PersonNeo4j personNeo4J;

    @Test
    public void test() {
//        userNeo4j.save(new User(3L,"andy3"));
//        System.out.println(userNeo4j.findAll());
    }

    @Test
    public void createTangSengAndDisciples() {

        Person sunWuKong = new Person(2L, "孙悟空", new ArrayList<>());
        Person zhuBajie = new Person(3L, "猪八戒", new ArrayList<>());
        Person shaWujing = new Person(4L, "沙悟净", new ArrayList<>());
        Person tangSeng = new Person(1L, "唐三藏", new ArrayList<>());

//        PersonRelation tangSengToSunWuKong = new PersonRelation(null,RelationType.MENTORSHIP);
//        PersonRelation tangSengToZhuBajie = new PersonRelation(null,RelationType.MENTORSHIP);
//        PersonRelation tangSengToShaWujing = new PersonRelation(null,RelationType.MENTORSHIP);

        tangSeng.getRelationTypes().add(sunWuKong);
        tangSeng.getRelationTypes().add(zhuBajie);
        tangSeng.getRelationTypes().add(shaWujing);

        sunWuKong.getRelationTypes().add(tangSeng);
        zhuBajie.getRelationTypes().add(tangSeng);
        shaWujing.getRelationTypes().add(tangSeng);

        personNeo4J.save(tangSeng);
        Optional<Person> asse = personNeo4J.findById(1L);
        asse.stream().findAny();
//        personNeo4J.save(sunWuKong);
//        personNeo4J.save(zhuBajie);
//        personNeo4J.save(shaWujing);
    }

}

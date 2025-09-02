package com.andy.springdemo.dao;

import com.andy.springdemo.entity.entity.Person;
import org.springframework.data.neo4j.repository.Neo4jRepository;

/**
 * @author b50011366
 * @description: TODO UserNeo4j
 * @date 2024/10/23 15:04
 */
public interface PersonNeo4j extends Neo4jRepository<Person,Long> {
}

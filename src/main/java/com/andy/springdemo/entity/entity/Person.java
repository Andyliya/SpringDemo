package com.andy.springdemo.entity.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Node("Person")
public class Person implements Serializable {
    @Id
    private Long id;
    @Property
    private String name;
    @Relationship(type = "MENTORSHIP")
    private List<Person> relationTypes;
    @Serial
    private static final long serialVersionUID = 1L;
}

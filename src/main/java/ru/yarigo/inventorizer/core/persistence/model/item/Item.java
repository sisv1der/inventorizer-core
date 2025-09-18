package ru.yarigo.inventorizer.core.persistence.model.item;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.util.Optional;

@Node("Item")
@Data
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(onlyExplicitlyIncluded = true)
public class Item {
    @Id
    @GeneratedValue
    @EqualsAndHashCode.Include
    @ToString.Include
    private Long id;

    @ToString.Include
    private String name;

    @ToString.Include
    private String description;

    @Relationship(type = "IN_LOCATION")
    private Location location;

    @Relationship(type = "IN_CATEGORY")
    private Category category;

    public Item(String name, String description, Location location, Category category) {
        this.name = name;
        this.description = description;
        this.location = location;
        this.category = category;
    }
}

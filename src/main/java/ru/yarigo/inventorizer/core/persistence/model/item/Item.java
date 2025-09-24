package ru.yarigo.inventorizer.core.persistence.model.item;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.util.UUID;

@Node("Item")
@Data
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(onlyExplicitlyIncluded = true)
public class Item {
    @Id
    @EqualsAndHashCode.Include
    @ToString.Include
    private UUID id = UUID.randomUUID();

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

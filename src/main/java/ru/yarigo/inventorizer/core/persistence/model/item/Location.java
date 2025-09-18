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

@Node("Location")
@Data
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(onlyExplicitlyIncluded = true)
public class Location {
    @Id
    @GeneratedValue
    @EqualsAndHashCode.Include
    @ToString.Include
    private Long id;

    @ToString.Include
    private String name;

    @ToString.Include
    private String description;

    @Relationship(type = "CHILD_OF")
    private Location parent;

    public Location(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public Optional<Location> getParent() {
        return Optional.ofNullable(parent);
    }
}

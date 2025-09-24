package ru.yarigo.inventorizer.core.persistence.repository.item;

import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.QueryByExampleExecutor;
import org.springframework.stereotype.Repository;
import ru.yarigo.inventorizer.core.persistence.model.item.Item;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ItemRepository extends Neo4jRepository<Item, UUID>, QueryByExampleExecutor<Item> {
    @Query("""
    MATCH (i:Item)-[:IN_LOCATION]->(l:Location),
          (i)-[:IN_CATEGORY]->(c:Category)
    WHERE l.id = $locationId AND c.id = $categoryId AND i.name = $name
    RETURN i
    """)
    Optional<Item> findByNameAndCategoryIdAndLocationId(String name, UUID categoryId, UUID locationId);

    @Query("""
    MATCH (i:Item)
    WHERE i.id = $id
    DETACH DELETE i
    """)
    void detachDeleteById(UUID id);
}

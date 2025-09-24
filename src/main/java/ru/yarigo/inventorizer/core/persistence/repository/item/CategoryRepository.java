package ru.yarigo.inventorizer.core.persistence.repository.item;

import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.stereotype.Repository;
import ru.yarigo.inventorizer.core.persistence.model.item.Category;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface CategoryRepository extends Neo4jRepository<Category, UUID> {
    @Query("""
    MATCH (c:Category {name: $name})-[:CHILD_OF]->(p:Category {id: $parentId})
    RETURN c
    """)
    Optional<Category> findByNameAndParentId(String name, UUID parentId);

    @Query("""
    MATCH (c:Category)
    WHERE c.name = $name AND NOT (c)-[:CHILD_OF]->(:Category)
    RETURN c
    """)
    Optional<Category> findByNameAndParentIsNull(String name);

    @Query("""
    MATCH (c:Category)
    WHERE c.id = $id
        AND NOT ()-[:CHILD_OF]->(c)
        AND NOT (c)<-[:IN_CATEGORY]-()
    DETACH DELETE c
    """)
    Optional<Category> hasIncomingRelations(UUID id);

    @Query("""
    MATCH (c:Category)
    DETACH DELETE
    """)
    void detachDeleteById(UUID id);
}

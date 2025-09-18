package ru.yarigo.inventorizer.core.persistence.repository.item;

import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.stereotype.Repository;
import ru.yarigo.inventorizer.core.persistence.model.item.Location;

import java.util.Optional;

@Repository
public interface LocationRepository extends Neo4jRepository<Location, Long> {
    @Query("""
    MATCH (l:Location {name: $name})-[:CHILD_OF]->(p:Location {id: $parentId})
    RETURN l
    """)
    Optional<Location> findByNameAndParentId(String name, Long parentId);

    @Query("""
    MATCH (l:Location)
    WHERE l.name = $name AND NOT (l)-[:CHILD_OF]->(:Location)
    RETURN l
    """)
    Optional<Location> findByNameAndParentIsNull(String name);

    @Query("""
    MATCH (l:Location)
    WHERE l.id = $id
        AND NOT ()-[:CHILD_OF]->(l)
        AND NOT (l)<-[:IN_LOCATION]-()
    RETURN l
    """)
    Optional<Location> hasIncomingRelations(Long id);

    @Query("""
    MATCH (l:Location)
    DETACH DELETE l
    """)
    void detachDeleteById(Long id);
}

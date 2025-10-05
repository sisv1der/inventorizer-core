package ru.yarigo.inventorizer.core.service.item;


public interface NodeService<C, R, U, ID>{
    R createNode(C node);
    R findNodeById(ID id);
    R updateNode(ID id, U node);
    void deleteNode(ID id);
}

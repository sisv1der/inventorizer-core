package ru.yarigo.inventorizer.core.service.item;

public interface NodeServicePatchable<C, R, U, P, ID> extends NodeService<C, R, U, ID> {
    R patchNode(ID id, P node);
}

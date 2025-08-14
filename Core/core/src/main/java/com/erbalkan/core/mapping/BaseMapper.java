package com.erbalkan.core.mapping;

import java.util.List;

public interface BaseMapper<E, D> {
    D toDto(E entity);                      // entity den DTO'ya dönüştür
    E toEntity(D dto);                      // DTO'dan entity'ye dönüştür
    List<D> toDtoList(List<E> entities);    // entity listesinden DTO listesine dönüştür
    List<E> toEntityList(List<D> dtos);     // DTO listesinden entity listesine dönüştür
}

package com.erbalkan.core.mapping;

import org.mapstruct.factory.Mappers;

public class MapperService {

    // Generic Mapper Instance döndürür
    public static <T> T getMapper(Class<T> mapperClass) {
        // MapStruct kullanarak mapper sınıfını alır
        // Mappers.getMapper(mapperClass) ile mapper sınıfını alıyoruz.
        return Mappers.getMapper(mapperClass);
    }
}

// 📌 Bu yapı sayesinde tek satırla mapper alabileceğiz:

// MapperService.getMapper(MyMapper.class); şeklinde kullanabiliriz.
// Örn: UserMapper mapper = MapperService.getMapper(UserMapper.class);


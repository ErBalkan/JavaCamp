package com.erbalkan.core.service;

import java.util.List;

import com.erbalkan.core.result.abstracts.IDataResult;
import com.erbalkan.core.result.abstracts.IResult;

public interface IService<T, TID> {
    IDataResult<T> getById(TID id); // ID'ye göre tek bir nesne getirir
    IDataResult<List<T>> getAll();  // Tüm nesneleri getirir
    IResult add(T entity);          // Yeni bir nesne ekler
    IResult update(T entity);       // Mevcut bir nesneyi günceller
    IResult delete(T entity);       // Mevcut bir nesneyi siler
}

package com.centaline.hdc.service.impl;


public interface IBaseDao<K,T> {
    K insert(K t);

    Integer markForDelete(T t);

    Integer updateById(K t);

    K getById(T t);
}

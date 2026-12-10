package com.fasterxml.jackson.databind.util;

/* JADX INFO: loaded from: classes14.dex */
public interface LookupCache<K, V> {
    Object get(Object obj);

    Object putIfAbsent(Object obj, Object obj2);
}

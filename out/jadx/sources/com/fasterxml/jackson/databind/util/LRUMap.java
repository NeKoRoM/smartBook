package com.fasterxml.jackson.databind.util;

import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes12.dex */
public class LRUMap<K, V> implements LookupCache<K, V>, Serializable {

    /* JADX INFO: renamed from: b */
    protected final transient int f71546b;

    /* JADX INFO: renamed from: c */
    protected final transient ConcurrentHashMap f71547c;

    public LRUMap(int i3, int i4) {
        this.f71547c = new ConcurrentHashMap(i3, 0.8f, 4);
        this.f71546b = i4;
    }

    /* JADX INFO: renamed from: a */
    public void m65598a() {
        this.f71547c.clear();
    }

    /* JADX INFO: renamed from: b */
    public Object m65599b(Object obj, Object obj2) {
        if (this.f71547c.size() >= this.f71546b) {
            synchronized (this) {
                try {
                    if (this.f71547c.size() >= this.f71546b) {
                        m65598a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f71547c.put(obj, obj2);
    }

    @Override // com.fasterxml.jackson.databind.util.LookupCache
    public Object get(Object obj) {
        return this.f71547c.get(obj);
    }

    @Override // com.fasterxml.jackson.databind.util.LookupCache
    public Object putIfAbsent(Object obj, Object obj2) {
        if (this.f71547c.size() >= this.f71546b) {
            synchronized (this) {
                try {
                    if (this.f71547c.size() >= this.f71546b) {
                        m65598a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f71547c.putIfAbsent(obj, obj2);
    }
}

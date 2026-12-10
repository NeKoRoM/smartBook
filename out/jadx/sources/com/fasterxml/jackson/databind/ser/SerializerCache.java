package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap;
import com.fasterxml.jackson.databind.util.TypeKey;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes13.dex */
public final class SerializerCache {

    /* JADX INFO: renamed from: a */
    private final HashMap f71225a = new HashMap(64);

    /* JADX INFO: renamed from: b */
    private final AtomicReference f71226b = new AtomicReference();

    /* JADX INFO: renamed from: a */
    private final synchronized ReadOnlyClassToSerializerMap m65061a() {
        ReadOnlyClassToSerializerMap readOnlyClassToSerializerMapM65127b;
        readOnlyClassToSerializerMapM65127b = (ReadOnlyClassToSerializerMap) this.f71226b.get();
        if (readOnlyClassToSerializerMapM65127b == null) {
            readOnlyClassToSerializerMapM65127b = ReadOnlyClassToSerializerMap.m65127b(this.f71225a);
            this.f71226b.set(readOnlyClassToSerializerMapM65127b);
        }
        return readOnlyClassToSerializerMapM65127b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public void m65062b(JavaType javaType, JsonSerializer jsonSerializer, SerializerProvider serializerProvider) {
        synchronized (this) {
            try {
                if (this.f71225a.put(new TypeKey(javaType, false), jsonSerializer) == null) {
                    this.f71226b.set(null);
                }
                if (jsonSerializer instanceof ResolvableSerializer) {
                    ((ResolvableSerializer) jsonSerializer).mo65060a(serializerProvider);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public void m65063c(Class cls, JavaType javaType, JsonSerializer jsonSerializer, SerializerProvider serializerProvider) {
        synchronized (this) {
            try {
                Object objPut = this.f71225a.put(new TypeKey(cls, false), jsonSerializer);
                Object objPut2 = this.f71225a.put(new TypeKey(javaType, false), jsonSerializer);
                if (objPut == null || objPut2 == null) {
                    this.f71226b.set(null);
                }
                if (jsonSerializer instanceof ResolvableSerializer) {
                    ((ResolvableSerializer) jsonSerializer).mo65060a(serializerProvider);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m65064d(JavaType javaType, JsonSerializer jsonSerializer) {
        synchronized (this) {
            try {
                if (this.f71225a.put(new TypeKey(javaType, true), jsonSerializer) == null) {
                    this.f71226b.set(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m65065e(Class cls, JsonSerializer jsonSerializer) {
        synchronized (this) {
            try {
                if (this.f71225a.put(new TypeKey(cls, true), jsonSerializer) == null) {
                    this.f71226b.set(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public ReadOnlyClassToSerializerMap m65066f() {
        ReadOnlyClassToSerializerMap readOnlyClassToSerializerMap = (ReadOnlyClassToSerializerMap) this.f71226b.get();
        return readOnlyClassToSerializerMap != null ? readOnlyClassToSerializerMap : m65061a();
    }

    /* JADX INFO: renamed from: g */
    public JsonSerializer m65067g(JavaType javaType) {
        JsonSerializer jsonSerializer;
        synchronized (this) {
            jsonSerializer = (JsonSerializer) this.f71225a.get(new TypeKey(javaType, true));
        }
        return jsonSerializer;
    }

    /* JADX INFO: renamed from: h */
    public JsonSerializer m65068h(Class cls) {
        JsonSerializer jsonSerializer;
        synchronized (this) {
            jsonSerializer = (JsonSerializer) this.f71225a.get(new TypeKey(cls, true));
        }
        return jsonSerializer;
    }

    /* JADX INFO: renamed from: i */
    public JsonSerializer m65069i(JavaType javaType) {
        JsonSerializer jsonSerializer;
        synchronized (this) {
            jsonSerializer = (JsonSerializer) this.f71225a.get(new TypeKey(javaType, false));
        }
        return jsonSerializer;
    }

    /* JADX INFO: renamed from: j */
    public JsonSerializer m65070j(Class cls) {
        JsonSerializer jsonSerializer;
        synchronized (this) {
            jsonSerializer = (JsonSerializer) this.f71225a.get(new TypeKey(cls, false));
        }
        return jsonSerializer;
    }
}

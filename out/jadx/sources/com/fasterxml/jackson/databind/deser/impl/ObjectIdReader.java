package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.annotation.ObjectIdResolver;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class ObjectIdReader implements Serializable {

    /* JADX INFO: renamed from: b */
    protected final JavaType f70552b;

    /* JADX INFO: renamed from: c */
    public final PropertyName f70553c;

    /* JADX INFO: renamed from: d */
    public final ObjectIdGenerator f70554d;

    /* JADX INFO: renamed from: f */
    public final ObjectIdResolver f70555f;

    /* JADX INFO: renamed from: g */
    protected final JsonDeserializer f70556g;

    /* JADX INFO: renamed from: h */
    public final SettableBeanProperty f70557h;

    protected ObjectIdReader(JavaType javaType, PropertyName propertyName, ObjectIdGenerator objectIdGenerator, JsonDeserializer jsonDeserializer, SettableBeanProperty settableBeanProperty, ObjectIdResolver objectIdResolver) {
        this.f70552b = javaType;
        this.f70553c = propertyName;
        this.f70554d = objectIdGenerator;
        this.f70555f = objectIdResolver;
        this.f70556g = jsonDeserializer;
        this.f70557h = settableBeanProperty;
    }

    /* JADX INFO: renamed from: a */
    public static ObjectIdReader m63994a(JavaType javaType, PropertyName propertyName, ObjectIdGenerator objectIdGenerator, JsonDeserializer jsonDeserializer, SettableBeanProperty settableBeanProperty, ObjectIdResolver objectIdResolver) {
        return new ObjectIdReader(javaType, propertyName, objectIdGenerator, jsonDeserializer, settableBeanProperty, objectIdResolver);
    }

    /* JADX INFO: renamed from: b */
    public JsonDeserializer m63995b() {
        return this.f70556g;
    }

    /* JADX INFO: renamed from: c */
    public JavaType m63996c() {
        return this.f70552b;
    }

    /* JADX INFO: renamed from: d */
    public boolean m63997d(String str, JsonParser jsonParser) {
        return this.f70554d.m61827e(str, jsonParser);
    }

    /* JADX INFO: renamed from: e */
    public boolean m63998e() {
        return this.f70554d.m61829g();
    }

    /* JADX INFO: renamed from: f */
    public Object m63999f(JsonParser jsonParser, DeserializationContext deserializationContext) {
        return this.f70556g.deserialize(jsonParser, deserializationContext);
    }
}

package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.core.SerializableString;
import com.fasterxml.jackson.core.p195io.SerializedString;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.PropertyName;

/* JADX INFO: loaded from: classes14.dex */
public final class ObjectIdWriter {

    /* JADX INFO: renamed from: a */
    public final JavaType f71248a;

    /* JADX INFO: renamed from: b */
    public final SerializableString f71249b;

    /* JADX INFO: renamed from: c */
    public final ObjectIdGenerator f71250c;

    /* JADX INFO: renamed from: d */
    public final JsonSerializer f71251d;

    /* JADX INFO: renamed from: e */
    public final boolean f71252e;

    protected ObjectIdWriter(JavaType javaType, SerializableString serializableString, ObjectIdGenerator objectIdGenerator, JsonSerializer jsonSerializer, boolean z2) {
        this.f71248a = javaType;
        this.f71249b = serializableString;
        this.f71250c = objectIdGenerator;
        this.f71251d = jsonSerializer;
        this.f71252e = z2;
    }

    /* JADX INFO: renamed from: a */
    public static ObjectIdWriter m65113a(JavaType javaType, PropertyName propertyName, ObjectIdGenerator objectIdGenerator, boolean z2) {
        String strM63331c = propertyName == null ? null : propertyName.m63331c();
        return new ObjectIdWriter(javaType, strM63331c != null ? new SerializedString(strM63331c) : null, objectIdGenerator, null, z2);
    }

    /* JADX INFO: renamed from: b */
    public ObjectIdWriter m65114b(boolean z2) {
        return z2 == this.f71252e ? this : new ObjectIdWriter(this.f71248a, this.f71249b, this.f71250c, this.f71251d, z2);
    }

    /* JADX INFO: renamed from: c */
    public ObjectIdWriter m65115c(JsonSerializer jsonSerializer) {
        return new ObjectIdWriter(this.f71248a, this.f71249b, this.f71250c, jsonSerializer, this.f71252e);
    }
}

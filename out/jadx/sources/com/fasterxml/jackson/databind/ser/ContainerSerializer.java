package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ContainerSerializer<T> extends StdSerializer<T> {
    protected ContainerSerializer(JavaType javaType) {
        super(javaType);
    }

    protected ContainerSerializer(ContainerSerializer containerSerializer) {
        super(containerSerializer.f71405b, false);
    }

    protected ContainerSerializer(Class cls) {
        super(cls);
    }

    protected ContainerSerializer(Class cls, boolean z2) {
        super(cls, z2);
    }

    /* JADX INFO: renamed from: x */
    protected abstract ContainerSerializer mo65038x(TypeSerializer typeSerializer);

    /* JADX INFO: renamed from: y */
    public abstract boolean mo65039y(Object obj);

    /* JADX INFO: renamed from: z */
    public ContainerSerializer m65040z(TypeSerializer typeSerializer) {
        return typeSerializer == null ? this : mo65038x(typeSerializer);
    }
}

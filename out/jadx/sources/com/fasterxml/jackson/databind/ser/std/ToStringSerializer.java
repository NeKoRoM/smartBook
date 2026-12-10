package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;

/* JADX INFO: loaded from: classes14.dex */
@JacksonStdImpl
public class ToStringSerializer extends ToStringSerializerBase {

    /* JADX INFO: renamed from: d */
    public static final ToStringSerializer f71406d = new ToStringSerializer();

    public ToStringSerializer() {
        super(Object.class);
    }

    public ToStringSerializer(Class cls) {
        super(cls);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.ToStringSerializerBase
    /* JADX INFO: renamed from: x */
    public final String mo65245x(Object obj) {
        return obj.toString();
    }
}

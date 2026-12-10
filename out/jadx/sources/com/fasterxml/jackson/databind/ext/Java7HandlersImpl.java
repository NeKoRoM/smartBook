package com.fasterxml.jackson.databind.ext;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;

/* JADX INFO: loaded from: classes9.dex */
public class Java7HandlersImpl extends Java7Handlers {

    /* JADX INFO: renamed from: b */
    private final Class f70792b;

    @Override // com.fasterxml.jackson.databind.ext.Java7Handlers
    /* JADX INFO: renamed from: a */
    public JsonDeserializer mo64386a(Class cls) {
        if (cls == this.f70792b) {
            return new NioPathDeserializer();
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.ext.Java7Handlers
    /* JADX INFO: renamed from: b */
    public JsonSerializer mo64387b(Class cls) {
        if (this.f70792b.isAssignableFrom(cls)) {
            return new NioPathSerializer();
        }
        return null;
    }
}

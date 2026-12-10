package com.fasterxml.jackson.databind.module;

import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.KeyDeserializer;
import com.fasterxml.jackson.databind.deser.KeyDeserializers;
import com.fasterxml.jackson.databind.type.ClassKey;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes10.dex */
public class SimpleKeyDeserializers implements KeyDeserializers, Serializable {

    /* JADX INFO: renamed from: b */
    protected HashMap f71094b;

    @Override // com.fasterxml.jackson.databind.deser.KeyDeserializers
    /* JADX INFO: renamed from: a */
    public KeyDeserializer mo63825a(JavaType javaType, DeserializationConfig deserializationConfig, BeanDescription beanDescription) {
        HashMap map = this.f71094b;
        if (map == null) {
            return null;
        }
        return (KeyDeserializer) map.get(new ClassKey(javaType.m63133s()));
    }
}

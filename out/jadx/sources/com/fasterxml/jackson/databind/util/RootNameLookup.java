package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.type.ClassKey;
import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
public class RootNameLookup implements Serializable {

    /* JADX INFO: renamed from: b */
    protected transient LRUMap f71569b = new LRUMap(20, 200);

    /* JADX INFO: renamed from: a */
    public PropertyName m65627a(JavaType javaType, MapperConfig mapperConfig) {
        return m65628b(javaType.m63133s(), mapperConfig);
    }

    /* JADX INFO: renamed from: b */
    public PropertyName m65628b(Class cls, MapperConfig mapperConfig) {
        ClassKey classKey = new ClassKey(cls);
        PropertyName propertyName = (PropertyName) this.f71569b.get(classKey);
        if (propertyName != null) {
            return propertyName;
        }
        PropertyName propertyNameMo62879U = mapperConfig.m63508g().mo62879U(mapperConfig.m63498D(cls).mo62959s());
        if (propertyNameMo62879U == null || !propertyNameMo62879U.m63333e()) {
            propertyNameMo62879U = PropertyName.m63329a(cls.getSimpleName());
        }
        this.f71569b.m65599b(classKey, propertyNameMo62879U);
        return propertyNameMo62879U;
    }
}

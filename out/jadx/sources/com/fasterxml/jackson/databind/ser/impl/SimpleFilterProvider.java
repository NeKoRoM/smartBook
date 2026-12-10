package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.databind.ser.BeanPropertyFilter;
import com.fasterxml.jackson.databind.ser.FilterProvider;
import com.fasterxml.jackson.databind.ser.PropertyFilter;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class SimpleFilterProvider extends FilterProvider implements Serializable {

    /* JADX INFO: renamed from: b */
    protected final Map f71280b;

    /* JADX INFO: renamed from: c */
    protected PropertyFilter f71281c;

    /* JADX INFO: renamed from: d */
    protected boolean f71282d;

    @Override // com.fasterxml.jackson.databind.ser.FilterProvider
    /* JADX INFO: renamed from: a */
    public BeanPropertyFilter mo65052a(Object obj) {
        throw new UnsupportedOperationException("Access to deprecated filters not supported");
    }

    @Override // com.fasterxml.jackson.databind.ser.FilterProvider
    /* JADX INFO: renamed from: b */
    public PropertyFilter mo65053b(Object obj, Object obj2) {
        PropertyFilter propertyFilter = (PropertyFilter) this.f71280b.get(obj);
        if (propertyFilter != null || (propertyFilter = this.f71281c) != null || !this.f71282d) {
            return propertyFilter;
        }
        throw new IllegalArgumentException("No filter configured with id '" + obj + "' (type " + obj.getClass().getName() + ")");
    }
}

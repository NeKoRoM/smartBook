package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.BeanPropertyFilter;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.fasterxml.jackson.databind.ser.PropertyFilter;
import com.fasterxml.jackson.databind.ser.PropertyWriter;
import java.io.Serializable;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public class SimpleBeanPropertyFilter implements BeanPropertyFilter, PropertyFilter {

    /* JADX INFO: loaded from: classes14.dex */
    public static class FilterExceptFilter extends SimpleBeanPropertyFilter implements Serializable {

        /* JADX INFO: renamed from: b */
        protected final Set f71277b;

        @Override // com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter
        /* JADX INFO: renamed from: d */
        protected boolean mo65137d(BeanPropertyWriter beanPropertyWriter) {
            return this.f71277b.contains(beanPropertyWriter.getName());
        }

        @Override // com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter
        /* JADX INFO: renamed from: e */
        protected boolean mo65138e(PropertyWriter propertyWriter) {
            return this.f71277b.contains(propertyWriter.getName());
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static class SerializeExceptFilter extends SimpleBeanPropertyFilter implements Serializable {

        /* JADX INFO: renamed from: c */
        static final SerializeExceptFilter f71278c = new SerializeExceptFilter();

        /* JADX INFO: renamed from: b */
        protected final Set f71279b = Collections.emptySet();

        SerializeExceptFilter() {
        }

        @Override // com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter
        /* JADX INFO: renamed from: d */
        protected boolean mo65137d(BeanPropertyWriter beanPropertyWriter) {
            return !this.f71279b.contains(beanPropertyWriter.getName());
        }

        @Override // com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter
        /* JADX INFO: renamed from: e */
        protected boolean mo65138e(PropertyWriter propertyWriter) {
            return !this.f71279b.contains(propertyWriter.getName());
        }
    }

    protected SimpleBeanPropertyFilter() {
    }

    /* JADX INFO: renamed from: c */
    public static PropertyFilter m65136c(final BeanPropertyFilter beanPropertyFilter) {
        return new PropertyFilter() { // from class: com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter.1
            @Override // com.fasterxml.jackson.databind.ser.PropertyFilter
            /* JADX INFO: renamed from: b */
            public void mo65059b(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, PropertyWriter propertyWriter) {
                beanPropertyFilter.mo64962a(obj, jsonGenerator, serializerProvider, (BeanPropertyWriter) propertyWriter);
            }
        };
    }

    @Override // com.fasterxml.jackson.databind.ser.BeanPropertyFilter
    /* JADX INFO: renamed from: a */
    public void mo64962a(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, BeanPropertyWriter beanPropertyWriter) {
        if (mo65137d(beanPropertyWriter)) {
            beanPropertyWriter.mo64967g(obj, jsonGenerator, serializerProvider);
        } else {
            if (jsonGenerator.mo61937g()) {
                return;
            }
            beanPropertyWriter.mo64968i(obj, jsonGenerator, serializerProvider);
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.PropertyFilter
    /* JADX INFO: renamed from: b */
    public void mo65059b(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, PropertyWriter propertyWriter) {
        if (mo65138e(propertyWriter)) {
            propertyWriter.mo64967g(obj, jsonGenerator, serializerProvider);
        } else {
            if (jsonGenerator.mo61937g()) {
                return;
            }
            propertyWriter.mo64968i(obj, jsonGenerator, serializerProvider);
        }
    }

    /* JADX INFO: renamed from: d */
    protected boolean mo65137d(BeanPropertyWriter beanPropertyWriter) {
        return true;
    }

    /* JADX INFO: renamed from: e */
    protected boolean mo65138e(PropertyWriter propertyWriter) {
        return true;
    }
}

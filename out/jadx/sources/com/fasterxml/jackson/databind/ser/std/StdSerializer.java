package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitable;
import com.fasterxml.jackson.databind.jsonschema.SchemaAware;
import com.fasterxml.jackson.databind.ser.FilterProvider;
import com.fasterxml.jackson.databind.ser.PropertyFilter;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.Converter;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class StdSerializer<T> extends JsonSerializer<T> implements JsonFormatVisitable, SchemaAware, Serializable {

    /* JADX INFO: renamed from: c */
    private static final Object f71404c = new Object();

    /* JADX INFO: renamed from: b */
    protected final Class f71405b;

    protected StdSerializer(JavaType javaType) {
        this.f71405b = javaType.m63133s();
    }

    protected StdSerializer(StdSerializer stdSerializer) {
        this.f71405b = stdSerializer.f71405b;
    }

    protected StdSerializer(Class cls) {
        this.f71405b = cls;
    }

    protected StdSerializer(Class cls, boolean z2) {
        this.f71405b = cls;
    }

    /* JADX INFO: renamed from: k */
    protected static final boolean m65308k(Object obj, Object obj2) {
        return (obj == null || obj2 == null) ? false : true;
    }

    /* JADX INFO: renamed from: m */
    protected static final boolean m65309m(Collection collection) {
        return (collection == null || collection.isEmpty()) ? false : true;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: c */
    public Class mo63176c() {
        return this.f71405b;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: f */
    public abstract void mo63179f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider);

    /* JADX INFO: renamed from: n */
    protected JsonSerializer m65310n(SerializerProvider serializerProvider, BeanProperty beanProperty) {
        Object objMo62897g;
        if (beanProperty == null) {
            return null;
        }
        AnnotatedMember annotatedMemberMo62967a = beanProperty.mo62967a();
        AnnotationIntrospector annotationIntrospectorM63383Z = serializerProvider.m63383Z();
        if (annotatedMemberMo62967a == null || (objMo62897g = annotationIntrospectorM63383Z.mo62897g(annotatedMemberMo62967a)) == null) {
            return null;
        }
        return serializerProvider.mo63410x0(annotatedMemberMo62967a, objMo62897g);
    }

    /* JADX INFO: renamed from: o */
    protected JsonSerializer m65311o(SerializerProvider serializerProvider, BeanProperty beanProperty, JsonSerializer jsonSerializer) {
        Object obj = f71404c;
        Map identityHashMap = (Map) serializerProvider.m63384a0(obj);
        if (identityHashMap == null) {
            identityHashMap = new IdentityHashMap();
            serializerProvider.m63412y0(obj, identityHashMap);
        } else if (identityHashMap.get(beanProperty) != null) {
            return jsonSerializer;
        }
        identityHashMap.put(beanProperty, Boolean.TRUE);
        try {
            JsonSerializer jsonSerializerM65312p = m65312p(serializerProvider, beanProperty, jsonSerializer);
            return jsonSerializerM65312p != null ? serializerProvider.m63395m0(jsonSerializerM65312p, beanProperty) : jsonSerializer;
        } finally {
            identityHashMap.remove(beanProperty);
        }
    }

    /* JADX INFO: renamed from: p */
    protected JsonSerializer m65312p(SerializerProvider serializerProvider, BeanProperty beanProperty, JsonSerializer jsonSerializer) throws JsonMappingException {
        AnnotatedMember annotatedMemberMo62967a;
        Object objMo62880V;
        AnnotationIntrospector annotationIntrospectorM63383Z = serializerProvider.m63383Z();
        if (!m65308k(annotationIntrospectorM63383Z, beanProperty) || (annotatedMemberMo62967a = beanProperty.mo62967a()) == null || (objMo62880V = annotationIntrospectorM63383Z.mo62880V(annotatedMemberMo62967a)) == null) {
            return jsonSerializer;
        }
        Converter converterM62981k = serializerProvider.m62981k(beanProperty.mo62967a(), objMo62880V);
        JavaType javaTypeMo63985b = converterM62981k.mo63985b(serializerProvider.mo62983n());
        if (jsonSerializer == null && !javaTypeMo63985b.m63106K()) {
            jsonSerializer = serializerProvider.m63378U(javaTypeMo63985b);
        }
        return new StdDelegatingSerializer(converterM62981k, javaTypeMo63985b, jsonSerializer);
    }

    /* JADX INFO: renamed from: q */
    protected Boolean m65313q(SerializerProvider serializerProvider, BeanProperty beanProperty, Class cls, JsonFormat.Feature feature) {
        JsonFormat.Value valueM65314r = m65314r(serializerProvider, beanProperty, cls);
        if (valueM65314r != null) {
            return valueM65314r.m61769e(feature);
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    protected JsonFormat.Value m65314r(SerializerProvider serializerProvider, BeanProperty beanProperty, Class cls) {
        return beanProperty != null ? beanProperty.mo62969c(serializerProvider.mo62982m(), cls) : serializerProvider.m63387d0(cls);
    }

    /* JADX INFO: renamed from: s */
    protected JsonInclude.Value m65315s(SerializerProvider serializerProvider, BeanProperty beanProperty, Class cls) {
        return beanProperty != null ? beanProperty.mo62970d(serializerProvider.mo62982m(), cls) : serializerProvider.m63388e0(cls);
    }

    /* JADX INFO: renamed from: t */
    protected PropertyFilter m65316t(SerializerProvider serializerProvider, Object obj, Object obj2) {
        FilterProvider filterProviderM63389f0 = serializerProvider.m63389f0();
        if (filterProviderM63389f0 != null) {
            return filterProviderM63389f0.mo65053b(obj, obj2);
        }
        return (PropertyFilter) serializerProvider.m62988s(mo63176c(), "Cannot resolve PropertyFilter with id '" + obj + "'; no FilterProvider configured");
    }

    /* JADX INFO: renamed from: u */
    protected boolean m65317u(JsonSerializer jsonSerializer) {
        return ClassUtil.m65496O(jsonSerializer);
    }

    /* JADX INFO: renamed from: v */
    public void m65318v(SerializerProvider serializerProvider, Throwable th, Object obj, int i3) throws IOException {
        while ((th instanceof InvocationTargetException) && th.getCause() != null) {
            th = th.getCause();
        }
        ClassUtil.m65523h0(th);
        boolean z2 = serializerProvider == null || serializerProvider.m63399q0(SerializationFeature.WRAP_EXCEPTIONS);
        if (th instanceof IOException) {
            if (!z2 || !(th instanceof JacksonException)) {
                throw ((IOException) th);
            }
        } else if (!z2) {
            ClassUtil.m65527j0(th);
        }
        throw JsonMappingException.m63148t(th, obj, i3);
    }

    /* JADX INFO: renamed from: w */
    public void m65319w(SerializerProvider serializerProvider, Throwable th, Object obj, String str) throws IOException {
        while ((th instanceof InvocationTargetException) && th.getCause() != null) {
            th = th.getCause();
        }
        ClassUtil.m65523h0(th);
        boolean z2 = serializerProvider == null || serializerProvider.m63399q0(SerializationFeature.WRAP_EXCEPTIONS);
        if (th instanceof IOException) {
            if (!z2 || !(th instanceof JacksonException)) {
                throw ((IOException) th);
            }
        } else if (!z2) {
            ClassUtil.m65527j0(th);
        }
        throw JsonMappingException.m63149u(th, obj, str);
    }
}

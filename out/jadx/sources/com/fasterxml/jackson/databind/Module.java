package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.core.Versioned;
import com.fasterxml.jackson.databind.deser.BeanDeserializerModifier;
import com.fasterxml.jackson.databind.deser.Deserializers;
import com.fasterxml.jackson.databind.deser.KeyDeserializers;
import com.fasterxml.jackson.databind.deser.ValueInstantiators;
import com.fasterxml.jackson.databind.jsontype.NamedType;
import com.fasterxml.jackson.databind.ser.BeanSerializerModifier;
import com.fasterxml.jackson.databind.ser.Serializers;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public abstract class Module implements Versioned {

    /* JADX INFO: loaded from: classes11.dex */
    public interface SetupContext {
        /* JADX INFO: renamed from: a */
        void mo63199a(AbstractTypeResolver abstractTypeResolver);

        /* JADX INFO: renamed from: b */
        void mo63200b(Serializers serializers);

        /* JADX INFO: renamed from: c */
        void mo63201c(Deserializers deserializers);

        /* JADX INFO: renamed from: d */
        void mo63202d(ValueInstantiators valueInstantiators);

        /* JADX INFO: renamed from: e */
        void mo63203e(AnnotationIntrospector annotationIntrospector);

        /* JADX INFO: renamed from: f */
        boolean mo63204f(MapperFeature mapperFeature);

        /* JADX INFO: renamed from: g */
        void mo63205g(KeyDeserializers keyDeserializers);

        /* JADX INFO: renamed from: h */
        void mo63206h(NamedType... namedTypeArr);

        /* JADX INFO: renamed from: i */
        void mo63207i(Serializers serializers);

        /* JADX INFO: renamed from: j */
        void mo63208j(AnnotationIntrospector annotationIntrospector);

        /* JADX INFO: renamed from: k */
        boolean mo63209k(DeserializationFeature deserializationFeature);

        /* JADX INFO: renamed from: l */
        void mo63210l(Class cls, Class cls2);

        /* JADX INFO: renamed from: m */
        void mo63211m(BeanSerializerModifier beanSerializerModifier);

        /* JADX INFO: renamed from: n */
        void mo63212n(BeanDeserializerModifier beanDeserializerModifier);

        /* JADX INFO: renamed from: o */
        void mo63213o(PropertyNamingStrategy propertyNamingStrategy);
    }

    /* JADX INFO: renamed from: a */
    public Iterable m63194a() {
        return Collections.emptyList();
    }

    /* JADX INFO: renamed from: b */
    public abstract String mo63195b();

    /* JADX INFO: renamed from: c */
    public Object mo63196c() {
        return getClass().getName();
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo63197d(SetupContext setupContext);

    /* JADX INFO: renamed from: e */
    public abstract Version mo63198e();
}

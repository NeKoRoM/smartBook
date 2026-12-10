package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.KeyDeserializer;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.deser.KeyDeserializers;
import com.fasterxml.jackson.databind.introspect.AnnotatedAndMetadata;
import com.fasterxml.jackson.databind.introspect.AnnotatedConstructor;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.EnumResolver;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public class StdKeyDeserializers implements KeyDeserializers, Serializable {
    /* JADX INFO: renamed from: c */
    private static KeyDeserializer m64298c(DeserializationConfig deserializationConfig, AnnotatedMember annotatedMember) {
        if (annotatedMember instanceof AnnotatedConstructor) {
            Constructor constructorMo64412b = ((AnnotatedConstructor) annotatedMember).mo64412b();
            if (deserializationConfig.m63504b()) {
                ClassUtil.m65520g(constructorMo64412b, deserializationConfig.m63500F(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
            }
            return new StdKeyDeserializer.StringCtorKeyDeserializer(constructorMo64412b);
        }
        Method methodMo64412b = ((AnnotatedMethod) annotatedMember).mo64412b();
        if (deserializationConfig.m63504b()) {
            ClassUtil.m65520g(methodMo64412b, deserializationConfig.m63500F(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        return new StdKeyDeserializer.StringFactoryKeyDeserializer(methodMo64412b);
    }

    /* JADX INFO: renamed from: d */
    private static AnnotatedMethod m64299d(List list) {
        Iterator it = list.iterator();
        AnnotatedMethod annotatedMethod = null;
        while (it.hasNext()) {
            AnnotatedAndMetadata annotatedAndMetadata = (AnnotatedAndMetadata) it.next();
            if (annotatedAndMetadata.f70802b != null) {
                if (annotatedMethod != null) {
                    throw new IllegalArgumentException("Multiple suitable annotated Creator factory methods to be used as the Key deserializer for type " + ClassUtil.m65505X(((AnnotatedMethod) annotatedAndMetadata.f70801a).mo64450k()));
                }
                annotatedMethod = (AnnotatedMethod) annotatedAndMetadata.f70801a;
            }
        }
        return annotatedMethod;
    }

    /* JADX INFO: renamed from: e */
    private static AnnotatedAndMetadata m64300e(BeanDescription beanDescription) {
        for (AnnotatedAndMetadata annotatedAndMetadata : beanDescription.mo62961u()) {
            AnnotatedConstructor annotatedConstructor = (AnnotatedConstructor) annotatedAndMetadata.f70801a;
            if (annotatedConstructor.mo64458w() == 1 && String.class == annotatedConstructor.mo64460y(0)) {
                return annotatedAndMetadata;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static KeyDeserializer m64301f(DeserializationConfig deserializationConfig, JavaType javaType, JsonDeserializer jsonDeserializer) {
        return new StdKeyDeserializer.DelegatingKD(javaType.m63133s(), jsonDeserializer);
    }

    /* JADX INFO: renamed from: g */
    public static KeyDeserializer m64302g(EnumResolver enumResolver) {
        return new StdKeyDeserializer.EnumKD(enumResolver, null);
    }

    /* JADX INFO: renamed from: i */
    public static KeyDeserializer m64303i(EnumResolver enumResolver, AnnotatedMethod annotatedMethod) {
        return new StdKeyDeserializer.EnumKD(enumResolver, annotatedMethod);
    }

    /* JADX INFO: renamed from: j */
    public static KeyDeserializer m64304j(DeserializationConfig deserializationConfig, JavaType javaType) {
        BeanDescription beanDescriptionM63006r0 = deserializationConfig.m63006r0(javaType);
        AnnotatedAndMetadata annotatedAndMetadataM64300e = m64300e(beanDescriptionM63006r0);
        if (annotatedAndMetadataM64300e != null && annotatedAndMetadataM64300e.f70802b != null) {
            return m64298c(deserializationConfig, (AnnotatedMember) annotatedAndMetadataM64300e.f70801a);
        }
        List listMo62963w = beanDescriptionM63006r0.mo62963w();
        listMo62963w.removeIf(new Predicate() { // from class: com.fasterxml.jackson.databind.deser.std.b
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return StdKeyDeserializers.m64305k((AnnotatedAndMetadata) obj);
            }
        });
        AnnotatedMethod annotatedMethodM64299d = m64299d(listMo62963w);
        if (annotatedMethodM64299d != null) {
            return m64298c(deserializationConfig, annotatedMethodM64299d);
        }
        if (annotatedAndMetadataM64300e != null) {
            return m64298c(deserializationConfig, (AnnotatedMember) annotatedAndMetadataM64300e.f70801a);
        }
        if (listMo62963w.isEmpty()) {
            return null;
        }
        return m64298c(deserializationConfig, (AnnotatedMember) ((AnnotatedAndMetadata) listMo62963w.get(0)).f70801a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static /* synthetic */ boolean m64305k(AnnotatedAndMetadata annotatedAndMetadata) {
        return (((AnnotatedMethod) annotatedAndMetadata.f70801a).mo64458w() == 1 && ((AnnotatedMethod) annotatedAndMetadata.f70801a).mo64460y(0) == String.class && annotatedAndMetadata.f70802b != JsonCreator.Mode.PROPERTIES) ? false : true;
    }

    @Override // com.fasterxml.jackson.databind.deser.KeyDeserializers
    /* JADX INFO: renamed from: a */
    public KeyDeserializer mo63825a(JavaType javaType, DeserializationConfig deserializationConfig, BeanDescription beanDescription) {
        Class clsM63133s = javaType.m63133s();
        if (clsM63133s.isPrimitive()) {
            clsM63133s = ClassUtil.m65537o0(clsM63133s);
        }
        return StdKeyDeserializer.m64289g(clsM63133s);
    }
}

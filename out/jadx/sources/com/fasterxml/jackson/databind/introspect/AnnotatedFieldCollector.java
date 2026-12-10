package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class AnnotatedFieldCollector extends CollectorBase {

    /* JADX INFO: renamed from: d */
    private final TypeFactory f70839d;

    /* JADX INFO: renamed from: e */
    private final ClassIntrospector.MixInResolver f70840e;

    /* JADX INFO: renamed from: f */
    private final boolean f70841f;

    /* JADX INFO: loaded from: classes5.dex */
    private static final class FieldBuilder {

        /* JADX INFO: renamed from: a */
        public final TypeResolutionContext f70842a;

        /* JADX INFO: renamed from: b */
        public final Field f70843b;

        /* JADX INFO: renamed from: c */
        public AnnotationCollector f70844c = AnnotationCollector.m64506e();

        public FieldBuilder(TypeResolutionContext typeResolutionContext, Field field) {
            this.f70842a = typeResolutionContext;
            this.f70843b = field;
        }

        /* JADX INFO: renamed from: a */
        public AnnotatedField m64482a() {
            return new AnnotatedField(this.f70842a, this.f70843b, this.f70844c.mo64508b());
        }
    }

    AnnotatedFieldCollector(AnnotationIntrospector annotationIntrospector, TypeFactory typeFactory, ClassIntrospector.MixInResolver mixInResolver, boolean z2) {
        super(annotationIntrospector);
        this.f70839d = typeFactory;
        this.f70840e = annotationIntrospector == null ? null : mixInResolver;
        this.f70841f = z2;
    }

    /* JADX INFO: renamed from: i */
    private void m64477i(Class cls, Class cls2, Map map) {
        FieldBuilder fieldBuilder;
        Iterator it = ClassUtil.m65546x(cls, cls2, true).iterator();
        while (it.hasNext()) {
            for (Field field : ((Class) it.next()).getDeclaredFields()) {
                if (m64479k(field) && (fieldBuilder = (FieldBuilder) map.get(field.getName())) != null) {
                    fieldBuilder.f70844c = m64579d(fieldBuilder.f70844c, field.getDeclaredAnnotations());
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private Map m64478j(TypeResolutionContext typeResolutionContext, JavaType javaType, Map map) {
        ClassIntrospector.MixInResolver mixInResolver;
        Class clsMo63541a;
        JavaType javaTypeMo63135u = javaType.mo63135u();
        if (javaTypeMo63135u == null) {
            return map;
        }
        Class clsM63133s = javaType.m63133s();
        Map mapM64478j = m64478j(new TypeResolutionContext.Basic(this.f70839d, javaTypeMo63135u.mo63126k()), javaTypeMo63135u, map);
        for (Field field : clsM63133s.getDeclaredFields()) {
            if (m64479k(field)) {
                if (mapM64478j == null) {
                    mapM64478j = new LinkedHashMap();
                }
                FieldBuilder fieldBuilder = new FieldBuilder(typeResolutionContext, field);
                if (this.f70841f) {
                    fieldBuilder.f70844c = m64579d(fieldBuilder.f70844c, field.getDeclaredAnnotations());
                }
                mapM64478j.put(field.getName(), fieldBuilder);
            }
        }
        if (mapM64478j != null && (mixInResolver = this.f70840e) != null && (clsMo63541a = mixInResolver.mo63541a(clsM63133s)) != null) {
            m64477i(clsMo63541a, clsM63133s, mapM64478j);
        }
        return mapM64478j;
    }

    /* JADX INFO: renamed from: k */
    private boolean m64479k(Field field) {
        return (field.isSynthetic() || Modifier.isStatic(field.getModifiers())) ? false : true;
    }

    /* JADX INFO: renamed from: m */
    public static List m64480m(AnnotationIntrospector annotationIntrospector, TypeResolutionContext typeResolutionContext, ClassIntrospector.MixInResolver mixInResolver, TypeFactory typeFactory, JavaType javaType, boolean z2) {
        return new AnnotatedFieldCollector(annotationIntrospector, typeFactory, mixInResolver, z2).m64481l(typeResolutionContext, javaType);
    }

    /* JADX INFO: renamed from: l */
    List m64481l(TypeResolutionContext typeResolutionContext, JavaType javaType) {
        Map mapM64478j = m64478j(typeResolutionContext, javaType, null);
        if (mapM64478j == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(mapM64478j.size());
        Iterator it = mapM64478j.values().iterator();
        while (it.hasNext()) {
            arrayList.add(((FieldBuilder) it.next()).m64482a());
        }
        return arrayList;
    }
}

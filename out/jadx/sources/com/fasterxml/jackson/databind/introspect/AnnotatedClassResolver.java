package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.type.TypeBindings;
import com.fasterxml.jackson.databind.util.Annotations;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class AnnotatedClassResolver {

    /* JADX INFO: renamed from: i */
    private static final Annotations f70821i = AnnotationCollector.m64505d();

    /* JADX INFO: renamed from: j */
    private static final Class f70822j = Object.class;

    /* JADX INFO: renamed from: k */
    private static final Class f70823k = Enum.class;

    /* JADX INFO: renamed from: l */
    private static final Class f70824l = List.class;

    /* JADX INFO: renamed from: m */
    private static final Class f70825m = Map.class;

    /* JADX INFO: renamed from: a */
    private final MapperConfig f70826a;

    /* JADX INFO: renamed from: b */
    private final AnnotationIntrospector f70827b;

    /* JADX INFO: renamed from: c */
    private final ClassIntrospector.MixInResolver f70828c;

    /* JADX INFO: renamed from: d */
    private final TypeBindings f70829d;

    /* JADX INFO: renamed from: e */
    private final JavaType f70830e;

    /* JADX INFO: renamed from: f */
    private final Class f70831f;

    /* JADX INFO: renamed from: g */
    private final Class f70832g;

    /* JADX INFO: renamed from: h */
    private final boolean f70833h;

    AnnotatedClassResolver(MapperConfig mapperConfig, JavaType javaType, ClassIntrospector.MixInResolver mixInResolver) {
        this.f70826a = mapperConfig;
        this.f70830e = javaType;
        Class clsM63133s = javaType.m63133s();
        this.f70831f = clsM63133s;
        this.f70828c = mixInResolver;
        this.f70829d = javaType.mo63126k();
        AnnotationIntrospector annotationIntrospectorM63508g = mapperConfig.m63499E() ? mapperConfig.m63508g() : null;
        this.f70827b = annotationIntrospectorM63508g;
        this.f70832g = mixInResolver != null ? mixInResolver.mo63541a(clsM63133s) : null;
        this.f70833h = (annotationIntrospectorM63508g == null || (ClassUtil.m65494M(clsM63133s) && javaType.mo63101F())) ? false : true;
    }

    AnnotatedClassResolver(MapperConfig mapperConfig, Class cls, ClassIntrospector.MixInResolver mixInResolver) {
        this.f70826a = mapperConfig;
        this.f70830e = null;
        this.f70831f = cls;
        this.f70828c = mixInResolver;
        this.f70829d = TypeBindings.m65397j();
        if (mapperConfig == null) {
            this.f70827b = null;
            this.f70832g = null;
        } else {
            this.f70827b = mapperConfig.m63499E() ? mapperConfig.m63508g() : null;
            this.f70832g = mixInResolver != null ? mixInResolver.mo63541a(cls) : null;
        }
        this.f70833h = this.f70827b != null;
    }

    /* JADX INFO: renamed from: a */
    private AnnotationCollector m64433a(AnnotationCollector annotationCollector, Annotation[] annotationArr) {
        if (annotationArr != null) {
            for (Annotation annotation : annotationArr) {
                if (!annotationCollector.mo64510f(annotation)) {
                    annotationCollector = annotationCollector.mo64507a(annotation);
                    if (this.f70827b.mo62921t0(annotation)) {
                        annotationCollector = m64435c(annotationCollector, annotation);
                    }
                }
            }
        }
        return annotationCollector;
    }

    /* JADX INFO: renamed from: b */
    private AnnotationCollector m64434b(AnnotationCollector annotationCollector, Class cls, Class cls2) {
        if (cls2 != null) {
            annotationCollector = m64433a(annotationCollector, ClassUtil.m65538p(cls2));
            Iterator it = ClassUtil.m65546x(cls2, cls, false).iterator();
            while (it.hasNext()) {
                annotationCollector = m64433a(annotationCollector, ClassUtil.m65538p((Class) it.next()));
            }
        }
        return annotationCollector;
    }

    /* JADX INFO: renamed from: c */
    private AnnotationCollector m64435c(AnnotationCollector annotationCollector, Annotation annotation) {
        for (Annotation annotation2 : ClassUtil.m65538p(annotation.annotationType())) {
            if (!(annotation2 instanceof Target) && !(annotation2 instanceof Retention) && !annotationCollector.mo64510f(annotation2)) {
                annotationCollector = annotationCollector.mo64507a(annotation2);
                if (this.f70827b.mo62921t0(annotation2)) {
                    annotationCollector = m64435c(annotationCollector, annotation2);
                }
            }
        }
        return annotationCollector;
    }

    /* JADX INFO: renamed from: d */
    private static void m64436d(JavaType javaType, List list, boolean z2) {
        Class clsM63133s = javaType.m63133s();
        if (z2) {
            if (m64438f(list, clsM63133s)) {
                return;
            }
            list.add(javaType);
            if (clsM63133s == f70824l || clsM63133s == f70825m) {
                return;
            }
        }
        Iterator it = javaType.mo63131q().iterator();
        while (it.hasNext()) {
            m64436d((JavaType) it.next(), list, true);
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m64437e(JavaType javaType, List list, boolean z2) {
        Class clsM63133s = javaType.m63133s();
        if (clsM63133s == f70822j || clsM63133s == f70823k) {
            return;
        }
        if (z2) {
            if (m64438f(list, clsM63133s)) {
                return;
            } else {
                list.add(javaType);
            }
        }
        Iterator it = javaType.mo63131q().iterator();
        while (it.hasNext()) {
            m64436d((JavaType) it.next(), list, true);
        }
        JavaType javaTypeMo63135u = javaType.mo63135u();
        if (javaTypeMo63135u != null) {
            m64437e(javaTypeMo63135u, list, true);
        }
    }

    /* JADX INFO: renamed from: f */
    private static boolean m64438f(List list, Class cls) {
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (((JavaType) list.get(i3)).m63133s() == cls) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    static AnnotatedClass m64439g(MapperConfig mapperConfig, Class cls) {
        return new AnnotatedClass(cls);
    }

    /* JADX INFO: renamed from: h */
    static AnnotatedClass m64440h(Class cls) {
        return new AnnotatedClass(cls);
    }

    /* JADX INFO: renamed from: i */
    public static AnnotatedClass m64441i(MapperConfig mapperConfig, JavaType javaType, ClassIntrospector.MixInResolver mixInResolver) {
        return (javaType.mo63098C() && m64445o(mapperConfig, javaType.m63133s())) ? m64439g(mapperConfig, javaType.m63133s()) : new AnnotatedClassResolver(mapperConfig, javaType, mixInResolver).m64446k();
    }

    /* JADX INFO: renamed from: j */
    private Annotations m64442j(List list) {
        if (this.f70827b == null) {
            return f70821i;
        }
        ClassIntrospector.MixInResolver mixInResolver = this.f70828c;
        boolean z2 = mixInResolver != null && (!(mixInResolver instanceof SimpleMixInResolver) || ((SimpleMixInResolver) mixInResolver).m64721c());
        if (!z2 && !this.f70833h) {
            return f70821i;
        }
        AnnotationCollector annotationCollectorM64506e = AnnotationCollector.m64506e();
        Class cls = this.f70832g;
        if (cls != null) {
            annotationCollectorM64506e = m64434b(annotationCollectorM64506e, this.f70831f, cls);
        }
        if (this.f70833h) {
            annotationCollectorM64506e = m64433a(annotationCollectorM64506e, ClassUtil.m65538p(this.f70831f));
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            JavaType javaType = (JavaType) it.next();
            if (z2) {
                Class clsM63133s = javaType.m63133s();
                annotationCollectorM64506e = m64434b(annotationCollectorM64506e, clsM63133s, this.f70828c.mo63541a(clsM63133s));
            }
            if (this.f70833h) {
                annotationCollectorM64506e = m64433a(annotationCollectorM64506e, ClassUtil.m65538p(javaType.m63133s()));
            }
        }
        if (z2) {
            annotationCollectorM64506e = m64434b(annotationCollectorM64506e, Object.class, this.f70828c.mo63541a(Object.class));
        }
        return annotationCollectorM64506e.mo64509c();
    }

    /* JADX INFO: renamed from: m */
    public static AnnotatedClass m64443m(MapperConfig mapperConfig, Class cls) {
        return m64444n(mapperConfig, cls, mapperConfig);
    }

    /* JADX INFO: renamed from: n */
    public static AnnotatedClass m64444n(MapperConfig mapperConfig, Class cls, ClassIntrospector.MixInResolver mixInResolver) {
        return (cls.isArray() && m64445o(mapperConfig, cls)) ? m64439g(mapperConfig, cls) : new AnnotatedClassResolver(mapperConfig, cls, mixInResolver).m64447l();
    }

    /* JADX INFO: renamed from: o */
    private static boolean m64445o(MapperConfig mapperConfig, Class cls) {
        return mapperConfig == null || mapperConfig.mo63541a(cls) == null;
    }

    /* JADX INFO: renamed from: k */
    AnnotatedClass m64446k() {
        ArrayList arrayList = new ArrayList(8);
        if (!this.f70830e.m63096A(Object.class)) {
            if (this.f70830e.m63105J()) {
                m64436d(this.f70830e, arrayList, false);
            } else {
                m64437e(this.f70830e, arrayList, false);
            }
        }
        return new AnnotatedClass(this.f70830e, this.f70831f, arrayList, this.f70832g, m64442j(arrayList), this.f70829d, this.f70827b, this.f70828c, this.f70826a.m63496B(), this.f70833h);
    }

    /* JADX INFO: renamed from: l */
    AnnotatedClass m64447l() {
        List listEmptyList = Collections.emptyList();
        return new AnnotatedClass(null, this.f70831f, listEmptyList, this.f70832g, m64442j(listEmptyList), this.f70829d, this.f70827b, this.f70828c, this.f70826a.m63496B(), this.f70833h);
    }
}

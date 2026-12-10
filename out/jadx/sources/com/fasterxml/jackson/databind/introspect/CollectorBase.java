package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes13.dex */
class CollectorBase {

    /* JADX INFO: renamed from: b */
    protected static final AnnotationMap[] f70892b = new AnnotationMap[0];

    /* JADX INFO: renamed from: c */
    protected static final Annotation[] f70893c = new Annotation[0];

    /* JADX INFO: renamed from: a */
    protected final AnnotationIntrospector f70894a;

    protected CollectorBase(AnnotationIntrospector annotationIntrospector) {
        this.f70894a = annotationIntrospector;
    }

    /* JADX INFO: renamed from: a */
    static AnnotationMap m64576a() {
        return new AnnotationMap();
    }

    /* JADX INFO: renamed from: b */
    static AnnotationMap[] m64577b(int i3) {
        if (i3 == 0) {
            return f70892b;
        }
        AnnotationMap[] annotationMapArr = new AnnotationMap[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            annotationMapArr[i4] = m64576a();
        }
        return annotationMapArr;
    }

    /* JADX INFO: renamed from: c */
    protected static final boolean m64578c(Annotation annotation) {
        return (annotation instanceof Target) || (annotation instanceof Retention);
    }

    /* JADX INFO: renamed from: d */
    protected final AnnotationCollector m64579d(AnnotationCollector annotationCollector, Annotation[] annotationArr) {
        for (Annotation annotation : annotationArr) {
            annotationCollector = annotationCollector.mo64507a(annotation);
            if (this.f70894a.mo62921t0(annotation)) {
                annotationCollector = m64583h(annotationCollector, annotation);
            }
        }
        return annotationCollector;
    }

    /* JADX INFO: renamed from: e */
    protected final AnnotationCollector m64580e(Annotation[] annotationArr) {
        AnnotationCollector annotationCollectorM64506e = AnnotationCollector.m64506e();
        for (Annotation annotation : annotationArr) {
            annotationCollectorM64506e = annotationCollectorM64506e.mo64507a(annotation);
            if (this.f70894a.mo62921t0(annotation)) {
                annotationCollectorM64506e = m64583h(annotationCollectorM64506e, annotation);
            }
        }
        return annotationCollectorM64506e;
    }

    /* JADX INFO: renamed from: f */
    protected final AnnotationCollector m64581f(AnnotationCollector annotationCollector, Annotation[] annotationArr) {
        for (Annotation annotation : annotationArr) {
            if (!annotationCollector.mo64510f(annotation)) {
                annotationCollector = annotationCollector.mo64507a(annotation);
                if (this.f70894a.mo62921t0(annotation)) {
                    annotationCollector = m64582g(annotationCollector, annotation);
                }
            }
        }
        return annotationCollector;
    }

    /* JADX INFO: renamed from: g */
    protected final AnnotationCollector m64582g(AnnotationCollector annotationCollector, Annotation annotation) {
        for (Annotation annotation2 : ClassUtil.m65538p(annotation.annotationType())) {
            if (!m64578c(annotation2) && !annotationCollector.mo64510f(annotation2)) {
                annotationCollector = annotationCollector.mo64507a(annotation2);
                if (this.f70894a.mo62921t0(annotation2)) {
                    annotationCollector = m64583h(annotationCollector, annotation2);
                }
            }
        }
        return annotationCollector;
    }

    /* JADX INFO: renamed from: h */
    protected final AnnotationCollector m64583h(AnnotationCollector annotationCollector, Annotation annotation) {
        for (Annotation annotation2 : ClassUtil.m65538p(annotation.annotationType())) {
            if (!m64578c(annotation2)) {
                if (!this.f70894a.mo62921t0(annotation2)) {
                    annotationCollector = annotationCollector.mo64507a(annotation2);
                } else if (!annotationCollector.mo64510f(annotation2)) {
                    annotationCollector = m64583h(annotationCollector.mo64507a(annotation2), annotation2);
                }
            }
        }
        return annotationCollector;
    }
}

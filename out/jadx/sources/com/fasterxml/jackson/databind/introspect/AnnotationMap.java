package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.util.Annotations;
import java.lang.annotation.Annotation;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class AnnotationMap implements Annotations {

    /* JADX INFO: renamed from: b */
    protected HashMap f70873b;

    public AnnotationMap() {
    }

    AnnotationMap(HashMap map) {
        this.f70873b = map;
    }

    /* JADX INFO: renamed from: f */
    public static AnnotationMap m64517f(AnnotationMap annotationMap, AnnotationMap annotationMap2) {
        HashMap map;
        HashMap map2;
        if (annotationMap == null || (map = annotationMap.f70873b) == null || map.isEmpty()) {
            return annotationMap2;
        }
        if (annotationMap2 == null || (map2 = annotationMap2.f70873b) == null || map2.isEmpty()) {
            return annotationMap;
        }
        HashMap map3 = new HashMap();
        for (Annotation annotation : annotationMap2.f70873b.values()) {
            map3.put(annotation.annotationType(), annotation);
        }
        for (Annotation annotation2 : annotationMap.f70873b.values()) {
            map3.put(annotation2.annotationType(), annotation2);
        }
        return new AnnotationMap(map3);
    }

    /* JADX INFO: renamed from: g */
    public static AnnotationMap m64518g(Class cls, Annotation annotation) {
        HashMap map = new HashMap(4);
        map.put(cls, annotation);
        return new AnnotationMap(map);
    }

    @Override // com.fasterxml.jackson.databind.util.Annotations
    /* JADX INFO: renamed from: a */
    public Annotation mo64511a(Class cls) {
        HashMap map = this.f70873b;
        if (map == null) {
            return null;
        }
        return (Annotation) map.get(cls);
    }

    @Override // com.fasterxml.jackson.databind.util.Annotations
    /* JADX INFO: renamed from: b */
    public boolean mo64512b(Class[] clsArr) {
        if (this.f70873b != null) {
            for (Class cls : clsArr) {
                if (this.f70873b.containsKey(cls)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.fasterxml.jackson.databind.util.Annotations
    /* JADX INFO: renamed from: c */
    public boolean mo64513c(Class cls) {
        HashMap map = this.f70873b;
        if (map == null) {
            return false;
        }
        return map.containsKey(cls);
    }

    /* JADX INFO: renamed from: d */
    protected final boolean m64519d(Annotation annotation) {
        if (this.f70873b == null) {
            this.f70873b = new HashMap();
        }
        Annotation annotation2 = (Annotation) this.f70873b.put(annotation.annotationType(), annotation);
        return annotation2 == null || !annotation2.equals(annotation);
    }

    /* JADX INFO: renamed from: e */
    public boolean m64520e(Annotation annotation) {
        return m64519d(annotation);
    }

    @Override // com.fasterxml.jackson.databind.util.Annotations
    public int size() {
        HashMap map = this.f70873b;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    public String toString() {
        HashMap map = this.f70873b;
        return map == null ? "[null]" : map.toString();
    }
}

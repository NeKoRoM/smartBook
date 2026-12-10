package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.util.Annotations;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AnnotationCollector {

    /* JADX INFO: renamed from: b */
    protected static final Annotations f70859b = new NoAnnotations();

    /* JADX INFO: renamed from: a */
    protected final Object f70860a;

    /* JADX INFO: loaded from: classes10.dex */
    static class EmptyCollector extends AnnotationCollector {

        /* JADX INFO: renamed from: c */
        public static final EmptyCollector f70861c = new EmptyCollector(null);

        EmptyCollector(Object obj) {
            super(obj);
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotationCollector
        /* JADX INFO: renamed from: a */
        public AnnotationCollector mo64507a(Annotation annotation) {
            return new OneCollector(this.f70860a, annotation.annotationType(), annotation);
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotationCollector
        /* JADX INFO: renamed from: b */
        public AnnotationMap mo64508b() {
            return new AnnotationMap();
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotationCollector
        /* JADX INFO: renamed from: c */
        public Annotations mo64509c() {
            return AnnotationCollector.f70859b;
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotationCollector
        /* JADX INFO: renamed from: f */
        public boolean mo64510f(Annotation annotation) {
            return false;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class NCollector extends AnnotationCollector {

        /* JADX INFO: renamed from: c */
        protected final HashMap f70862c;

        public NCollector(Object obj, Class cls, Annotation annotation, Class cls2, Annotation annotation2) {
            super(obj);
            HashMap map = new HashMap();
            this.f70862c = map;
            map.put(cls, annotation);
            map.put(cls2, annotation2);
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotationCollector
        /* JADX INFO: renamed from: a */
        public AnnotationCollector mo64507a(Annotation annotation) {
            this.f70862c.put(annotation.annotationType(), annotation);
            return this;
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotationCollector
        /* JADX INFO: renamed from: b */
        public AnnotationMap mo64508b() {
            AnnotationMap annotationMap = new AnnotationMap();
            Iterator it = this.f70862c.values().iterator();
            while (it.hasNext()) {
                annotationMap.m64520e((Annotation) it.next());
            }
            return annotationMap;
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotationCollector
        /* JADX INFO: renamed from: c */
        public Annotations mo64509c() {
            if (this.f70862c.size() != 2) {
                return new AnnotationMap(this.f70862c);
            }
            Iterator it = this.f70862c.entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            Map.Entry entry2 = (Map.Entry) it.next();
            return new TwoAnnotations((Class) entry.getKey(), (Annotation) entry.getValue(), (Class) entry2.getKey(), (Annotation) entry2.getValue());
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotationCollector
        /* JADX INFO: renamed from: f */
        public boolean mo64510f(Annotation annotation) {
            return this.f70862c.containsKey(annotation.annotationType());
        }
    }

    public static class NoAnnotations implements Annotations, Serializable {
        NoAnnotations() {
        }

        @Override // com.fasterxml.jackson.databind.util.Annotations
        /* JADX INFO: renamed from: a */
        public Annotation mo64511a(Class cls) {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.util.Annotations
        /* JADX INFO: renamed from: b */
        public boolean mo64512b(Class[] clsArr) {
            return false;
        }

        @Override // com.fasterxml.jackson.databind.util.Annotations
        /* JADX INFO: renamed from: c */
        public boolean mo64513c(Class cls) {
            return false;
        }

        @Override // com.fasterxml.jackson.databind.util.Annotations
        public int size() {
            return 0;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static class OneAnnotation implements Annotations, Serializable {

        /* JADX INFO: renamed from: b */
        private final Class f70863b;

        /* JADX INFO: renamed from: c */
        private final Annotation f70864c;

        public OneAnnotation(Class cls, Annotation annotation) {
            this.f70863b = cls;
            this.f70864c = annotation;
        }

        @Override // com.fasterxml.jackson.databind.util.Annotations
        /* JADX INFO: renamed from: a */
        public Annotation mo64511a(Class cls) {
            if (this.f70863b == cls) {
                return this.f70864c;
            }
            return null;
        }

        @Override // com.fasterxml.jackson.databind.util.Annotations
        /* JADX INFO: renamed from: b */
        public boolean mo64512b(Class[] clsArr) {
            for (Class cls : clsArr) {
                if (cls == this.f70863b) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.fasterxml.jackson.databind.util.Annotations
        /* JADX INFO: renamed from: c */
        public boolean mo64513c(Class cls) {
            return this.f70863b == cls;
        }

        @Override // com.fasterxml.jackson.databind.util.Annotations
        public int size() {
            return 1;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static class OneCollector extends AnnotationCollector {

        /* JADX INFO: renamed from: c */
        private Class f70865c;

        /* JADX INFO: renamed from: d */
        private Annotation f70866d;

        public OneCollector(Object obj, Class cls, Annotation annotation) {
            super(obj);
            this.f70865c = cls;
            this.f70866d = annotation;
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotationCollector
        /* JADX INFO: renamed from: a */
        public AnnotationCollector mo64507a(Annotation annotation) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            Class<? extends Annotation> cls = this.f70865c;
            if (cls != clsAnnotationType) {
                return new NCollector(this.f70860a, cls, this.f70866d, clsAnnotationType, annotation);
            }
            this.f70866d = annotation;
            return this;
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotationCollector
        /* JADX INFO: renamed from: b */
        public AnnotationMap mo64508b() {
            return AnnotationMap.m64518g(this.f70865c, this.f70866d);
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotationCollector
        /* JADX INFO: renamed from: c */
        public Annotations mo64509c() {
            return new OneAnnotation(this.f70865c, this.f70866d);
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotationCollector
        /* JADX INFO: renamed from: f */
        public boolean mo64510f(Annotation annotation) {
            return annotation.annotationType() == this.f70865c;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class TwoAnnotations implements Annotations, Serializable {

        /* JADX INFO: renamed from: b */
        private final Class f70867b;

        /* JADX INFO: renamed from: c */
        private final Class f70868c;

        /* JADX INFO: renamed from: d */
        private final Annotation f70869d;

        /* JADX INFO: renamed from: f */
        private final Annotation f70870f;

        public TwoAnnotations(Class cls, Annotation annotation, Class cls2, Annotation annotation2) {
            this.f70867b = cls;
            this.f70869d = annotation;
            this.f70868c = cls2;
            this.f70870f = annotation2;
        }

        @Override // com.fasterxml.jackson.databind.util.Annotations
        /* JADX INFO: renamed from: a */
        public Annotation mo64511a(Class cls) {
            if (this.f70867b == cls) {
                return this.f70869d;
            }
            if (this.f70868c == cls) {
                return this.f70870f;
            }
            return null;
        }

        @Override // com.fasterxml.jackson.databind.util.Annotations
        /* JADX INFO: renamed from: b */
        public boolean mo64512b(Class[] clsArr) {
            for (Class cls : clsArr) {
                if (cls == this.f70867b || cls == this.f70868c) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.fasterxml.jackson.databind.util.Annotations
        /* JADX INFO: renamed from: c */
        public boolean mo64513c(Class cls) {
            return this.f70867b == cls || this.f70868c == cls;
        }

        @Override // com.fasterxml.jackson.databind.util.Annotations
        public int size() {
            return 2;
        }
    }

    protected AnnotationCollector(Object obj) {
        this.f70860a = obj;
    }

    /* JADX INFO: renamed from: d */
    public static Annotations m64505d() {
        return f70859b;
    }

    /* JADX INFO: renamed from: e */
    public static AnnotationCollector m64506e() {
        return EmptyCollector.f70861c;
    }

    /* JADX INFO: renamed from: a */
    public abstract AnnotationCollector mo64507a(Annotation annotation);

    /* JADX INFO: renamed from: b */
    public abstract AnnotationMap mo64508b();

    /* JADX INFO: renamed from: c */
    public abstract Annotations mo64509c();

    /* JADX INFO: renamed from: f */
    public abstract boolean mo64510f(Annotation annotation);
}

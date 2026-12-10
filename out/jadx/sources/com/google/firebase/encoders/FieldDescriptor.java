package com.google.firebase.encoders;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class FieldDescriptor {

    /* JADX INFO: renamed from: a */
    private final String f90918a;

    /* JADX INFO: renamed from: b */
    private final Map f90919b;

    /* JADX INFO: loaded from: classes13.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private final String f90920a;

        /* JADX INFO: renamed from: b */
        private Map f90921b = null;

        Builder(String str) {
            this.f90920a = str;
        }

        /* JADX INFO: renamed from: a */
        public FieldDescriptor m84958a() {
            return new FieldDescriptor(this.f90920a, this.f90921b == null ? Collections.emptyMap() : Collections.unmodifiableMap(new HashMap(this.f90921b)));
        }

        /* JADX INFO: renamed from: b */
        public Builder m84959b(Annotation annotation) {
            if (this.f90921b == null) {
                this.f90921b = new HashMap();
            }
            this.f90921b.put(annotation.annotationType(), annotation);
            return this;
        }
    }

    private FieldDescriptor(String str, Map map) {
        this.f90918a = str;
        this.f90919b = map;
    }

    /* JADX INFO: renamed from: a */
    public static Builder m84954a(String str) {
        return new Builder(str);
    }

    /* JADX INFO: renamed from: d */
    public static FieldDescriptor m84955d(String str) {
        return new FieldDescriptor(str, Collections.emptyMap());
    }

    /* JADX INFO: renamed from: b */
    public String m84956b() {
        return this.f90918a;
    }

    /* JADX INFO: renamed from: c */
    public Annotation m84957c(Class cls) {
        return (Annotation) this.f90919b.get(cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FieldDescriptor)) {
            return false;
        }
        FieldDescriptor fieldDescriptor = (FieldDescriptor) obj;
        return this.f90918a.equals(fieldDescriptor.f90918a) && this.f90919b.equals(fieldDescriptor.f90919b);
    }

    public int hashCode() {
        return (this.f90918a.hashCode() * 31) + this.f90919b.hashCode();
    }

    public String toString() {
        return "FieldDescriptor{name=" + this.f90918a + ", properties=" + this.f90919b.values() + "}";
    }
}

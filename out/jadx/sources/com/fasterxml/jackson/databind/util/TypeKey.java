package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.databind.JavaType;

/* JADX INFO: loaded from: classes2.dex */
public class TypeKey {

    /* JADX INFO: renamed from: a */
    protected int f71626a;

    /* JADX INFO: renamed from: b */
    protected Class f71627b;

    /* JADX INFO: renamed from: c */
    protected JavaType f71628c;

    /* JADX INFO: renamed from: d */
    protected boolean f71629d;

    public TypeKey(JavaType javaType, boolean z2) {
        this.f71628c = javaType;
        this.f71627b = null;
        this.f71629d = z2;
        this.f71626a = z2 ? m65704d(javaType) : m65706f(javaType);
    }

    public TypeKey(Class cls, boolean z2) {
        this.f71627b = cls;
        this.f71628c = null;
        this.f71629d = z2;
        this.f71626a = z2 ? m65705e(cls) : m65707g(cls);
    }

    /* JADX INFO: renamed from: d */
    public static final int m65704d(JavaType javaType) {
        return javaType.hashCode() - 2;
    }

    /* JADX INFO: renamed from: e */
    public static final int m65705e(Class cls) {
        return cls.getName().hashCode() + 1;
    }

    /* JADX INFO: renamed from: f */
    public static final int m65706f(JavaType javaType) {
        return javaType.hashCode() - 1;
    }

    /* JADX INFO: renamed from: g */
    public static final int m65707g(Class cls) {
        return cls.getName().hashCode();
    }

    /* JADX INFO: renamed from: a */
    public Class m65708a() {
        return this.f71627b;
    }

    /* JADX INFO: renamed from: b */
    public JavaType m65709b() {
        return this.f71628c;
    }

    /* JADX INFO: renamed from: c */
    public boolean m65710c() {
        return this.f71629d;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != getClass()) {
            return false;
        }
        TypeKey typeKey = (TypeKey) obj;
        if (typeKey.f71629d != this.f71629d) {
            return false;
        }
        Class cls = this.f71627b;
        if (cls != null) {
            return typeKey.f71627b == cls;
        }
        return this.f71628c.equals(typeKey.f71628c);
    }

    public final int hashCode() {
        return this.f71626a;
    }

    public final String toString() {
        if (this.f71627b != null) {
            return "{class: " + this.f71627b.getName() + ", typed? " + this.f71629d + "}";
        }
        return "{type: " + this.f71628c + ", typed? " + this.f71629d + "}";
    }
}

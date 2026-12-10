package com.fasterxml.jackson.databind.type;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class ClassKey implements Comparable<ClassKey>, Serializable {

    /* JADX INFO: renamed from: b */
    private String f71411b;

    /* JADX INFO: renamed from: c */
    private Class f71412c;

    /* JADX INFO: renamed from: d */
    private int f71413d;

    public ClassKey(Class cls) {
        this.f71412c = cls;
        String name = cls.getName();
        this.f71411b = name;
        this.f71413d = name.hashCode();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ClassKey classKey) {
        return this.f71411b.compareTo(classKey.f71411b);
    }

    /* JADX INFO: renamed from: b */
    public void m65340b(Class cls) {
        this.f71412c = cls;
        String name = cls.getName();
        this.f71411b = name;
        this.f71413d = name.hashCode();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj != null && obj.getClass() == ClassKey.class && ((ClassKey) obj).f71412c == this.f71412c;
    }

    public int hashCode() {
        return this.f71413d;
    }

    public String toString() {
        return this.f71411b;
    }
}

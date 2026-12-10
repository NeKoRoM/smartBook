package com.google.firebase.components;

/* JADX INFO: loaded from: classes4.dex */
public final class Qualified<T> {

    /* JADX INFO: renamed from: a */
    private final Class f88975a;

    /* JADX INFO: renamed from: b */
    private final Class f88976b;

    /* JADX INFO: loaded from: classes2.dex */
    private @interface Unqualified {
    }

    public Qualified(Class cls, Class cls2) {
        this.f88975a = cls;
        this.f88976b = cls2;
    }

    /* JADX INFO: renamed from: a */
    public static Qualified m82562a(Class cls, Class cls2) {
        return new Qualified(cls, cls2);
    }

    /* JADX INFO: renamed from: b */
    public static Qualified m82563b(Class cls) {
        return new Qualified(Unqualified.class, cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Qualified.class != obj.getClass()) {
            return false;
        }
        Qualified qualified = (Qualified) obj;
        if (this.f88976b.equals(qualified.f88976b)) {
            return this.f88975a.equals(qualified.f88975a);
        }
        return false;
    }

    public int hashCode() {
        return (this.f88976b.hashCode() * 31) + this.f88975a.hashCode();
    }

    public String toString() {
        if (this.f88975a == Unqualified.class) {
            return this.f88976b.getName();
        }
        return "@" + this.f88975a.getName() + " " + this.f88976b.getName();
    }
}

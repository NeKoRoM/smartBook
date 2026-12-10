package com.fasterxml.jackson.annotation;

import java.io.Serializable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class ObjectIdGenerator<T> implements Serializable {

    /* JADX INFO: loaded from: classes2.dex */
    public static final class IdKey implements Serializable {

        /* JADX INFO: renamed from: b */
        public final Class f69337b;

        /* JADX INFO: renamed from: c */
        public final Class f69338c;

        /* JADX INFO: renamed from: d */
        public final Object f69339d;

        /* JADX INFO: renamed from: f */
        private final int f69340f;

        public IdKey(Class cls, Class cls2, Object obj) {
            if (obj == null) {
                throw new IllegalArgumentException("Can not construct IdKey for null key");
            }
            this.f69337b = cls;
            this.f69338c = cls2;
            this.f69339d = obj;
            int iHashCode = obj.hashCode() + cls.getName().hashCode();
            this.f69340f = cls2 != null ? iHashCode ^ cls2.getName().hashCode() : iHashCode;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != IdKey.class) {
                return false;
            }
            IdKey idKey = (IdKey) obj;
            return idKey.f69339d.equals(this.f69339d) && idKey.f69337b == this.f69337b && idKey.f69338c == this.f69338c;
        }

        public int hashCode() {
            return this.f69340f;
        }

        public String toString() {
            Object obj = this.f69339d;
            Class cls = this.f69337b;
            String name = cls == null ? "NONE" : cls.getName();
            Class cls2 = this.f69338c;
            return String.format("[ObjectId: key=%s, type=%s, scope=%s]", obj, name, cls2 != null ? cls2.getName() : "NONE");
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo61823a(ObjectIdGenerator objectIdGenerator);

    /* JADX INFO: renamed from: b */
    public abstract ObjectIdGenerator mo61824b(Class cls);

    /* JADX INFO: renamed from: c */
    public abstract Object mo61825c(Object obj);

    /* JADX INFO: renamed from: d */
    public abstract Class mo61826d();

    /* JADX INFO: renamed from: e */
    public boolean m61827e(String str, Object obj) {
        return false;
    }

    /* JADX INFO: renamed from: f */
    public abstract IdKey mo61828f(Object obj);

    /* JADX INFO: renamed from: g */
    public boolean m61829g() {
        return false;
    }

    /* JADX INFO: renamed from: i */
    public abstract ObjectIdGenerator mo61830i(Object obj);
}

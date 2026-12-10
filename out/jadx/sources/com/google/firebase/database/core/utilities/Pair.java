package com.google.firebase.database.core.utilities;

import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class Pair<T, U> {

    /* JADX INFO: renamed from: a */
    private final Object f90644a;

    /* JADX INFO: renamed from: b */
    private final Object f90645b;

    public Pair(Object obj, Object obj2) {
        this.f90644a = obj;
        this.f90645b = obj2;
    }

    /* JADX INFO: renamed from: a */
    public Object m84565a() {
        return this.f90644a;
    }

    /* JADX INFO: renamed from: b */
    public Object m84566b() {
        return this.f90645b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Pair.class != obj.getClass()) {
            return false;
        }
        Pair pair = (Pair) obj;
        Object obj2 = this.f90644a;
        if (obj2 == null ? pair.f90644a != null : !obj2.equals(pair.f90644a)) {
            return false;
        }
        Object obj3 = this.f90645b;
        Object obj4 = pair.f90645b;
        return obj3 == null ? obj4 == null : obj3.equals(obj4);
    }

    public int hashCode() {
        Object obj = this.f90644a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f90645b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "Pair(" + this.f90644a + StringUtils.COMMA + this.f90645b + ")";
    }
}

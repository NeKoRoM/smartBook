package com.pgl.ssdk;

/* JADX INFO: renamed from: com.pgl.ssdk.l */
/* JADX INFO: loaded from: classes3.dex */
public final class C18330l<A, B> {

    /* JADX INFO: renamed from: a */
    private final A f130520a;

    /* JADX INFO: renamed from: b */
    private final B f130521b;

    public C18330l(A a3, B b3) {
        this.f130520a = a3;
        this.f130521b = b3;
    }

    /* JADX INFO: renamed from: a */
    public A m119287a() {
        return this.f130520a;
    }

    /* JADX INFO: renamed from: b */
    public B m119288b() {
        return this.f130521b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C18330l.class != obj.getClass()) {
            return false;
        }
        C18330l c18330l = (C18330l) obj;
        A a3 = this.f130520a;
        if (a3 == null) {
            if (c18330l.f130520a != null) {
                return false;
            }
        } else if (!a3.equals(c18330l.f130520a)) {
            return false;
        }
        B b3 = this.f130521b;
        if (b3 == null) {
            if (c18330l.f130521b != null) {
                return false;
            }
        } else if (!b3.equals(c18330l.f130521b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        A a3 = this.f130520a;
        int iHashCode = ((a3 == null ? 0 : a3.hashCode()) + 31) * 31;
        B b3 = this.f130521b;
        return iHashCode + (b3 != null ? b3.hashCode() : 0);
    }
}

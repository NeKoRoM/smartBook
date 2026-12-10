package com.google.android.datatransport;

/* JADX INFO: loaded from: classes9.dex */
public final class Encoding {

    /* JADX INFO: renamed from: a */
    private final String f72737a;

    private Encoding(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f72737a = str;
    }

    /* JADX INFO: renamed from: b */
    public static Encoding m66585b(String str) {
        return new Encoding(str);
    }

    /* JADX INFO: renamed from: a */
    public String m66586a() {
        return this.f72737a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Encoding) {
            return this.f72737a.equals(((Encoding) obj).f72737a);
        }
        return false;
    }

    public int hashCode() {
        return this.f72737a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Encoding{name=\"" + this.f72737a + "\"}";
    }
}

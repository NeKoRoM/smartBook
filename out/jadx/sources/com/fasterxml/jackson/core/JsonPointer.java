package com.fasterxml.jackson.core;

/* JADX INFO: loaded from: classes6.dex */
public class JsonPointer {

    /* JADX INFO: renamed from: e */
    protected static final JsonPointer f69456e = new JsonPointer();

    /* JADX INFO: renamed from: a */
    protected final JsonPointer f69457a = null;

    /* JADX INFO: renamed from: c */
    protected final String f69459c = "";

    /* JADX INFO: renamed from: d */
    protected final int f69460d = -1;

    /* JADX INFO: renamed from: b */
    protected final String f69458b = "";

    protected JsonPointer() {
    }

    /* JADX INFO: renamed from: a */
    public JsonPointer m62052a(int i3) {
        if (i3 != this.f69460d || i3 < 0) {
            return null;
        }
        return this.f69457a;
    }

    /* JADX INFO: renamed from: b */
    public JsonPointer m62053b(String str) {
        if (this.f69457a == null || !this.f69459c.equals(str)) {
            return null;
        }
        return this.f69457a;
    }

    /* JADX INFO: renamed from: c */
    public boolean m62054c() {
        return this.f69457a == null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof JsonPointer)) {
            return this.f69458b.equals(((JsonPointer) obj).f69458b);
        }
        return false;
    }

    public int hashCode() {
        return this.f69458b.hashCode();
    }

    public String toString() {
        return this.f69458b;
    }
}

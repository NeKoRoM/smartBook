package org.apache.commons.lang3.builder;

/* JADX INFO: loaded from: classes4.dex */
final class IDKey {

    /* JADX INFO: renamed from: a */
    private final Object f185570a;

    /* JADX INFO: renamed from: b */
    private final int f185571b;

    public boolean equals(Object obj) {
        if (!(obj instanceof IDKey)) {
            return false;
        }
        IDKey iDKey = (IDKey) obj;
        return this.f185571b == iDKey.f185571b && this.f185570a == iDKey.f185570a;
    }

    public int hashCode() {
        return this.f185571b;
    }
}

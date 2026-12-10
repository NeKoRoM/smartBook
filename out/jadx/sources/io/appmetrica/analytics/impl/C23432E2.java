package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.E2 */
/* JADX INFO: loaded from: classes13.dex */
public final class C23432E2 {

    /* JADX INFO: renamed from: a */
    public final EnumC23407D2 f163145a;

    /* JADX INFO: renamed from: b */
    public final Boolean f163146b;

    public C23432E2(EnumC23407D2 enumC23407D2, Boolean bool) {
        this.f163145a = enumC23407D2;
        this.f163146b = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C23432E2.class != obj.getClass()) {
            return false;
        }
        C23432E2 c23432e2 = (C23432E2) obj;
        if (this.f163145a != c23432e2.f163145a) {
            return false;
        }
        Boolean bool = this.f163146b;
        if (bool != null) {
            return bool.equals(c23432e2.f163146b);
        }
        return c23432e2.f163146b == null;
    }

    public final int hashCode() {
        EnumC23407D2 enumC23407D2 = this.f163145a;
        int iHashCode = (enumC23407D2 != null ? enumC23407D2.hashCode() : 0) * 31;
        Boolean bool = this.f163146b;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }
}

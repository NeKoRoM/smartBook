package com.json.adqualitysdk.sdk.p209i;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.fa */
/* JADX INFO: loaded from: classes5.dex */
public class C13132fa<T> extends AbstractC13103dz {

    /* JADX INFO: renamed from: ｋ */
    private T f98119;

    public C13132fa(T t2, C13090dm c13090dm) {
        super(c13090dm);
        this.f98119 = t2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            T t2 = this.f98119;
            T t3 = ((C13132fa) obj).f98119;
            if (t2 != null) {
                return t2.equals(t3);
            }
            if (t3 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        T t2 = this.f98119;
        if (t2 != null) {
            return t2.hashCode();
        }
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f98119);
        return sb.toString();
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13103dz
    /* JADX INFO: renamed from: ﻛ */
    public final C13098du mo92511(C13094dq c13094dq, C13059ci c13059ci) {
        return new C13098du(this.f98119);
    }
}

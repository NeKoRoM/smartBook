package com.json.adqualitysdk.sdk.p209i;

import java.util.HashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.fs */
/* JADX INFO: loaded from: classes7.dex */
public final class C13150fs extends AbstractC13149fr {

    /* JADX INFO: renamed from: ｋ */
    private C13110ef f98184;

    /* JADX INFO: renamed from: ﾇ */
    private C13142fk f98185;

    /* JADX INFO: renamed from: ﾒ */
    private C13142fk f98186;

    public C13150fs(C13142fk c13142fk, C13142fk c13142fk2, C13110ef c13110ef) {
        this.f98185 = c13142fk;
        this.f98186 = c13142fk2;
        this.f98184 = c13110ef;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C13150fs.class == obj.getClass()) {
            C13150fs c13150fs = (C13150fs) obj;
            C13142fk c13142fk = this.f98185;
            if (c13142fk == null ? c13150fs.f98185 != null : !c13142fk.equals(c13150fs.f98185)) {
                return false;
            }
            C13142fk c13142fk2 = this.f98186;
            if (c13142fk2 == null ? c13150fs.f98186 != null : !c13142fk2.equals(c13150fs.f98186)) {
                return false;
            }
            C13110ef c13110ef = this.f98184;
            C13110ef c13110ef2 = c13150fs.f98184;
            if (c13110ef != null) {
                return c13110ef.equals(c13110ef2);
            }
            if (c13110ef2 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        C13142fk c13142fk = this.f98185;
        int iHashCode = (c13142fk != null ? c13142fk.hashCode() : 0) * 31;
        C13142fk c13142fk2 = this.f98186;
        int iHashCode2 = (iHashCode + (c13142fk2 != null ? c13142fk2.hashCode() : 0)) * 31;
        C13110ef c13110ef = this.f98184;
        return iHashCode2 + (c13110ef != null ? c13110ef.hashCode() : 0);
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13149fr
    /* JADX INFO: renamed from: ﻛ */
    public final C13098du mo92596(C13094dq c13094dq, C13059ci c13059ci) {
        try {
            C13142fk c13142fk = this.f98185;
            if (c13142fk != null) {
                return c13142fk.mo92596(new C13094dq(c13094dq), c13059ci);
            }
        } catch (Throwable th) {
            if (this.f98186 != null) {
                HashMap map = new HashMap();
                C13110ef c13110ef = this.f98184;
                if (c13110ef != null) {
                    map.put(C13096ds.m92512(c13110ef.m92568()), th);
                }
                return this.f98186.mo92596(new C13094dq(map, c13094dq), c13059ci);
            }
        }
        return new C13098du(null);
    }
}

package com.json.adqualitysdk.sdk.p209i;

import java.math.BigDecimal;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.en */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC13118en extends AbstractC13109ee {
    public AbstractC13118en(AbstractC13103dz abstractC13103dz, AbstractC13103dz abstractC13103dz2, C13090dm c13090dm) {
        super(abstractC13103dz, abstractC13103dz2, c13090dm);
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13103dz
    /* JADX INFO: renamed from: ﻛ */
    public final C13098du mo92511(C13094dq c13094dq, C13059ci c13059ci) {
        Object objM92538 = m92565().m92552(c13094dq, c13059ci).m92538();
        Object objM92539 = m92566().m92552(c13094dq, c13059ci).m92538();
        try {
            return new C13098du(Boolean.valueOf(mo92578(new BigDecimal(objM92538.toString()).compareTo(new BigDecimal(objM92539.toString())))));
        } catch (Exception unused) {
            return ((objM92538 instanceof String) && (objM92539 instanceof String)) ? new C13098du(Boolean.valueOf(mo92574((String) objM92538, (String) objM92539))) : new C13098du(Boolean.valueOf(mo92573(objM92538, objM92539)));
        }
    }

    /* JADX INFO: renamed from: ｋ */
    abstract boolean mo92573(Object obj, Object obj2);

    /* JADX INFO: renamed from: ﾇ */
    abstract boolean mo92574(String str, String str2);

    /* JADX INFO: renamed from: ﾒ */
    abstract boolean mo92578(int i3);
}

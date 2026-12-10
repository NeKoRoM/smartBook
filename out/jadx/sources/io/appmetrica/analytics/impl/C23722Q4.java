package io.appmetrica.analytics.impl;

import java.util.ArrayList;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Q4 */
/* JADX INFO: loaded from: classes14.dex */
public final class C23722Q4 extends AbstractC23779Se {

    /* JADX INFO: renamed from: a */
    public final C23698P4 f163752a;

    public C23722Q4(C23602L4 c23602l4) {
        this.f163752a = new C23698P4(c23602l4);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23779Se
    /* JADX INFO: renamed from: a */
    public final AbstractC23821U8 mo144490a(int i3) {
        ArrayList arrayList = new ArrayList();
        int iOrdinal = EnumC23871Wa.m144697a(i3).ordinal();
        if (iOrdinal == 12) {
            arrayList.add(this.f163752a.f163696a);
        } else if (iOrdinal == 14) {
            arrayList.add(this.f163752a.f163697b);
        } else if (iOrdinal == 34) {
            arrayList.add(this.f163752a.f163698c);
        }
        return new C23797T8(arrayList);
    }
}

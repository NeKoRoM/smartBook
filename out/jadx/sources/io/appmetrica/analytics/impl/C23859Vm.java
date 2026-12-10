package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Vm */
/* JADX INFO: loaded from: classes13.dex */
public final class C23859Vm extends AbstractC23674O4 {

    /* JADX INFO: renamed from: b */
    public final C23436E6 f163973b;

    public C23859Vm(@NonNull C23602L4 c23602l4, @NonNull C23436E6 c23436e6) {
        super(c23602l4);
        this.f163973b = c23436e6;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23674O4
    /* JADX INFO: renamed from: a */
    public final boolean mo144431a(@NonNull C23794T5 c23794t5, @NonNull C23530I4 c23530i4) {
        C23384C4 c23384c4 = c23530i4.f163367b.f163518d.f163884a;
        this.f163973b.m144088a(c23384c4.f163043i);
        Boolean bool = c23384c4.f163036b;
        if (Boolean.TRUE.equals(bool)) {
            C24235ka.f165164C.m145378j().mo144074a(true);
        } else if (Boolean.FALSE.equals(bool)) {
            C24235ka.f165164C.m145378j().mo144074a(false);
        }
        return false;
    }
}

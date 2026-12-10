package io.appmetrica.analytics.impl;

import androidx.annotation.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.dc */
/* JADX INFO: loaded from: classes8.dex */
public final class C24050dc implements InterfaceC23370Bf {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24076ec f164591a;

    public C24050dc(C24076ec c24076ec) {
        this.f164591a = c24076ec;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23370Bf
    /* JADX INFO: renamed from: a */
    public final void mo143986a(@Nullable C23445Ef c23445Ef) {
        if (c23445Ef == null) {
            return;
        }
        C23794T5 c23794t5 = new C23794T5("", "", 0);
        c23794t5.setValueBytes(c23445Ef.m144109a());
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        c23794t5.f163861d = 4097;
        this.f164591a.mo144385a(c23794t5);
    }
}

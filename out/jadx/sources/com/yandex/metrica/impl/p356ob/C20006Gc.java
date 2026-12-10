package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.gpllibrary.internal.GplLibraryWrapper;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Gc */
/* JADX INFO: loaded from: classes12.dex */
public class C20006Gc extends AbstractC19907Cd<C20081Jc> {
    @VisibleForTesting
    C20006Gc(@NonNull InterfaceC20206Oc interfaceC20206Oc, @NonNull C20270R2 c20270r2) {
        super(interfaceC20206Oc, c20270r2);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC19907Cd
    @NonNull
    /* JADX INFO: renamed from: a */
    protected String mo130141a() {
        return GplLibraryWrapper.FUSED_PROVIDER;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20994sc
    /* JADX INFO: renamed from: a */
    public boolean mo130365a(@NonNull Object obj) {
        C20031Hc c20031Hc = ((C20081Jc) obj).f145508b;
        return c20031Hc != null && m130142a(c20031Hc.f145319c);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20994sc
    /* JADX INFO: renamed from: b */
    public boolean mo130366b(@NonNull Object obj) {
        return ((C20081Jc) obj).f145507a.f149264a;
    }
}

package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.ICrashTransformer;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.m6 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC24283m6 implements InterfaceC23390Ca {

    /* JADX INFO: renamed from: a */
    public final InterfaceC24257l6 f165298a;

    /* JADX INFO: renamed from: b */
    public final ICrashTransformer f165299b;

    /* JADX INFO: renamed from: c */
    public final C23559J9 f165300c;

    public AbstractC24283m6(InterfaceC24257l6 interfaceC24257l6, ICrashTransformer iCrashTransformer, C23559J9 c23559j9) {
        this.f165298a = interfaceC24257l6;
        this.f165299b = iCrashTransformer;
        this.f165300c = c23559j9;
    }

    @Nullable
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public final ICrashTransformer m145452a() {
        return this.f165299b;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23390Ca
    /* JADX INFO: renamed from: a */
    public final void mo144017a(@Nullable Throwable th, @NonNull C23788T c23788t) {
        if (this.f165298a.mo145433a(th)) {
            ICrashTransformer iCrashTransformer = this.f165299b;
            if (iCrashTransformer == null || th == null || (th = iCrashTransformer.process(th)) != null) {
                C23644Mm c23644MmM144482a = AbstractC23716Pm.m144482a(th, c23788t, null, (String) this.f165300c.f163454a.m144567a(), (Boolean) this.f165300c.f163455b.m144567a());
                C23800Tb c23800Tb = (C23800Tb) ((C23853Vg) this).f163962d;
                c23800Tb.f163848a.mo143988a().mo143993b(c23800Tb.f163875b).mo144433a(c23644MmM144482a);
            }
        }
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: b */
    public final InterfaceC24257l6 m145453b() {
        return this.f165298a;
    }
}

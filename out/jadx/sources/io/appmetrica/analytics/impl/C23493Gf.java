package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Gf */
/* JADX INFO: loaded from: classes12.dex */
public class C23493Gf {

    /* JADX INFO: renamed from: a */
    public final InterfaceC23584Ka f163274a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC23370Bf f163275b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC23536Ia f163276c;

    public C23493Gf(InterfaceC23584Ka interfaceC23584Ka, InterfaceC23370Bf interfaceC23370Bf, InterfaceC23536Ia interfaceC23536Ia) {
        this.f163274a = interfaceC23584Ka;
        this.f163275b = interfaceC23370Bf;
        this.f163276c = interfaceC23536Ia;
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public final InterfaceC23584Ka m144195a() {
        return this.f163274a;
    }

    /* JADX INFO: renamed from: a */
    public final void m144196a(@Nullable C23445Ef c23445Ef) {
        if (this.f163274a.mo144162a(c23445Ef)) {
            this.f163275b.mo143986a(c23445Ef);
            this.f163276c.mo144248a();
        }
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: b */
    public final InterfaceC23370Bf m144197b() {
        return this.f163275b;
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: c */
    public final InterfaceC23536Ia m144198c() {
        return this.f163276c;
    }
}

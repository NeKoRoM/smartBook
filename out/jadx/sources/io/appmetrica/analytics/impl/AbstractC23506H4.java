package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import java.util.HashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.H4 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC23506H4 extends AbstractC24051dd {

    /* JADX INFO: renamed from: f */
    public final Object f163332f;

    public AbstractC23506H4(int i3, String str, Object obj, InterfaceC24352on interfaceC24352on, AbstractC23743R2 abstractC23743R2) {
        super(i3, str, interfaceC24352on, abstractC23743R2);
        this.f163332f = obj;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC24051dd, io.appmetrica.analytics.impl.InterfaceC23980an
    /* JADX INFO: renamed from: a */
    public final void mo144207a(@NonNull C23955Zm c23955Zm) {
        if (m145038f()) {
            AbstractC23743R2 abstractC23743R2 = this.f164595d;
            int i3 = this.f164593b;
            C24007bn c24007bnMo144180a = abstractC23743R2.mo144180a(c23955Zm, (C24007bn) ((HashMap) c23955Zm.f164327a.get(i3)).get(this.f164592a), this);
            if (c24007bnMo144180a != null) {
                mo143946a(c24007bnMo144180a);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo143946a(@NonNull C24007bn c24007bn);

    @NonNull
    /* JADX INFO: renamed from: g */
    public final Object m144208g() {
        return this.f163332f;
    }
}

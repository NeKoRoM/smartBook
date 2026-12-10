package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.N2 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractC23648N2 {

    /* JADX INFO: renamed from: a */
    public final AbstractC23779Se f163596a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC23365Ba f163597b;

    public AbstractC23648N2(AbstractC23779Se abstractC23779Se, InterfaceC23365Ba interfaceC23365Ba) {
        this.f163596a = abstractC23779Se;
        this.f163597b = interfaceC23365Ba;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC23365Ba m144394a() {
        return this.f163597b;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m144395a(@NonNull C23794T5 c23794t5, @NonNull InterfaceC23624M2 interfaceC23624M2) {
        Iterator it = ((C23797T8) this.f163596a.mo144490a(c23794t5.f163861d)).f163874a.iterator();
        while (it.hasNext()) {
            if (interfaceC23624M2.mo144286a(it.next(), c23794t5)) {
                return true;
            }
        }
        return false;
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: b */
    public final AbstractC23779Se m144396b() {
        return this.f163596a;
    }
}

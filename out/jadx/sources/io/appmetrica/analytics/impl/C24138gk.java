package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.ecommerce.ECommerceScreen;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.gk */
/* JADX INFO: loaded from: classes13.dex */
public final class C24138gk extends ECommerceEvent {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final C24451si f164892a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC23940Z7 f164893b;

    public C24138gk(@NonNull ECommerceScreen eCommerceScreen) {
        this(new C24451si(eCommerceScreen), new C24165hk());
    }

    @VisibleForTesting
    public C24138gk(@NonNull C24451si c24451si, @NonNull InterfaceC23940Z7 interfaceC23940Z7) {
        this.f164892a = c24451si;
        this.f164893b = interfaceC23940Z7;
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public final InterfaceC23940Z7 m145217a() {
        return this.f164893b;
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent
    @NonNull
    public final String getPublicDescription() {
        return "shown screen info";
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent, io.appmetrica.analytics.impl.InterfaceC23947Ze
    public final List<C23806Th> toProto() {
        return (List) this.f164893b.fromModel(this);
    }

    public final String toString() {
        return "ShownScreenInfoEvent{screen=" + this.f164892a + ", converter=" + this.f164893b + '}';
    }
}

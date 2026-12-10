package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.ecommerce.ECommerceProduct;
import io.appmetrica.analytics.ecommerce.ECommerceScreen;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ck */
/* JADX INFO: loaded from: classes13.dex */
public final class C24031ck extends ECommerceEvent {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final C23875We f164543a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final C24451si f164544b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC23940Z7 f164545c;

    public C24031ck(@NonNull ECommerceProduct eCommerceProduct, @NonNull ECommerceScreen eCommerceScreen) {
        this(new C23875We(eCommerceProduct), new C24451si(eCommerceScreen), new C24058dk());
    }

    @VisibleForTesting
    public C24031ck(@NonNull C23875We c23875We, @NonNull C24451si c24451si, @NonNull InterfaceC23940Z7 interfaceC23940Z7) {
        this.f164543a = c23875We;
        this.f164544b = c24451si;
        this.f164545c = interfaceC23940Z7;
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public final InterfaceC23940Z7 m144992a() {
        return this.f164545c;
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent
    @NonNull
    public final String getPublicDescription() {
        return "shown product card info";
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent, io.appmetrica.analytics.impl.InterfaceC23947Ze
    public final List<C23806Th> toProto() {
        return (List) this.f164545c.fromModel(this);
    }

    public final String toString() {
        return "ShownProductCardInfoEvent{product=" + this.f164543a + ", screen=" + this.f164544b + ", converter=" + this.f164545c + '}';
    }
}

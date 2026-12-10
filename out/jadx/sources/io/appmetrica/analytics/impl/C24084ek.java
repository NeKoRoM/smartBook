package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.ecommerce.ECommerceProduct;
import io.appmetrica.analytics.ecommerce.ECommerceReferrer;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ek */
/* JADX INFO: loaded from: classes11.dex */
public final class C24084ek extends ECommerceEvent {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final C23875We f164724a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final C23685Of f164725b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC23940Z7 f164726c;

    public C24084ek(@NonNull ECommerceProduct eCommerceProduct, @Nullable ECommerceReferrer eCommerceReferrer) {
        this(new C23875We(eCommerceProduct), eCommerceReferrer == null ? null : new C23685Of(eCommerceReferrer), new C24111fk());
    }

    @VisibleForTesting
    public C24084ek(@NonNull C23875We c23875We, @Nullable C23685Of c23685Of, @NonNull InterfaceC23940Z7 interfaceC23940Z7) {
        this.f164724a = c23875We;
        this.f164725b = c23685Of;
        this.f164726c = interfaceC23940Z7;
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public final InterfaceC23940Z7 m145102a() {
        return this.f164726c;
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent
    @NonNull
    public final String getPublicDescription() {
        return "shown product details info";
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent, io.appmetrica.analytics.impl.InterfaceC23947Ze
    public final List<C23806Th> toProto() {
        return (List) this.f164726c.fromModel(this);
    }

    public final String toString() {
        return "ShownProductDetailInfoEvent{product=" + this.f164724a + ", referrer=" + this.f164725b + ", converter=" + this.f164726c + '}';
    }
}

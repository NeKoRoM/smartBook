package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.ecommerce.ECommerceOrder;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Id */
/* JADX INFO: loaded from: classes5.dex */
public final class C23539Id extends ECommerceEvent {

    /* JADX INFO: renamed from: d */
    public static final int f163380d = 6;

    /* JADX INFO: renamed from: e */
    public static final int f163381e = 7;

    /* JADX INFO: renamed from: a */
    public final int f163382a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final C23587Kd f163383b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC23940Z7 f163384c;

    public C23539Id(int i3, @NonNull ECommerceOrder eCommerceOrder) {
        this(i3, new C23587Kd(eCommerceOrder), new C23563Jd());
    }

    @VisibleForTesting
    public C23539Id(int i3, @NonNull C23587Kd c23587Kd, @NonNull InterfaceC23940Z7 interfaceC23940Z7) {
        this.f163382a = i3;
        this.f163383b = c23587Kd;
        this.f163384c = interfaceC23940Z7;
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public final InterfaceC23940Z7 m144254a() {
        return this.f163384c;
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent
    @NonNull
    public final String getPublicDescription() {
        return "order info";
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent, io.appmetrica.analytics.impl.InterfaceC23947Ze
    public final List<C23806Th> toProto() {
        return (List) this.f163384c.fromModel(this);
    }

    public final String toString() {
        return "OrderInfoEvent{eventType=" + this.f163382a + ", order=" + this.f163383b + ", converter=" + this.f163384c + '}';
    }
}

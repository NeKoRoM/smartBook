package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.ecommerce.ECommerceCartItem;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.y3 */
/* JADX INFO: loaded from: classes13.dex */
public final class C24592y3 extends ECommerceEvent {

    /* JADX INFO: renamed from: d */
    public static final int f165979d = 4;

    /* JADX INFO: renamed from: e */
    public static final int f165980e = 5;

    /* JADX INFO: renamed from: a */
    public final int f165981a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final C23358B3 f165982b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC23940Z7 f165983c;

    public C24592y3(int i3, @NonNull ECommerceCartItem eCommerceCartItem) {
        this(i3, new C23358B3(eCommerceCartItem), new C24618z3());
    }

    @VisibleForTesting
    public C24592y3(int i3, @NonNull C23358B3 c23358b3, @NonNull InterfaceC23940Z7 interfaceC23940Z7) {
        this.f165981a = i3;
        this.f165982b = c23358b3;
        this.f165983c = interfaceC23940Z7;
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public final InterfaceC23940Z7 m145971a() {
        return this.f165983c;
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent
    @NonNull
    public final String getPublicDescription() {
        int i3 = this.f165981a;
        if (i3 != 4) {
            return i3 != 5 ? "unknown cart action info" : "remove cart item info";
        }
        return "add cart item info";
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent, io.appmetrica.analytics.impl.InterfaceC23947Ze
    public final List<C23806Th> toProto() {
        return (List) this.f165983c.fromModel(this);
    }

    @NonNull
    public final String toString() {
        return "CartActionInfoEvent{eventType=" + this.f165981a + ", cartItem=" + this.f165982b + ", converter=" + this.f165983c + '}';
    }
}

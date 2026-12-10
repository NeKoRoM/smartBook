package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.ecommerce.ECommerceEvent;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zb */
/* JADX INFO: loaded from: classes5.dex */
public class C21182zb extends ECommerceEvent {

    /* JADX INFO: renamed from: b */
    public final int f149370b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final C19855Ab f149371c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final InterfaceC20804lb<C21182zb> f149372d;

    @VisibleForTesting
    public C21182zb(int i3, @NonNull C19855Ab c19855Ab, @NonNull InterfaceC20804lb<C21182zb> interfaceC20804lb) {
        this.f149370b = i3;
        this.f149371c = c19855Ab;
        this.f149372d = interfaceC20804lb;
    }

    @Override // com.yandex.metrica.ecommerce.ECommerceEvent
    @NonNull
    public String getPublicDescription() {
        int i3 = this.f149370b;
        if (i3 != 4) {
            return i3 != 5 ? "unknown cart action info" : "remove cart item info";
        }
        return "add cart item info";
    }

    @Override // com.yandex.metrica.ecommerce.ECommerceEvent, com.yandex.metrica.impl.p356ob.InterfaceC19980Fb
    public List<C21020tb<C20283Rf, InterfaceC19992Fn>> toProto() {
        return this.f149372d.mo130024b(this);
    }

    @NonNull
    public String toString() {
        return "CartActionInfoEvent{eventType=" + this.f149370b + ", cartItem=" + this.f149371c + ", converter=" + this.f149372d + '}';
    }
}

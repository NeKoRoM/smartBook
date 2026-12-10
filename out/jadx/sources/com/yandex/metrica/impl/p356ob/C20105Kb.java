package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.ecommerce.ECommerceEvent;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Kb */
/* JADX INFO: loaded from: classes5.dex */
public class C20105Kb extends ECommerceEvent {

    /* JADX INFO: renamed from: b */
    @NonNull
    public final C20030Hb f145539b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final InterfaceC20804lb<C20105Kb> f145540c;

    @VisibleForTesting
    public C20105Kb(@NonNull C20030Hb c20030Hb, @NonNull InterfaceC20804lb<C20105Kb> interfaceC20804lb) {
        this.f145539b = c20030Hb;
        this.f145540c = interfaceC20804lb;
    }

    @Override // com.yandex.metrica.ecommerce.ECommerceEvent
    @NonNull
    public String getPublicDescription() {
        return "shown screen info";
    }

    @Override // com.yandex.metrica.ecommerce.ECommerceEvent, com.yandex.metrica.impl.p356ob.InterfaceC19980Fb
    public List<C21020tb<C20283Rf, InterfaceC19992Fn>> toProto() {
        return this.f145540c.mo130024b(this);
    }

    public String toString() {
        return "ShownScreenInfoEvent{screen=" + this.f145539b + ", converter=" + this.f145540c + '}';
    }
}

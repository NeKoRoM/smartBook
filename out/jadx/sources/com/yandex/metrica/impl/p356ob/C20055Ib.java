package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.ecommerce.ECommerceEvent;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ib */
/* JADX INFO: loaded from: classes13.dex */
public class C20055Ib extends ECommerceEvent {

    /* JADX INFO: renamed from: b */
    @NonNull
    public final C19955Eb f145383b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final C20030Hb f145384c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final InterfaceC20804lb<C20055Ib> f145385d;

    @VisibleForTesting
    public C20055Ib(@NonNull C19955Eb c19955Eb, @NonNull C20030Hb c20030Hb, @NonNull InterfaceC20804lb<C20055Ib> interfaceC20804lb) {
        this.f145383b = c19955Eb;
        this.f145384c = c20030Hb;
        this.f145385d = interfaceC20804lb;
    }

    @Override // com.yandex.metrica.ecommerce.ECommerceEvent
    @NonNull
    public String getPublicDescription() {
        return "shown product card info";
    }

    @Override // com.yandex.metrica.ecommerce.ECommerceEvent, com.yandex.metrica.impl.p356ob.InterfaceC19980Fb
    public List<C21020tb<C20283Rf, InterfaceC19992Fn>> toProto() {
        return this.f145385d.mo130024b(this);
    }

    public String toString() {
        return "ShownProductCardInfoEvent{product=" + this.f145383b + ", screen=" + this.f145384c + ", converter=" + this.f145385d + '}';
    }
}

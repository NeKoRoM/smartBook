package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.ecommerce.ECommerceEvent;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Jb */
/* JADX INFO: loaded from: classes11.dex */
public class C20080Jb extends ECommerceEvent {

    /* JADX INFO: renamed from: b */
    @NonNull
    public final C19955Eb f145504b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final C20005Gb f145505c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final InterfaceC20804lb<C20080Jb> f145506d;

    @VisibleForTesting
    public C20080Jb(@NonNull C19955Eb c19955Eb, @Nullable C20005Gb c20005Gb, @NonNull InterfaceC20804lb<C20080Jb> interfaceC20804lb) {
        this.f145504b = c19955Eb;
        this.f145505c = c20005Gb;
        this.f145506d = interfaceC20804lb;
    }

    @Override // com.yandex.metrica.ecommerce.ECommerceEvent
    @NonNull
    public String getPublicDescription() {
        return "shown product details info";
    }

    @Override // com.yandex.metrica.ecommerce.ECommerceEvent, com.yandex.metrica.impl.p356ob.InterfaceC19980Fb
    public List<C21020tb<C20283Rf, InterfaceC19992Fn>> toProto() {
        return this.f145506d.mo130024b(this);
    }

    public String toString() {
        return "ShownProductDetailInfoEvent{product=" + this.f145504b + ", referrer=" + this.f145505c + ", converter=" + this.f145506d + '}';
    }
}

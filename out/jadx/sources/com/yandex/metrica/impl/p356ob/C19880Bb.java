package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.ecommerce.ECommerceEvent;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Bb */
/* JADX INFO: loaded from: classes12.dex */
public class C19880Bb extends ECommerceEvent {

    /* JADX INFO: renamed from: b */
    public final int f144881b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final C19905Cb f144882c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final InterfaceC20804lb<C19880Bb> f144883d;

    @VisibleForTesting
    public C19880Bb(int i3, @NonNull C19905Cb c19905Cb, @NonNull InterfaceC20804lb<C19880Bb> interfaceC20804lb) {
        this.f144881b = i3;
        this.f144882c = c19905Cb;
        this.f144883d = interfaceC20804lb;
    }

    @Override // com.yandex.metrica.ecommerce.ECommerceEvent
    @NonNull
    public String getPublicDescription() {
        return "order info";
    }

    @Override // com.yandex.metrica.ecommerce.ECommerceEvent, com.yandex.metrica.impl.p356ob.InterfaceC19980Fb
    public List<C21020tb<C20283Rf, InterfaceC19992Fn>> toProto() {
        return this.f144883d.mo130024b(this);
    }

    public String toString() {
        return "OrderInfoEvent{eventType=" + this.f144881b + ", order=" + this.f144882c + ", converter=" + this.f144883d + '}';
    }
}

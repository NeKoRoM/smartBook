package com.yandex.mobile.ads.impl;

import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.po */
/* JADX INFO: loaded from: classes12.dex */
public final class C22258po<V extends ViewGroup> implements InterfaceC21823iy<V> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC21823iy<V>[] f156805a;

    @SafeVarargs
    public C22258po(@NotNull InterfaceC21823iy<V>... designComponentBinders) {
        Intrinsics.m151744j(designComponentBinders, "designComponentBinders");
        this.f156805a = designComponentBinders;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: a */
    public final void mo133662a(@NotNull V container) {
        Intrinsics.m151744j(container, "container");
        for (InterfaceC21823iy<V> interfaceC21823iy : this.f156805a) {
            interfaceC21823iy.mo133662a(container);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: c */
    public final void mo133663c() {
        for (InterfaceC21823iy<V> interfaceC21823iy : this.f156805a) {
            interfaceC21823iy.mo133663c();
        }
    }
}

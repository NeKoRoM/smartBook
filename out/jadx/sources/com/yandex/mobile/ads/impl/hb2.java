package com.yandex.mobile.ads.impl;

import android.view.ViewGroup;
import android.widget.TextView;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class hb2<V extends ViewGroup> implements InterfaceC21823iy<V> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final jz0 f153135a;

    public /* synthetic */ hb2() {
        this(new jz0());
    }

    @JvmOverloads
    public hb2(@NotNull jz0 nativeAdAssetViewProvider) {
        Intrinsics.m151744j(nativeAdAssetViewProvider, "nativeAdAssetViewProvider");
        this.f153135a = nativeAdAssetViewProvider;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: a */
    public final void mo133662a(@NotNull V container) {
        Intrinsics.m151744j(container, "container");
        this.f153135a.getClass();
        Intrinsics.m151744j(container, "container");
        TextView textView = (TextView) container.findViewById(C21220R.id.warning);
        if (textView != null) {
            textView.setSelected(true);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: c */
    public final void mo133663c() {
    }
}

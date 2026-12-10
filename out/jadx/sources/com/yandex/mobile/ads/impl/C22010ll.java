package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ll */
/* JADX INFO: loaded from: classes9.dex */
public final class C22010ll<V extends ViewGroup> implements InterfaceC21823iy<V> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final jz0 f155171a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21940kl f155172b;

    @JvmOverloads
    public C22010ll(@NotNull Context context, @NotNull jz0 nativeAdAssetViewProvider, @NotNull C21940kl callToActionAnimationController) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(nativeAdAssetViewProvider, "nativeAdAssetViewProvider");
        Intrinsics.m151744j(callToActionAnimationController, "callToActionAnimationController");
        this.f155171a = nativeAdAssetViewProvider;
        this.f155172b = callToActionAnimationController;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: a */
    public final void mo133662a(@NotNull V container) {
        Intrinsics.m151744j(container, "container");
        this.f155171a.getClass();
        Intrinsics.m151744j(container, "container");
        TextView textView = (TextView) container.findViewById(C21220R.id.call_to_action);
        if (textView != null) {
            this.f155172b.m138273a(textView);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: c */
    public final void mo133663c() {
        this.f155172b.m138272a();
    }
}

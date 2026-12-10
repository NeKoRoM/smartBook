package com.yandex.mobile.ads.impl;

import android.view.ViewGroup;
import android.widget.TextView;
import com.yandex.mobile.ads.C21220R;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class ch1<V extends ViewGroup> implements InterfaceC21823iy<V> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21563er f151026a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final dh1 f151027b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final gz0 f151028c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final wz0 f151029d;

    @JvmOverloads
    public ch1(@NotNull C21563er nativeAdAssets, @NotNull dh1 ratingFormatter, @NotNull gz0 nativeAdAdditionalViewProvider, @NotNull wz0 nativeAdContainerViewProvider) {
        Intrinsics.m151744j(nativeAdAssets, "nativeAdAssets");
        Intrinsics.m151744j(ratingFormatter, "ratingFormatter");
        Intrinsics.m151744j(nativeAdAdditionalViewProvider, "nativeAdAdditionalViewProvider");
        Intrinsics.m151744j(nativeAdContainerViewProvider, "nativeAdContainerViewProvider");
        this.f151026a = nativeAdAssets;
        this.f151027b = ratingFormatter;
        this.f151028c = nativeAdAdditionalViewProvider;
        this.f151029d = nativeAdContainerViewProvider;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: a */
    public final void mo133662a(@NotNull V container) {
        String strValueOf;
        Intrinsics.m151744j(container, "container");
        this.f151029d.getClass();
        Intrinsics.m151744j(container, "container");
        ViewGroup viewGroup = (ViewGroup) container.findViewById(C21220R.id.rating_container);
        Float fM135898k = this.f151026a.m135898k();
        if (fM135898k == null) {
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
                return;
            }
            return;
        }
        this.f151028c.getClass();
        Intrinsics.m151744j(container, "container");
        TextView textView = (TextView) container.findViewById(C21220R.id.rating_text);
        if (textView != null) {
            dh1 dh1Var = this.f151027b;
            float fFloatValue = fM135898k.floatValue();
            dh1Var.getClass();
            try {
                DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols();
                decimalFormatSymbols.setDecimalSeparator(',');
                strValueOf = new DecimalFormat("0.0", decimalFormatSymbols).format(fFloatValue);
                Intrinsics.m151741g(strValueOf);
            } catch (RuntimeException unused) {
                strValueOf = String.valueOf(fFloatValue);
            }
            textView.setText(strValueOf);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: c */
    public final void mo133663c() {
    }
}

package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bf */
/* JADX INFO: loaded from: classes13.dex */
public final class ViewOnClickListenerC21337bf implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final j91 f150367a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f150368b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final String f150369c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final n82 f150370d;

    public ViewOnClickListenerC21337bf(@NotNull j91 adClickHandler, @NotNull String url, @NotNull String assetName, @NotNull n82 videoTracker) {
        Intrinsics.m151744j(adClickHandler, "adClickHandler");
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(assetName, "assetName");
        Intrinsics.m151744j(videoTracker, "videoTracker");
        this.f150367a = adClickHandler;
        this.f150368b = url;
        this.f150369c = assetName;
        this.f150370d = videoTracker;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(@NotNull View v2) {
        Intrinsics.m151744j(v2, "v");
        this.f150370d.mo137448a(this.f150369c);
        this.f150367a.mo135475a(this.f150368b);
    }
}

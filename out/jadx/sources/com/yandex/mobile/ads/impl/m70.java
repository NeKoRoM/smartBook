package com.yandex.mobile.ads.impl;

import android.view.View;
import com.monetization.ads.video.playback.view.ExtendedVideoAdControlsContainer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class m70 implements bq0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final View f155398a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final bq0.C21359a f155399b;

    public m70(@NotNull ExtendedVideoAdControlsContainer container) {
        Intrinsics.m151744j(container, "container");
        this.f155398a = container;
        this.f155399b = new bq0.C21359a();
    }

    @Override // com.yandex.mobile.ads.impl.bq0
    @NotNull
    /* JADX INFO: renamed from: a */
    public final bq0.C21359a mo134078a(int i3, int i4) {
        int iD = MathKt.m151831d(this.f155398a.getHeight() * 0.1f);
        bq0.C21359a c21359a = this.f155399b;
        c21359a.f150584a = i3;
        c21359a.f150585b = View.MeasureSpec.makeMeasureSpec(iD, 1073741824);
        return this.f155399b;
    }
}

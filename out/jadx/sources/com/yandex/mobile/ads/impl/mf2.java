package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.video.playback.model.VideoAd;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
final class mf2 extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ lf2 f155511b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ VideoAd f155512c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    mf2(lf2 lf2Var, VideoAd videoAd) {
        super(0);
        this.f155511b = lf2Var;
        this.f155512c = videoAd;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f155511b.f155094a.onAdPrepared(this.f155512c);
        return Unit.f175455a;
    }
}

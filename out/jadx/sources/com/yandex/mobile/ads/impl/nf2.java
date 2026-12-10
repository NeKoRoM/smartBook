package com.yandex.mobile.ads.impl;

import com.monetization.ads.core.utils.CallbackStackTraceMarker;
import com.yandex.mobile.ads.common.VideoEventListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class nf2 implements InterfaceC22856yr {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final VideoEventListener f155898a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nf2$a */
    /* JADX INFO: loaded from: classes9.dex */
    static final class C22128a extends Lambda implements Function0<Unit> {
        C22128a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            nf2.this.f155898a.onVideoComplete();
            return Unit.f175455a;
        }
    }

    public nf2(@NotNull VideoEventListener videoEventListener) {
        Intrinsics.m151744j(videoEventListener, "videoEventListener");
        this.f155898a = videoEventListener;
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof nf2) && Intrinsics.m151739e(((nf2) obj).f155898a, this.f155898a);
    }

    public final int hashCode() {
        return this.f155898a.hashCode();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22856yr
    public final void onVideoComplete() {
        new CallbackStackTraceMarker(new C22128a());
    }
}

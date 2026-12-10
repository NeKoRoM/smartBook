package com.yandex.mobile.ads.impl;

import com.monetization.ads.core.utils.CallbackStackTraceMarker;
import com.yandex.mobile.ads.video.playback.VideoAdPlaybackListener;
import com.yandex.mobile.ads.video.playback.model.VideoAd;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class lf2 implements yj0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final VideoAdPlaybackListener f155094a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ge2 f155095b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lf2$a */
    static final class C21993a extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ VideoAd f155097c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21993a(VideoAd videoAd) {
            super(0);
            this.f155097c = videoAd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            lf2.this.f155094a.onAdClicked(this.f155097c);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lf2$b */
    /* JADX INFO: loaded from: classes6.dex */
    static final class C21994b extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ VideoAd f155099c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21994b(VideoAd videoAd) {
            super(0);
            this.f155099c = videoAd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            lf2.this.f155094a.onAdCompleted(this.f155099c);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lf2$c */
    /* JADX INFO: loaded from: classes7.dex */
    static final class C21995c extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ VideoAd f155101c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21995c(VideoAd videoAd) {
            super(0);
            this.f155101c = videoAd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            lf2.this.f155094a.onAdError(this.f155101c);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lf2$d */
    /* JADX INFO: loaded from: classes9.dex */
    static final class C21996d extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ VideoAd f155103c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21996d(VideoAd videoAd) {
            super(0);
            this.f155103c = videoAd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            lf2.this.f155094a.onAdPaused(this.f155103c);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lf2$e */
    /* JADX INFO: loaded from: classes3.dex */
    static final class C21997e extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ VideoAd f155105c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21997e(VideoAd videoAd) {
            super(0);
            this.f155105c = videoAd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            lf2.this.f155094a.onAdResumed(this.f155105c);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lf2$f */
    static final class C21998f extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ VideoAd f155107c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21998f(VideoAd videoAd) {
            super(0);
            this.f155107c = videoAd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            lf2.this.f155094a.onAdSkipped(this.f155107c);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lf2$g */
    /* JADX INFO: loaded from: classes6.dex */
    static final class C21999g extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ VideoAd f155109c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21999g(VideoAd videoAd) {
            super(0);
            this.f155109c = videoAd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            lf2.this.f155094a.onAdStarted(this.f155109c);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lf2$h */
    /* JADX INFO: loaded from: classes.dex */
    static final class C22000h extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ VideoAd f155111c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22000h(VideoAd videoAd) {
            super(0);
            this.f155111c = videoAd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            lf2.this.f155094a.onAdStopped(this.f155111c);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lf2$i */
    /* JADX INFO: loaded from: classes4.dex */
    static final class C22001i extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ VideoAd f155113c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22001i(VideoAd videoAd) {
            super(0);
            this.f155113c = videoAd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            lf2.this.f155094a.onImpression(this.f155113c);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lf2$j */
    /* JADX INFO: loaded from: classes7.dex */
    static final class C22002j extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ VideoAd f155115c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ float f155116d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22002j(VideoAd videoAd, float f3) {
            super(0);
            this.f155115c = videoAd;
            this.f155116d = f3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            lf2.this.f155094a.onVolumeChanged(this.f155115c, this.f155116d);
            return Unit.f175455a;
        }
    }

    public lf2(@NotNull VideoAdPlaybackListener videoAdPlaybackListener, @NotNull ge2 videoAdAdapterCache) {
        Intrinsics.m151744j(videoAdPlaybackListener, "videoAdPlaybackListener");
        Intrinsics.m151744j(videoAdAdapterCache, "videoAdAdapterCache");
        this.f155094a = videoAdPlaybackListener;
        this.f155095b = videoAdAdapterCache;
    }

    @Override // com.yandex.mobile.ads.impl.yj0
    /* JADX INFO: renamed from: a */
    public final void mo137012a(@NotNull oh0 videoAdCreativePlayback) {
        Intrinsics.m151744j(videoAdCreativePlayback, "videoAdCreativePlayback");
        new CallbackStackTraceMarker(new mf2(this, this.f155095b.m136678a(videoAdCreativePlayback.m139435a())));
    }

    @Override // com.yandex.mobile.ads.impl.yj0
    /* JADX INFO: renamed from: a */
    public final void mo137013a(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        new CallbackStackTraceMarker(new C21998f(this.f155095b.m136678a(videoAd)));
    }

    @Override // com.yandex.mobile.ads.impl.yj0
    /* JADX INFO: renamed from: a */
    public final void mo137014a(@NotNull tj0 videoAd, float f3) {
        Intrinsics.m151744j(videoAd, "videoAd");
        new CallbackStackTraceMarker(new C22002j(this.f155095b.m136678a(videoAd), f3));
    }

    @Override // com.yandex.mobile.ads.impl.yj0
    /* JADX INFO: renamed from: b */
    public final void mo137015b(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        new CallbackStackTraceMarker(new C21996d(this.f155095b.m136678a(videoAd)));
    }

    @Override // com.yandex.mobile.ads.impl.yj0
    /* JADX INFO: renamed from: c */
    public final void mo137016c(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        new CallbackStackTraceMarker(new C21999g(this.f155095b.m136678a(videoAd)));
    }

    @Override // com.yandex.mobile.ads.impl.yj0
    /* JADX INFO: renamed from: d */
    public final void mo137017d(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        new CallbackStackTraceMarker(new C21997e(this.f155095b.m136678a(videoAd)));
    }

    @Override // com.yandex.mobile.ads.impl.yj0
    /* JADX INFO: renamed from: e */
    public final void mo137018e(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        new CallbackStackTraceMarker(new C22000h(this.f155095b.m136678a(videoAd)));
    }

    @Override // com.yandex.mobile.ads.impl.yj0
    /* JADX INFO: renamed from: f */
    public final void mo137019f(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        new CallbackStackTraceMarker(new C21994b(this.f155095b.m136678a(videoAd)));
    }

    @Override // com.yandex.mobile.ads.impl.yj0
    /* JADX INFO: renamed from: g */
    public final void mo137020g(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        new CallbackStackTraceMarker(new C21995c(this.f155095b.m136678a(videoAd)));
    }

    @Override // com.yandex.mobile.ads.impl.yj0
    /* JADX INFO: renamed from: h */
    public final void mo137021h(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        new CallbackStackTraceMarker(new C21993a(this.f155095b.m136678a(videoAd)));
    }

    @Override // com.yandex.mobile.ads.impl.yj0
    /* JADX INFO: renamed from: i */
    public final void mo137022i(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        new CallbackStackTraceMarker(new C22001i(this.f155095b.m136678a(videoAd)));
    }
}

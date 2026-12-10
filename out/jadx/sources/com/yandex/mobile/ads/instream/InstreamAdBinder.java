package com.yandex.mobile.ads.instream;

import android.content.Context;
import androidx.annotation.MainThread;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.yandex.mobile.ads.impl.C22517tq;
import com.yandex.mobile.ads.impl.C22904zq;
import com.yandex.mobile.ads.impl.ae2;
import com.yandex.mobile.ads.impl.bf1;
import com.yandex.mobile.ads.impl.ce2;
import com.yandex.mobile.ads.impl.ge2;
import com.yandex.mobile.ads.impl.lf2;
import com.yandex.mobile.ads.impl.of2;
import com.yandex.mobile.ads.impl.y02;
import com.yandex.mobile.ads.impl.ze2;
import com.yandex.mobile.ads.instream.player.content.VideoPlayer;
import com.yandex.mobile.ads.instream.player.p358ad.InstreamAdPlayer;
import com.yandex.mobile.ads.instream.player.p358ad.InstreamAdView;
import com.yandex.mobile.ads.video.playback.VideoAdPlaybackListener;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\tJ\r\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\tJ\u0017\u0010\u0012\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, m150671d2 = {"Lcom/yandex/mobile/ads/instream/InstreamAdBinder;", "Lcom/yandex/mobile/ads/impl/bf1;", "Lcom/yandex/mobile/ads/impl/y02;", "Lcom/yandex/mobile/ads/instream/player/ad/InstreamAdView;", "instreamAdView", "", "bind", "(Lcom/yandex/mobile/ads/instream/player/ad/InstreamAdView;)V", "invalidateVideoPlayer", "()V", "invalidateAdPlayer", "Lcom/yandex/mobile/ads/instream/InstreamAdListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setInstreamAdListener", "(Lcom/yandex/mobile/ads/instream/InstreamAdListener;)V", "unbind", "prepareAd", "Lcom/yandex/mobile/ads/video/playback/VideoAdPlaybackListener;", "setVideoAdPlaybackListener", "(Lcom/yandex/mobile/ads/video/playback/VideoAdPlaybackListener;)V", "Landroid/content/Context;", "context", "Lcom/yandex/mobile/ads/instream/InstreamAd;", "instreamAd", "Lcom/yandex/mobile/ads/instream/player/ad/InstreamAdPlayer;", "instreamAdPlayer", "Lcom/yandex/mobile/ads/instream/player/content/VideoPlayer;", "videoPlayer", "<init>", "(Landroid/content/Context;Lcom/yandex/mobile/ads/instream/InstreamAd;Lcom/yandex/mobile/ads/instream/player/ad/InstreamAdPlayer;Lcom/yandex/mobile/ads/instream/player/content/VideoPlayer;)V", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
@MainThread
@SourceDebugExtension
public final class InstreamAdBinder extends bf1 implements y02 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ge2 f162094a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22517tq f162095b;

    public InstreamAdBinder(@NotNull Context context, @NotNull InstreamAd instreamAd, @NotNull InstreamAdPlayer instreamAdPlayer, @NotNull VideoPlayer videoPlayer) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(instreamAd, "instreamAd");
        Intrinsics.m151744j(instreamAdPlayer, "instreamAdPlayer");
        Intrinsics.m151744j(videoPlayer, "videoPlayer");
        ze2 ze2Var = new ze2(context);
        ge2 ge2Var = new ge2();
        this.f162094a = ge2Var;
        this.f162095b = new C22517tq(context, ze2Var, C22904zq.m143602a(instreamAd), new ce2(instreamAdPlayer, ge2Var), new of2(videoPlayer));
    }

    public final void bind(@NotNull InstreamAdView instreamAdView) {
        Intrinsics.m151744j(instreamAdView, "instreamAdView");
        this.f162095b.m141155a(instreamAdView, CollectionsKt.m151042n());
    }

    @Override // com.yandex.mobile.ads.impl.y02
    public void invalidateAdPlayer() {
        this.f162095b.invalidateAdPlayer();
    }

    public final void invalidateVideoPlayer() {
        this.f162095b.m141154a();
    }

    public final void prepareAd() {
        this.f162095b.m141158b();
    }

    public final void setInstreamAdListener(@Nullable InstreamAdListener listener) {
        this.f162095b.m141156a(listener != null ? new ae2(listener) : null);
    }

    public final void setVideoAdPlaybackListener(@Nullable VideoAdPlaybackListener listener) {
        this.f162095b.m141157a(listener != null ? new lf2(listener, this.f162094a) : null);
    }

    public final void unbind() {
        this.f162095b.m141161e();
    }
}

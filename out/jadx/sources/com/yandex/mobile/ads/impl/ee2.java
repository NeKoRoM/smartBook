package com.yandex.mobile.ads.impl;

import com.google.api.Service;
import com.yandex.mobile.ads.instream.player.p358ad.InstreamAdPlayerListener;
import com.yandex.mobile.ads.instream.player.p358ad.error.InstreamAdPlayerError;
import com.yandex.mobile.ads.video.playback.model.VideoAd;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ee2 implements InstreamAdPlayerListener {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC22854yq f151926a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ge2 f151927b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final de2 f151928c;

    public ee2(@NotNull ai0 coreInstreamAdPlayerListener, @NotNull ge2 videoAdCache, @NotNull de2 adPlayerErrorAdapter) {
        Intrinsics.m151744j(coreInstreamAdPlayerListener, "coreInstreamAdPlayerListener");
        Intrinsics.m151744j(videoAdCache, "videoAdCache");
        Intrinsics.m151744j(adPlayerErrorAdapter, "adPlayerErrorAdapter");
        this.f151926a = coreInstreamAdPlayerListener;
        this.f151927b = videoAdCache;
        this.f151928c = adPlayerErrorAdapter;
    }

    @Override // com.yandex.mobile.ads.instream.player.p358ad.InstreamAdPlayerListener
    public final void onAdBufferingFinished(@NotNull VideoAd videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        tj0 tj0VarM136677a = this.f151927b.m136677a(videoAd);
        if (tj0VarM136677a != null) {
            this.f151926a.mo133992h(tj0VarM136677a);
        }
    }

    @Override // com.yandex.mobile.ads.instream.player.p358ad.InstreamAdPlayerListener
    public final void onAdBufferingStarted(@NotNull VideoAd videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        tj0 tj0VarM136677a = this.f151927b.m136677a(videoAd);
        if (tj0VarM136677a != null) {
            this.f151926a.mo133993i(tj0VarM136677a);
        }
    }

    @Override // com.yandex.mobile.ads.instream.player.p358ad.InstreamAdPlayerListener
    public final void onAdCompleted(@NotNull VideoAd videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        tj0 tj0VarM136677a = this.f151927b.m136677a(videoAd);
        if (tj0VarM136677a != null) {
            this.f151926a.mo133990f(tj0VarM136677a);
        }
    }

    @Override // com.yandex.mobile.ads.instream.player.p358ad.InstreamAdPlayerListener
    public final void onAdPaused(@NotNull VideoAd videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        tj0 tj0VarM136677a = this.f151927b.m136677a(videoAd);
        if (tj0VarM136677a != null) {
            this.f151926a.mo133985b(tj0VarM136677a);
        }
    }

    @Override // com.yandex.mobile.ads.instream.player.p358ad.InstreamAdPlayerListener
    public final void onAdPrepared(@NotNull VideoAd videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        tj0 tj0VarM136677a = this.f151927b.m136677a(videoAd);
        if (tj0VarM136677a != null) {
            this.f151926a.mo133991g(tj0VarM136677a);
        }
    }

    @Override // com.yandex.mobile.ads.instream.player.p358ad.InstreamAdPlayerListener
    public final void onAdResumed(@NotNull VideoAd videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        tj0 tj0VarM136677a = this.f151927b.m136677a(videoAd);
        if (tj0VarM136677a != null) {
            this.f151926a.mo133988d(tj0VarM136677a);
        }
    }

    @Override // com.yandex.mobile.ads.instream.player.p358ad.InstreamAdPlayerListener
    public final void onAdSkipped(@NotNull VideoAd videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        tj0 tj0VarM136677a = this.f151927b.m136677a(videoAd);
        if (tj0VarM136677a != null) {
            this.f151926a.mo133981a(tj0VarM136677a);
            this.f151927b.m136680b(videoAd);
        }
    }

    @Override // com.yandex.mobile.ads.instream.player.p358ad.InstreamAdPlayerListener
    public final void onAdStarted(@NotNull VideoAd videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        tj0 tj0VarM136677a = this.f151927b.m136677a(videoAd);
        if (tj0VarM136677a != null) {
            this.f151926a.mo133987c(tj0VarM136677a);
        }
    }

    @Override // com.yandex.mobile.ads.instream.player.p358ad.InstreamAdPlayerListener
    public final void onAdStopped(@NotNull VideoAd videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        tj0 tj0VarM136677a = this.f151927b.m136677a(videoAd);
        if (tj0VarM136677a != null) {
            this.f151926a.mo133989e(tj0VarM136677a);
            this.f151927b.m136680b(videoAd);
        }
    }

    @Override // com.yandex.mobile.ads.instream.player.p358ad.InstreamAdPlayerListener
    public final void onError(@NotNull VideoAd videoAd, @NotNull InstreamAdPlayerError instreamAdPlayerError) {
        c52.EnumC21389a enumC21389a;
        Intrinsics.m151744j(videoAd, "videoAd");
        Intrinsics.m151744j(instreamAdPlayerError, "error");
        tj0 tj0VarM136677a = this.f151927b.m136677a(videoAd);
        if (tj0VarM136677a != null) {
            this.f151928c.getClass();
            Intrinsics.m151744j(instreamAdPlayerError, "instreamAdPlayerError");
            switch (de2.C21476a.f151497a[instreamAdPlayerError.getReason().ordinal()]) {
                case 1:
                    enumC21389a = c52.EnumC21389a.f150785b;
                    break;
                case 2:
                    enumC21389a = c52.EnumC21389a.f150786c;
                    break;
                case 3:
                    enumC21389a = c52.EnumC21389a.f150787d;
                    break;
                case 4:
                    enumC21389a = c52.EnumC21389a.f150788e;
                    break;
                case 5:
                    enumC21389a = c52.EnumC21389a.f150789f;
                    break;
                case 6:
                    enumC21389a = c52.EnumC21389a.f150790g;
                    break;
                case 7:
                    enumC21389a = c52.EnumC21389a.f150791h;
                    break;
                case 8:
                    enumC21389a = c52.EnumC21389a.f150792i;
                    break;
                case 9:
                    enumC21389a = c52.EnumC21389a.f150793j;
                    break;
                case 10:
                    enumC21389a = c52.EnumC21389a.f150794k;
                    break;
                case 11:
                    enumC21389a = c52.EnumC21389a.f150795l;
                    break;
                case 12:
                    enumC21389a = c52.EnumC21389a.f150796m;
                    break;
                case 13:
                    enumC21389a = c52.EnumC21389a.f150797n;
                    break;
                case 14:
                    enumC21389a = c52.EnumC21389a.f150798o;
                    break;
                case 15:
                    enumC21389a = c52.EnumC21389a.f150799p;
                    break;
                case 16:
                    enumC21389a = c52.EnumC21389a.f150800q;
                    break;
                case 17:
                    enumC21389a = c52.EnumC21389a.f150801r;
                    break;
                case 18:
                    enumC21389a = c52.EnumC21389a.f150802s;
                    break;
                case 19:
                    enumC21389a = c52.EnumC21389a.f150803t;
                    break;
                case 20:
                    enumC21389a = c52.EnumC21389a.f150804u;
                    break;
                case 21:
                    enumC21389a = c52.EnumC21389a.f150805v;
                    break;
                case 22:
                    enumC21389a = c52.EnumC21389a.f150806w;
                    break;
                case 23:
                    enumC21389a = c52.EnumC21389a.f150807x;
                    break;
                case 24:
                    enumC21389a = c52.EnumC21389a.f150808y;
                    break;
                case 25:
                    enumC21389a = c52.EnumC21389a.f150809z;
                    break;
                case 26:
                    enumC21389a = c52.EnumC21389a.f150778A;
                    break;
                case 27:
                    enumC21389a = c52.EnumC21389a.f150779B;
                    break;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    enumC21389a = c52.EnumC21389a.f150780C;
                    break;
                case 29:
                    enumC21389a = c52.EnumC21389a.f150781D;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            this.f151926a.mo133983a(tj0VarM136677a, new c52(enumC21389a, instreamAdPlayerError.getUnderlyingError()));
            this.f151927b.m136680b(videoAd);
        }
    }

    @Override // com.yandex.mobile.ads.instream.player.p358ad.InstreamAdPlayerListener
    public final void onVolumeChanged(@NotNull VideoAd videoAd, float f3) {
        Intrinsics.m151744j(videoAd, "videoAd");
        tj0 tj0VarM136677a = this.f151927b.m136677a(videoAd);
        if (tj0VarM136677a != null) {
            this.f151926a.mo133982a(tj0VarM136677a, f3);
        }
    }
}

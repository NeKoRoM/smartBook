package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.MediaViewVideoRenderer;
import com.facebook.ads.NativeAd;
import com.facebook.ads.VideoAutoplayBehavior;
import com.facebook.ads.VideoStartReason;
import com.facebook.ads.internal.api.AdComponentViewApi;
import com.facebook.ads.internal.api.AdViewConstructorParams;
import com.facebook.ads.internal.api.MediaViewVideoRendererApi;
import com.facebook.ads.internal.settings.AdInternalSettings;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5h */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C74195h implements MediaViewVideoRendererApi {
    public static byte[] A0G;
    public static String[] A0H = {"4Iqv8cTE9pbJV", "CYHnjvYzZ1Zp8VPlfffkEyqwlctrpQBL", "X8G7CA2UCcBTYjTzfkqICRpH9C9x48uG", "IuynGJFHahmt0", "YKtJTe5IUh", "gPGIa6LKGgSGxdMiTt4aCF2OLs57juUg", "T83", "DMaEshMk8cfihQw150z6d7U8VPkriS4i"};
    public static final String A0I;
    public MediaViewVideoRenderer A00;
    public VideoAutoplayBehavior A01;
    public C9237Zs A03;
    public InterfaceC8228JR A04;
    public C7786Bu A05;
    public boolean A06;
    public boolean A07;
    public NativeAd A08;
    public final AbstractC8701R9 A0D = new C7978FJ(this);
    public final AbstractC8741Rn A0C = new C7970FB(this);
    public final AbstractC8793Sd A0B = new C7969FA(this);
    public final AbstractC8693R1 A0E = new C7962F3(this);
    public final AbstractC8799Sj A09 = new C7951Es(this);
    public final AbstractC8671Qf A0F = new C7945Em(this);
    public final AbstractC8797Sh A0A = new C7944El(this);
    public C74105Y A02 = new C74105Y();

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0G, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 3);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A0G = new byte[]{Ascii.f52492US, 56, 32, 55, 58, Utf8.REPLACEMENT_BYTE, 50, 118, 0, Utf8.REPLACEMENT_BYTE, 51, 33, 118, 53, 57, 56, 37, 34, 36, 35, 53, 34, 57, 36, 118, 38, 55, 36, 55, 59, 37, 118, 34, 47, 38, 51, 120, 126, 72, 72, 70, 68, 67, 74, Ascii.f52480CR, 64, 88, 94, 89, Ascii.f52480CR, 79, 72, Ascii.f52480CR, 93, 95, 72, 78, 72, 73, 72, 73, Ascii.f52480CR, 79, 84, Ascii.f52480CR, 76, Ascii.f52480CR, 78, 76, 65, 65, Ascii.f52480CR, 89, 66, Ascii.f52480CR, 72, 67, 74, 76, 74, 72, 126, 72, 72, 70, 1, Ascii.f52480CR, 76, 67, 73, Ascii.f52480CR, 75, 66, 65, 65, 66, 90, 72, 73, Ascii.f52480CR, 79, 84, Ascii.f52480CR, 76, Ascii.f52480CR, 78, 76, 65, 65, Ascii.f52480CR, 89, 66, Ascii.f52480CR, 73, 68, 94, 72, 67, 74, 76, 74, 72, 126, 72, 72, 70, 3, 38, 43, 49, 39, 44, 37, 35, 37, 39, 17, 39, 39, 41, 98, 33, 35, 46, 46, 39, 38, 98, 53, 43, 54, 42, 45, 55, 54, 98, 39, 44, 37, 35, 37, 39, 17, 39, 39, 41, 108, 108, 103, 110, 104, 110, 108, 90, 108, 108, 98, 41, 106, 104, 101, 101, 108, 109, 41, 126, 96, 125, 97, 102, 124, 125, 41, 109, 96, 122, 108, 103, 110, 104, 110, 108, 90, 108, 108, 98, 39};
    }

    static {
        A02();
        A0I = MediaViewVideoRenderer.class.getSimpleName();
    }

    public final void A03() {
        this.A00.pause(false);
        this.A05.setClientToken(null);
        this.A05.setVideoMPD(null);
        this.A05.setVideoURI((Uri) null);
        this.A05.setVideoCTA(null);
        this.A05.setNativeAd(null);
        this.A01 = VideoAutoplayBehavior.DEFAULT;
        if (this.A08 != null) {
            C9007W7.A0L(this.A08.getInternalNativeAd()).A1e(false, false);
        }
        this.A08 = null;
        if (this.A04 != null) {
            InterfaceC8228JR interfaceC8228JR = this.A04;
            if (A0H[6].length() != 3) {
                throw new RuntimeException();
            }
            A0H[6] = "qaG";
            interfaceC8228JR.AHF();
        }
    }

    public final void A04(NativeAd nativeAd) {
        this.A08 = nativeAd;
        C9237Zs c9237ZsA11 = ((C9007W7) nativeAd.getInternalNativeAd()).A11();
        C9237Zs adObjectContext = this.A03;
        adObjectContext.A0K(c9237ZsA11);
        C74225k c74225k = (C74225k) nativeAd.getNativeAdApi();
        this.A05.setClientToken(C9007W7.A0L(nativeAd.getInternalNativeAd()).A1B());
        this.A05.setVideoMPD(c74225k.A01());
        this.A05.setVideoURI(c74225k.A02());
        C9396cU c9396cUA0y = C9007W7.A0L(nativeAd.getInternalNativeAd()).A0y();
        if (c9396cUA0y != null) {
            this.A05.setVideoProgressReportIntervalMs(c9396cUA0y.A0B());
        }
        this.A05.setVideoCTA(nativeAd.getAdCallToAction());
        this.A05.setNativeAd(nativeAd);
        this.A01 = c74225k.getVideoAutoplayBehavior();
        if (this.A04 != null) {
            this.A04.AGY(nativeAd);
        }
    }

    public final void A05(InterfaceC8208J7 interfaceC8208J7) {
        this.A05.setAdEventManager(interfaceC8208J7);
    }

    public final void A06(InterfaceC8228JR interfaceC8228JR) {
        this.A04 = interfaceC8228JR;
    }

    public final void A07(InterfaceC8422Me interfaceC8422Me) {
        this.A05.setListener(interfaceC8422Me);
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final void destroy() {
        this.A05.A0V();
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final void disengageSeek(VideoStartReason videoStartReason) {
        if (!this.A06) {
            if (AdInternalSettings.isDebugBuild()) {
                String str = A0I;
                String strA01 = A01(127, 40, 65);
                if (A0H[6].length() != 3) {
                    throw new RuntimeException();
                }
                String[] strArr = A0H;
                strArr[0] = "GDpgiWeynUT3r";
                strArr[4] = "Fcrjr5dO1W";
                Log.w(str, strA01);
                return;
            }
            return;
        }
        this.A06 = false;
        if (this.A07) {
            this.A05.A0b(AbstractC8381Lz.A00(videoStartReason), 3);
        }
        this.A00.onSeekDisengaged();
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final void engageSeek() {
        if (this.A06) {
            if (AdInternalSettings.isDebugBuild()) {
                Log.w(A0I, A01(167, 40, 10));
            }
        } else {
            this.A06 = true;
            this.A07 = EnumC8735Rh.A0A.equals(this.A05.getState());
            this.A05.A0e(false, 1);
            this.A00.onSeekEngaged();
        }
    }

    @Override // com.facebook.ads.internal.api.AdComponentViewApiProvider
    public final AdComponentViewApi getAdComponentViewApi() {
        return this.A02;
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final int getCurrentTimeMs() {
        return this.A05.getCurrentPositionInMillis();
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final int getDuration() {
        return this.A05.getDuration();
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final View getVideoView() {
        return this.A05.getVideoView();
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final float getVolume() {
        return this.A05.getVolume();
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final void initialize(AdViewConstructorParams adViewConstructorParams, MediaViewVideoRenderer mediaViewVideoRenderer) {
        C9237Zs c9237ZsA03;
        this.A00 = mediaViewVideoRenderer;
        Context context = adViewConstructorParams.getContext();
        if (context instanceof C9237Zs) {
            c9237ZsA03 = (C9237Zs) context;
        } else {
            c9237ZsA03 = C74135b.A03(context);
        }
        this.A03 = c9237ZsA03;
        switch (adViewConstructorParams.getInitializationType()) {
            case 0:
                this.A05 = new C7786Bu(c9237ZsA03);
                break;
            case 1:
                this.A05 = new C7786Bu(c9237ZsA03, adViewConstructorParams.getAttributeSet());
                break;
            case 2:
                this.A05 = new C7786Bu(c9237ZsA03, adViewConstructorParams.getAttributeSet(), adViewConstructorParams.getDefStyleAttr());
                break;
            case 3:
                this.A05 = new C7786Bu(c9237ZsA03, adViewConstructorParams.getAttributeSet(), adViewConstructorParams.getDefStyleRes());
                break;
            default:
                throw new IllegalArgumentException(A01(0, 37, 85));
        }
        this.A05.setEnableBackgroundVideo(mediaViewVideoRenderer.shouldAllowBackgroundPlayback());
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        this.A05.setLayoutParams(layoutParams);
        this.A02.addView(this.A05, -1, layoutParams);
        EnumC8350LU.A04(this.A05, EnumC8350LU.A0B);
        this.A05.getEventBus().A03(this.A0D, this.A0C, this.A0B, this.A0E, this.A09, this.A0F, this.A0A);
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final void pause(boolean z2) {
        this.A05.A0e(z2, 2);
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final void play(VideoStartReason videoStartReason) {
        this.A05.A0b(AbstractC8381Lz.A00(videoStartReason), 2);
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final void seekTo(int i3) {
        if (!this.A06) {
            boolean zIsDebugBuild = AdInternalSettings.isDebugBuild();
            String[] strArr = A0H;
            if (strArr[0].length() == strArr[4].length()) {
                throw new RuntimeException();
            }
            A0H[1] = "0wh1LQIbECU2tB2xLmMlqLa216eizCy3";
            if (zIsDebugBuild) {
                Log.w(A0I, A01(37, 90, 46));
                return;
            }
            return;
        }
        this.A05.A0Y(i3);
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final void setVolume(float f3) {
        this.A05.setVolume(f3);
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final boolean shouldAutoplay() {
        if (this.A05 == null || this.A05.getState() == EnumC8735Rh.A06) {
            return false;
        }
        return this.A01 == VideoAutoplayBehavior.ON || this.A01 == VideoAutoplayBehavior.DEFAULT;
    }
}

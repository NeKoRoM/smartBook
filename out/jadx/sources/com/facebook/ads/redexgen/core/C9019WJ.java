package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.RelativeLayout;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.MediaViewVideoRenderer;
import com.facebook.ads.internal.api.DefaultMediaViewVideoRendererApi;
import com.facebook.ads.internal.api.MediaViewVideoRendererApi;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.WJ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9019WJ extends C74105Y implements DefaultMediaViewVideoRendererApi {
    public static byte[] A0F;
    public static String[] A0G = {"gicLODNc4Ss02ASp0SH6jYH1jReGCf7D", "ud1g41PfTpgHVgN2zMRJY9l5AGp7t", "qgXpVhlOa1wHLevNk8n", "YvRZAMwcrsdunGxdPmTtNWzK4vSRpQc4", "eiRiwAROr6ki2Hau4nBgoUP0cJGv3yGG", "AknM7mKZVSENDtzyALrGWQlwPvra0WAt", "RqySj6gASebQYnIOdgQzgXbIWVvFlmni", "rcToBCOkHOudlFUS35924ELLk4KD1"};
    public static final String A0H;
    public MediaViewVideoRenderer A00;
    public C9237Zs A01;
    public InterfaceC8226JP A02;
    public C7786Bu A04;
    public C75197V A05;
    public ViewOnClickListenerC75147O A06;
    public AbstractC8737Rj A07;
    public C8738Rk A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public final InterfaceC8680Qo A0C = new C9025WP(this);
    public final AtomicBoolean A0D = new AtomicBoolean(false);
    public final AtomicBoolean A0E = new AtomicBoolean(false);
    public EnumC8236JZ A03 = EnumC8236JZ.A03;

    public static String A06(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 77);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0E() {
        A0F = new byte[]{Ascii.f52493VT, 44, 52, 35, 46, 43, 38, 98, 48, 39, 44, 38, 39, 48, 39, 48, 98, 33, 42, 43, 46, 38, 98, 33, 45, 44, 36, 43, 37, 108, 7, 47, 46, 35, 43, Ascii.f52483FS, 35, 47, 61, Ascii.f52483FS, 35, 46, 47, 37, 106, 35, 57, 106, 36, Utf8.REPLACEMENT_BYTE, 38, 38, 113, 106, Utf8.REPLACEMENT_BYTE, 36, 43, 40, 38, 47, 106, 62, 37, 106, 44, 35, 36, 46, 106, 35, 62, 100, 122, 65, 78, 77, 67, 74, Ascii.f52489SI, 91, 64, Ascii.f52489SI, 73, 70, 65, 75, Ascii.f52489SI, 98, 74, 75, 70, 78, 121, 70, 74, 88, 121, 70, 75, 74, 64, Ascii.f52489SI, 76, 71, 70, 67, 75, 1};
    }

    static {
        A0E();
        A0H = C9019WJ.class.getSimpleName();
    }

    private C9024WO A00(MediaViewVideoRendererApi mediaViewVideoRendererApi) {
        return new C9024WO(this, mediaViewVideoRendererApi);
    }

    private C9023WN A01(MediaViewVideoRendererApi mediaViewVideoRendererApi) {
        return new C9023WN(this, mediaViewVideoRendererApi);
    }

    private C9021WL A02() {
        return new C9021WL(this);
    }

    private C8738Rk A05() {
        return new C8738Rk(this.A00, 50, true, new WeakReference(this.A07), this.A01);
    }

    private void A09() {
        if (this.A04 != null) {
            C7786Bu c7786Bu = this.A04;
            if (A0G[6].charAt(16) != 'd') {
                throw new RuntimeException();
            }
            A0G[5] = "Ntv0Vby76dSesAjQjgB6ptCIElpzOEzL";
            ((C8681Qp) c7786Bu.getVideoView()).setViewImplInflationListener(this.A0C);
        }
    }

    private void A0A() {
        if (this.A04 != null) {
            this.A04.getVideoView().setOnTouchListener(new ViewOnTouchListenerC8225JO(this));
        }
    }

    private void A0B() {
        if (this.A04 != null) {
            ((C8681Qp) this.A04.getVideoView()).setViewImplInflationListener(null);
        }
    }

    private void A0C() {
        if (this.A00.getVisibility() == 0 && this.A09 && this.A00.hasWindowFocus()) {
            this.A08.A0U();
            return;
        }
        if (this.A04 != null) {
            EnumC8735Rh state = this.A04.getState();
            String[] strArr = A0G;
            if (strArr[7].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            A0G[4] = "z79LrkWpr7afRwAllWq14kp6jWBswbkV";
            if (state == EnumC8735Rh.A05) {
                this.A0B = true;
            }
        }
        this.A08.A0V();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0D() {
        this.A03 = EnumC8236JZ.A03;
        A0B();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0I(C9007W7 c9007w7, InterfaceC8226JP interfaceC8226JP) {
        String url;
        this.A0A = false;
        this.A0B = false;
        this.A02 = interfaceC8226JP;
        A09();
        C75197V c75197v = this.A05;
        if (c9007w7 != null && c9007w7.getAdCoverImage() != null) {
            C8231JU adCoverImage = c9007w7.getAdCoverImage();
            String[] strArr = A0G;
            if (strArr[0].charAt(7) != strArr[3].charAt(7)) {
                throw new RuntimeException();
            }
            A0G[5] = "TnDtOWvYiNMfLmp09Wf7ctnD5adJ0dsa";
            url = adCoverImage.getUrl();
        } else {
            url = null;
        }
        c75197v.setImage(url, new C9022WM(this));
        this.A03 = c9007w7.A18();
        this.A06.setPlayAccessibilityLabel(c9007w7.A1E());
        this.A06.setPauseAccessibilityLabel(c9007w7.A1D());
        this.A08.A0U();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0J(EnumC8684Qs enumC8684Qs) {
        if (this.A04 != null) {
            this.A04.A0b(enumC8684Qs, 24);
        } else {
            if (!AdInternalSettings.isDebugBuild()) {
                return;
            }
            Log.e(A0H, A06(30, 42, 7));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0K() {
        if (this.A04 == null || this.A04.getState() == EnumC8735Rh.A06) {
            return false;
        }
        return this.A03 == EnumC8236JZ.A05 || this.A03 == EnumC8236JZ.A03;
    }

    @Override // com.facebook.ads.internal.api.DefaultMediaViewVideoRendererApi
    public final void initialize(Context context, MediaViewVideoRenderer mediaViewVideoRenderer, MediaViewVideoRendererApi mediaViewVideoRendererApi, int i3) {
        InterfaceC8228JR interfaceC8228JRA01;
        ((C74105Y) mediaViewVideoRendererApi.getAdComponentViewApi()).A00(this);
        switch (i3) {
            case 0:
                interfaceC8228JRA01 = A01(mediaViewVideoRendererApi);
                break;
            case 1:
                interfaceC8228JRA01 = A00(mediaViewVideoRendererApi);
                break;
            default:
                throw new IllegalArgumentException(A06(0, 30, 15));
        }
        ((C74195h) mediaViewVideoRendererApi).A06(interfaceC8228JRA01);
        this.A01 = C74135b.A03(context);
        this.A00 = mediaViewVideoRenderer;
        this.A05 = new C75197V(this.A01);
        this.A07 = A02();
        this.A08 = A05();
        float density = AbstractC8345LP.A02;
        int bigPadding = (int) (2.0f * density);
        int smallPadding = (int) (25.0f * density);
        this.A06 = new ViewOnClickListenerC75147O(this.A01);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(9);
        layoutParams.addRule(12);
        this.A06.setPadding(bigPadding, smallPadding, smallPadding, bigPadding);
        this.A06.setLayoutParams(layoutParams);
        int i4 = 0;
        while (true) {
            int i5 = this.A00.getChildCount();
            if (A0G[2].length() == 26) {
                throw new RuntimeException();
            }
            A0G[6] = "7BCad5LO6te39ERddnjUHTKJR8zzbght";
            if (i4 < i5) {
                View childAt = this.A00.getChildAt(0);
                if (childAt instanceof C7786Bu) {
                    this.A04 = (C7786Bu) childAt;
                } else {
                    i4++;
                }
            }
        }
        if (this.A04 == null) {
            if (AdInternalSettings.isDebugBuild()) {
                Log.e(A0H, A06(72, 36, 98));
            }
        } else {
            this.A04.A0c(this.A05);
            C7786Bu c7786Bu = this.A04;
            ViewOnClickListenerC75147O viewOnClickListenerC75147O = this.A06;
            String[] strArr = A0G;
            if (strArr[0].charAt(7) != strArr[3].charAt(7)) {
                c7786Bu.A0c(viewOnClickListenerC75147O);
            } else {
                A0G[5] = "Z21owOXIiAfqNY46KReygSjUmuqXSFx4";
                c7786Bu.A0c(viewOnClickListenerC75147O);
            }
        }
        this.A08.A0W(0);
        this.A08.A0X(IronSourceConstants.INTERSTITIAL_DAILY_CAPPED);
        interfaceC8228JRA01.AGT();
    }

    @Override // com.facebook.ads.redexgen.core.C74105Y, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A09 = true;
        A0C();
    }

    @Override // com.facebook.ads.redexgen.core.C74105Y, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A09 = false;
        A0C();
    }

    @Override // com.facebook.ads.internal.api.DefaultMediaViewVideoRendererApi
    public final void onPrepared() {
        boolean zA0p = C8187Im.A0p(this.A01);
        this.A00.setOnTouchListener(new ViewOnTouchListenerC8224JN(this, zA0p));
        if (!zA0p) {
            A0A();
        }
    }

    @Override // com.facebook.ads.redexgen.core.C74105Y, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void onVisibilityChanged(View view, int i3) {
        super.onVisibilityChanged(view, i3);
        A0C();
    }

    @Override // com.facebook.ads.redexgen.core.C74105Y, com.facebook.ads.internal.api.AdComponentView
    public final void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        A0C();
    }
}

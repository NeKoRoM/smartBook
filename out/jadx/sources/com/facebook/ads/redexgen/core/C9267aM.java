package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.DefaultMediaViewVideoRenderer;
import com.facebook.ads.MediaView;
import com.facebook.ads.MediaViewListener;
import com.facebook.ads.MediaViewVideoRenderer;
import com.facebook.ads.NativeAd;
import com.facebook.ads.internal.api.AdComponentView;
import com.facebook.ads.internal.api.AdComponentViewApi;
import com.facebook.ads.internal.api.AdComponentViewParentApi;
import com.facebook.ads.internal.api.AdViewConstructorParams;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.facebook.ads.internal.api.MediaViewApi;
import com.facebook.ads.internal.api.NativeAdBaseApi;
import com.facebook.ads.internal.context.Repairable;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aM */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9267aM extends C74105Y implements MediaViewApi, Repairable, InterfaceC75267e {
    public static byte[] A0E;
    public static String[] A0F = {"opPNeHLRCwNMjghH70VvpS5N8kNNBiJu", "eEOY2RUjN4bpbDsCyz0GPhNNbfKnjNLD", "VFQc0pqb8IELGhnpfLoj2hUSBo2VhTCu", "GBUHck22", "gxS7cL5mKFosIlCCzwl1gr8LaZQoy", "JvRhV7isjcFk5", "Q8NK4BrUIZ6kI5bk", "yT7QEu4e"};
    public static final String A0G;
    public View A00;
    public View A01;
    public ImageView A02;
    public MediaView A03;
    public MediaViewListener A04;
    public MediaViewVideoRenderer A05;
    public AdComponentViewParentApi A06;
    public C9237Zs A07;
    public C72663C A08;
    public C8511O5 A09;
    public C7755BN A0A;
    public C8658QS A0B;
    public boolean A0C;
    public boolean A0D;

    public static String A04(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i3, i3 + i4);
        int i6 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A0F;
            if (strArr[6].length() == strArr[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0F;
            strArr2[6] = "ck5ggAbj2vioxfDq";
            strArr2[4] = "NneLGMvrJ83sFMBsADIKrHrKRcoTv";
            if (i6 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 74);
            i6++;
        }
    }

    public static void A08() {
        A0E = new byte[]{-61, -31, -14, -17, -11, -13, -27, -20, -96, -14, -27, -18, -28, -27, -14, -27, -14, -96, -19, -11, -13, -12, -96, -30, -27, -96, -13, -27, -12, -96, -30, -27, -26, -17, -14, -27, -96, -18, -31, -12, -23, -10, -27, -63, -28, -82, 9, 5, 4, 56, 39, 44, 40, 49, 38, 40, 17, 40, 55, 58, 50, 53, 46, -52, -16, -28, -22, -24, -93, -11, -24, -15, -25, -24, -11, -24, -11, -93, -16, -8, -10, -9, -93, -27, -24, -93, -10, -24, -9, -93, -27, -24, -23, -14, -11, -24, -93, -15, -28, -9, -20, -7, -24, -60, -25, -79, -7, Ascii.f52484GS, 17, Ascii.ETB, Ascii.NAK, -48, 34, Ascii.NAK, Ascii.f52488RS, Ascii.DC4, Ascii.NAK, 34, Ascii.NAK, 34, -48, Ascii.f52484GS, 37, 35, 36, -48, Ascii.DC2, Ascii.NAK, -48, 35, Ascii.NAK, 36, -48, Ascii.DC2, Ascii.NAK, Ascii.SYN, Ascii.f52492US, 34, Ascii.NAK, -48, Ascii.f52488RS, 17, 36, Ascii.f52481EM, 38, Ascii.NAK, -14, 17, Ascii.f52488RS, Ascii.f52488RS, Ascii.NAK, 34, -15, Ascii.DC4, -34, -83, -46, -38, -59, -48, -51, -56, -124, -70, -51, -55, -37, -124, -57, -45, -46, -41, -40, -42, -39, -57, -40, -45, -42, -124, -44, -59, -42, -59, -47, -41, -124, -40, -35, -44, -55, -110, -62, -43, -24, -35, -22, -39, -108, -75, -40, -108, -67, -41, -29, -30, -108, -35, -25, -108, -30, -23, -32, -32, -94, -26, -7, -12, -11, -1, -80, 2, -11, -2, -12, -11, 2, -11, 2, -80, -3, 5, 3, 4, -80, -14, -11, -80, 3, -11, 4, -80, -14, -11, -10, -1, 2, -11, -80, -2, -15, 4, -7, 6, -11, -47, -12, -66, -41, -26, -33, -70, -58, -60, -123, -67, -72, -70, -68, -71, -58, -58, -62, -123, -72, -69, -54, -123, -59, -72, -53, -64, -51, -68, -123, -70, -61, -64, -70, -62, -68, -69, -15, -28, -33, -32, -22, -48, -19, -25, -72};
    }

    static {
        A08();
        A0G = MediaView.class.getSimpleName();
    }

    private void A05() {
        if (this.A0A != null) {
            this.A0A.setVisibility(8);
            AbstractC72833T.A0A(this.A0A.getDynamicWebViewController().A0O(), new ColorDrawable(0));
            this.A03.removeView(this.A0A);
            this.A0A = null;
        }
    }

    private void A06() {
        if (!this.A0D) {
            if (this.A01 != null) {
                AbstractC8385M3.A0J(this.A08);
            }
            float f3 = AbstractC8345LP.A02;
            float density = 4.0f * f3;
            int hPadding = Math.round(density);
            float density2 = 12.0f * f3;
            int vPadding = Math.round(density2);
            this.A08.setChildSpacing(hPadding);
            this.A08.setPadding(0, vPadding, 0, vPadding);
            this.A08.setVisibility(8);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13);
            this.A01 = this.A08;
            this.A03.addView(this.A01, layoutParams);
            return;
        }
        throw new IllegalStateException(A04(0, 46, 54));
    }

    private void A07() {
        EnumC8350LU.A04(this.A03, EnumC8350LU.A0B);
        EnumC8350LU.A04(this.A09, EnumC8350LU.A0B);
        EnumC8350LU.A04(this.A05, EnumC8350LU.A0B);
        EnumC8350LU.A04(this.A01, EnumC8350LU.A0B);
    }

    private final void A09(View view, ViewGroup.LayoutParams layoutParams) {
        A01(false);
        this.A03.addView(view, layoutParams);
        A01(true);
    }

    private void A0A(View view, C9007W7 c9007w7) {
        if (this.A0B != null) {
            this.A03.removeView(this.A0B);
        }
        if (!c9007w7.A1f()) {
            return;
        }
        String strA1C = c9007w7.A1C();
        if (this.A03.getContext() == null) {
            return;
        }
        this.A0B = AbstractC8657QR.A01(this.A07, strA1C);
        if (this.A0B != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(5, view.getId());
            layoutParams.addRule(7, view.getId());
            layoutParams.addRule(6, view.getId());
            layoutParams.addRule(8, view.getId());
            if (Build.VERSION.SDK_INT >= 17) {
                layoutParams.addRule(16, view.getId());
                layoutParams.addRule(17, view.getId());
            }
            A09(this.A0B, layoutParams);
            this.A06.bringChildToFront(this.A0B);
        }
    }

    private void A0B(ImageView imageView) {
        if (!this.A0D) {
            ImageView imageView2 = this.A02;
            if (A0F[5].length() != 13) {
                throw new RuntimeException();
            }
            A0F[1] = "0pGJtKTiEG7M1QZmgSqLESVqtH6XSoGw";
            if (imageView2 != null) {
                AbstractC8385M3.A0J(this.A02);
            }
            imageView.setVisibility(8);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13);
            this.A03.addView(imageView, layoutParams);
            imageView.setId(AbstractC8385M3.A00());
            this.A02 = imageView;
            return;
        }
        throw new IllegalStateException(A04(106, 49, 102));
    }

    private final void A0C(C9237Zs c9237Zs, AttributeSet attributeSet, int i3, int i4, MediaView mediaView) {
        this.A03 = mediaView;
        A0B(new ImageView(c9237Zs, attributeSet, i3, i4));
        A0H(new C8511O5(c9237Zs, attributeSet, i3, i4));
        this.A08 = new C72663C(c9237Zs, attributeSet, i3);
        A06();
        setVideoRenderer(new DefaultMediaViewVideoRenderer(c9237Zs, attributeSet, i3, i4));
        A07();
    }

    private final void A0D(C9237Zs c9237Zs, AttributeSet attributeSet, int i3, MediaView mediaView) {
        this.A03 = mediaView;
        A0B(new ImageView(c9237Zs, attributeSet, i3));
        A0H(new C8511O5(c9237Zs, attributeSet, i3));
        this.A08 = new C72663C(c9237Zs, attributeSet, i3);
        A06();
        setVideoRenderer(new DefaultMediaViewVideoRenderer(c9237Zs, attributeSet, i3));
        A07();
    }

    private final void A0E(C9237Zs c9237Zs, AttributeSet attributeSet, MediaView mediaView) {
        this.A03 = mediaView;
        A0B(new ImageView(c9237Zs, attributeSet));
        A0H(new C8511O5(c9237Zs, attributeSet));
        this.A08 = new C72663C(c9237Zs, attributeSet);
        A06();
        setVideoRenderer(new DefaultMediaViewVideoRenderer(c9237Zs, attributeSet));
        A07();
    }

    private final void A0F(C9237Zs c9237Zs, MediaView mediaView) {
        this.A03 = mediaView;
        A0B(new ImageView(c9237Zs));
        A0H(new C8511O5(c9237Zs));
        this.A08 = new C72663C(c9237Zs);
        A06();
        setVideoRenderer(new DefaultMediaViewVideoRenderer(c9237Zs));
        A07();
    }

    private void A0G(C9007W7 c9007w7, boolean z2, C8231JU c8231ju) {
        AsyncTaskC8926Un asyncTaskC8926UnA04 = new AsyncTaskC8926Un(this.A02, this.A07).A04();
        if (z2) {
            asyncTaskC8926UnA04.A06(new C9274aT(this, c9007w7));
        }
        asyncTaskC8926UnA04.A07(c8231ju.getUrl());
    }

    private void A0H(C8511O5 c8511o5) {
        if (!this.A0D) {
            if (this.A09 != null) {
                this.A03.removeView(this.A09);
            }
            c8511o5.setVisibility(8);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13);
            this.A03.addView(c8511o5, layoutParams);
            this.A09 = c8511o5;
            return;
        }
        throw new IllegalStateException(A04(63, 43, 57));
    }

    private boolean A0I(NativeAd nativeAd) {
        List<NativeAd> carousel = ((C74225k) nativeAd.getNativeAdApi()).A03();
        if (carousel == null) {
            return false;
        }
        Iterator<NativeAd> it = carousel.iterator();
        while (it.hasNext()) {
            if (it.next().getAdCoverImage() == null) {
                return false;
            }
        }
        if (A0F[5].length() != 13) {
            throw new RuntimeException();
        }
        String[] strArr = A0F;
        strArr[6] = "NNKiamhSotpSBh0S";
        strArr[4] = "WQowSckFUFZtjqKDGN1yGWQ8HKryj";
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0J(NativeAd nativeAd) {
        return Build.VERSION.SDK_INT >= 14 && !TextUtils.isEmpty(((C74225k) nativeAd.getNativeAdApi()).A02());
    }

    /* JADX WARN: Code duplicated, block: B:67:0x02f3  */
    public final void A0L(NativeAd nativeAd) {
        AbstractC9380cE c8007Fo;
        ViewParent parent;
        C9237Zs adObjectContext = ((C9007W7) nativeAd.getInternalNativeAd()).A11();
        adObjectContext.A0N(this);
        this.A07.A0K(adObjectContext);
        this.A07.A0J(adObjectContext.A0E());
        this.A0D = true;
        C9007W7 c9007w7A0L = C9007W7.A0L(nativeAd.getInternalNativeAd());
        c9007w7A0L.A1S(this.A03);
        this.A02.setVisibility(8);
        this.A02.setImageDrawable(null);
        if (c9007w7A0L.A0z() != null && c9007w7A0L.A0z().A19()) {
            if (!TextUtils.isEmpty(c9007w7A0L.A0z().A1P().A0E().A08())) {
                c9007w7A0L.A11().A0E().AGg(EnumC71100e.A0A);
            } else {
                c9007w7A0L.A11().A0E().AGg(EnumC71100e.A09);
            }
            A05();
            this.A09.setVisibility(8);
            this.A09.setImage(null, null);
            this.A05.setVisibility(8);
            this.A05.unsetNativeAd();
            ((C74195h) this.A05.getMediaViewVideoRendererApi()).A03();
            if (this.A01 != null) {
                this.A01.setVisibility(8);
                if (this.A01 instanceof C8502Nw) {
                    ((C8502Nw) this.A01).A04();
                } else {
                    ((C7980FL) this.A01).setAdapter(null);
                }
            }
            A01(false);
            this.A0A = new C7755BN(this.A07, this.A07.A09(), new C9272aR(this, c9007w7A0L, nativeAd), c9007w7A0L.A0z(), A04(261, 31, 13), 4, c9007w7A0L.A19());
            EnumC8350LU.A04(this.A0A, EnumC8350LU.A0B);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(13);
            this.A03.addView(this.A0A, layoutParams);
            this.A00 = this.A0A;
            bringChildToFront(this.A0A);
            this.A0A.setVisibility(0);
            A0A(this.A0A, c9007w7A0L);
            A01(true);
            return;
        }
        if (A0I(nativeAd)) {
            c9007w7A0L.A11().A0E().AGg(EnumC71100e.A04);
            boolean z2 = c9007w7A0L.A17() == EnumC8234JX.A0B;
            if (!C8187Im.A2i(this.A07) || z2) {
                this.A01 = this.A08;
                ((C72663C) this.A01).setCurrentPosition(0);
                ((C72663C) this.A01).setShowTextInCarousel(z2);
                if (!z2) {
                    c8007Fo = new C8007Fo((C72663C) this.A01, c9007w7A0L.A1H(), this.A07);
                } else {
                    c8007Fo = new C8008Fp(this.A07, (C72663C) this.A01, c9007w7A0L.A1H(), c9007w7A0L.A16());
                }
                c8007Fo.A0G(new C9271aQ(this, c9007w7A0L));
                ((C7980FL) this.A01).setAdapter(c8007Fo);
            } else {
                A01(false);
                int width = this.A03.getWidth();
                if (width == 0) {
                    if (this.A03.getParent() instanceof ViewGroup) {
                        parent = this.A03.getParent();
                    } else {
                        parent = null;
                    }
                    ViewGroup viewGroup = (ViewGroup) parent;
                    while (width == 0 && viewGroup != null) {
                        width = viewGroup.getWidth();
                        boolean z3 = viewGroup.getParent() instanceof ViewGroup;
                        String[] strArr = A0F;
                        if (strArr[2].charAt(31) != strArr[0].charAt(31)) {
                            throw new RuntimeException();
                        }
                        String[] strArr2 = A0F;
                        strArr2[6] = "X2xGJjQ8zu6cU8Eo";
                        strArr2[4] = "AZj2zr3QMe0wQwV9kynIxRcnRDB4X";
                        viewGroup = (ViewGroup) (z3 ? viewGroup.getParent() : null);
                    }
                }
                AbstractC8385M3.A0J(this.A01);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams2.addRule(13);
                this.A01 = new C8502Nw(this.A07);
                this.A03.addView(this.A01, layoutParams2);
                ((C8502Nw) this.A01).A05(c9007w7A0L, width);
                AbstractC8385M3.A0K(this.A01);
                A01(true);
            }
            this.A00 = this.A01;
            A05();
            this.A09.setVisibility(8);
            this.A09.setImage(null, null);
            this.A05.setVisibility(8);
            this.A05.unsetNativeAd();
            ((C74195h) this.A05.getMediaViewVideoRendererApi()).A03();
            bringChildToFront(this.A01);
            this.A01.setVisibility(0);
            A0A(this.A01, c9007w7A0L);
            return;
        }
        boolean zA0J = A0J(nativeAd);
        String[] strArr3 = A0F;
        if (strArr3[3].length() != strArr3[7].length()) {
            throw new RuntimeException();
        }
        A0F[5] = "QrlGDx1qLp0kN";
        if (zA0J) {
            c9007w7A0L.A11().A0E().AGg(EnumC71100e.A0D);
            c9007w7A0L.A1d(this.A0C);
            this.A00 = this.A05.getMediaViewVideoRendererApi().getVideoView();
            A05();
            this.A09.setVisibility(8);
            this.A09.setImage(null, null);
            if (this.A01 != null) {
                this.A01.setVisibility(8);
                if (this.A01 instanceof C8502Nw) {
                    ((C8502Nw) this.A01).A04();
                } else {
                    ((C7980FL) this.A01).setAdapter(null);
                }
            }
            bringChildToFront(this.A05);
            MediaViewVideoRenderer mediaViewVideoRenderer = this.A05;
            String[] strArr4 = A0F;
            if (strArr4[2].charAt(31) != strArr4[0].charAt(31)) {
                String[] strArr5 = A0F;
                strArr5[2] = "KRt7yuKunmEFowe58PEdTHnfFAzQvUNu";
                strArr5[0] = "FpiuEPXAVB8biFGx18DJjcPDa6TrT1Ju";
                mediaViewVideoRenderer.setNativeAd(nativeAd);
                ((C74195h) this.A05.getMediaViewVideoRendererApi()).A04(nativeAd);
                this.A05.setVisibility(0);
                if (c9007w7A0L.getAdCoverImage() != null) {
                    new AsyncTaskC8926Un(this.A03, this.A07).A05(this.A03.getHeight(), this.A03.getWidth()).A06(new C9270aP(this, c9007w7A0L)).A07(c9007w7A0L.getAdCoverImage().getUrl());
                }
            } else {
                String[] strArr6 = A0F;
                strArr6[6] = "rknJE6EzKshvoL3E";
                strArr6[4] = "1VlRGSe6v9ZgAEzaXTE4MJVCDSD8V";
                mediaViewVideoRenderer.setNativeAd(nativeAd);
                ((C74195h) this.A05.getMediaViewVideoRendererApi()).A04(nativeAd);
                this.A05.setVisibility(0);
                if (c9007w7A0L.getAdCoverImage() != null) {
                    new AsyncTaskC8926Un(this.A03, this.A07).A05(this.A03.getHeight(), this.A03.getWidth()).A06(new C9270aP(this, c9007w7A0L)).A07(c9007w7A0L.getAdCoverImage().getUrl());
                }
            }
            if (BuildConfigApi.isDebug()) {
                Log.i(A0G, A04(292, 9, 49) + ((C74225k) nativeAd.getNativeAdApi()).A02());
            }
            A0A(this.A05, c9007w7A0L);
            return;
        }
        if (nativeAd.getAdCoverImage() == null) {
            return;
        }
        c9007w7A0L.A11().A0E().AGg(EnumC71100e.A0B);
        this.A00 = this.A09.getBodyImageView();
        A05();
        this.A05.setVisibility(8);
        this.A05.unsetNativeAd();
        ((C74195h) this.A05.getMediaViewVideoRendererApi()).A03();
        if (this.A01 != null) {
            this.A01.setVisibility(8);
            if (this.A01 instanceof C8502Nw) {
                ((C8502Nw) this.A01).A04();
            } else {
                ((C7980FL) this.A01).setAdapter(null);
            }
        }
        bringChildToFront(this.A09);
        this.A09.setVisibility(0);
        new AsyncTaskC8926Un(this.A09, this.A07).A05(this.A03.getHeight(), this.A03.getWidth()).A06(new C9269aO(this, c9007w7A0L)).A07(c9007w7A0L.getAdCoverImage().getUrl());
        A0A(this.A09, c9007w7A0L);
    }

    public final void A0M(NativeAdBaseApi nativeAdBaseApi, boolean z2) {
        C9237Zs c9237ZsA11 = ((C9007W7) nativeAdBaseApi).A11();
        C9237Zs adObjectContext = this.A07;
        adObjectContext.A0K(c9237ZsA11);
        c9237ZsA11.A0N(this);
        this.A0D = true;
        C9007W7 c9007w7A0L = C9007W7.A0L(nativeAdBaseApi);
        c9007w7A0L.A1R(this.A03);
        this.A09.setVisibility(8);
        this.A09.setImage(null, null);
        this.A05.setVisibility(8);
        this.A05.unsetNativeAd();
        ((C74195h) this.A05.getMediaViewVideoRendererApi()).A03();
        if (this.A01 != null) {
            this.A01.setVisibility(8);
            if (this.A01 instanceof C8502Nw) {
                ((C8502Nw) this.A01).A04();
            } else {
                ((C7980FL) this.A01).setAdapter(null);
            }
        }
        this.A02.setVisibility(0);
        bringChildToFront(this.A02);
        this.A00 = this.A02;
        C8231JU adIcon = c9007w7A0L.getAdIcon();
        if (adIcon != null) {
            C74786f c74786fA10 = c9007w7A0L.A10();
            if (A0F[1].charAt(7) == 'A') {
                throw new RuntimeException();
            }
            String[] strArr = A0F;
            strArr[3] = "8vonm0Gh";
            strArr[7] = "EfYx5Mmt";
            Bitmap bitmapA0M = c74786fA10.A0M(adIcon.getUrl());
            if (bitmapA0M != null) {
                this.A02.setImageBitmap(bitmapA0M);
                if (z2) {
                    this.A03.post(new C9275aU(this, c9007w7A0L));
                }
            } else {
                A0G(c9007w7A0L, z2, adIcon);
            }
        } else {
            InterfaceC9006W6 interfaceC9006W6A15 = c9007w7A0L.A15();
            AdErrorType adErrorType = AdErrorType.NATIVE_AD_IS_NOT_LOADED;
            c9237ZsA11.A0E().A38(c9007w7A0L.A0x(), adErrorType.getErrorCode(), adErrorType.getDefaultErrorMessage());
            if (interfaceC9006W6A15 != null) {
                interfaceC9006W6A15.ABs(C8242Jg.A00(adErrorType));
            }
            Log.e(A04(46, 17, 121), adErrorType.getDefaultErrorMessage());
            if (nativeAdBaseApi.isAdLoaded()) {
                C9237Zs adObjectContext2 = this.A07;
                adObjectContext2.A07().AA0(A04(258, 3, 44), AbstractC75628E.A0W, new C75638F(A04(PsExtractor.AUDIO_STREAM, 23, 42)));
            }
        }
        A0A(this.A02, c9007w7A0L);
    }

    public final boolean A0N() {
        if (this.A01 != null) {
            View view = this.A01;
            if (A0F[5].length() != 13) {
                throw new RuntimeException();
            }
            String[] strArr = A0F;
            strArr[3] = "f43XNCk8";
            strArr[7] = "DdRxJSTL";
            if (view.getVisibility() == 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75267e
    public final C9237Zs A6G() {
        return this.A07;
    }

    @Override // com.facebook.ads.redexgen.core.C74105Y, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void bringChildToFront(View view) {
        if (view != this.A01 && view != this.A05 && view != this.A09) {
            ImageView imageView = this.A02;
            if (A0F[5].length() != 13) {
                throw new RuntimeException();
            }
            A0F[1] = "R8dYcckG0onv7yQggjKFRkmHXZbq9UJh";
            if (view != imageView) {
                return;
            }
        }
        this.A06.bringChildToFront(view);
        if (this.A0B != null) {
            this.A06.bringChildToFront(this.A0B);
        }
    }

    @Override // com.facebook.ads.internal.api.MediaViewApi
    public final void destroy() {
        this.A05.pause(false);
        this.A05.getMediaViewVideoRendererApi().destroy();
    }

    @Override // com.facebook.ads.internal.api.AdComponentViewApiProvider
    public final AdComponentViewApi getAdComponentViewApi() {
        return this;
    }

    @Override // com.facebook.ads.internal.api.MediaViewApi
    public final View getAdContentsView() {
        return this.A00;
    }

    @Override // com.facebook.ads.internal.api.MediaViewApi
    public final int getMediaHeight() {
        if (this.A09.getVisibility() == 0) {
            return this.A09.getImageHeight();
        }
        if (this.A05.getVisibility() == 0) {
            return this.A05.getMediaViewVideoRendererApi().getVideoView().getHeight();
        }
        if (this.A03.getVisibility() == 0) {
            return this.A03.getHeight();
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0055, code lost:
    
        if (r3.getVisibility() == 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0065, code lost:
    
        return r4.A05.getMediaViewVideoRendererApi().getVideoView().getWidth();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x006a, code lost:
    
        if (r3.getVisibility() == 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0073, code lost:
    
        if (r4.A03.getVisibility() != 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007b, code lost:
    
        return r4.A03.getWidth();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007c, code lost:
    
        return 0;
     */
    @Override // com.facebook.ads.internal.api.MediaViewApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int getMediaWidth() {
        if (this.A09.getVisibility() == 0) {
            int imageWidth = this.A09.getImageWidth();
            String[] strArr = A0F;
            if (strArr[2].charAt(31) != strArr[0].charAt(31)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0F;
            strArr2[6] = "us0p5hBNoGIfish2";
            strArr2[4] = "DFvDCw92fILzmemlu9XfPwpsPQRiq";
            return imageWidth;
        }
        MediaViewVideoRenderer mediaViewVideoRenderer = this.A05;
        if (A0F[1].charAt(7) != 'A') {
            String[] strArr3 = A0F;
            strArr3[3] = "7zc9sXuG";
            strArr3[7] = "ncWuDUJK";
        }
    }

    @Override // com.facebook.ads.internal.api.MediaViewApi
    public final void initialize(AdViewConstructorParams adViewConstructorParams, MediaView mediaView) {
        Context context = adViewConstructorParams.getContext();
        if (context instanceof C9237Zs) {
            this.A07 = (C9237Zs) context;
        } else {
            this.A07 = C74135b.A03(context);
        }
        this.A07.A0N(this);
        switch (adViewConstructorParams.getInitializationType()) {
            case 0:
                A0F(this.A07, mediaView);
                break;
            case 1:
                A0E(this.A07, adViewConstructorParams.getAttributeSet(), mediaView);
                break;
            case 2:
                C9237Zs c9237Zs = this.A07;
                AttributeSet attributeSet = adViewConstructorParams.getAttributeSet();
                if (A0F[1].charAt(7) == 'A') {
                    throw new RuntimeException();
                }
                A0F[1] = "4tObUcmoIw93Quo4uXvWt9YCbUPkknut";
                A0D(c9237Zs, attributeSet, adViewConstructorParams.getDefStyleAttr(), mediaView);
                break;
                break;
            case 3:
                A0C(this.A07, adViewConstructorParams.getAttributeSet(), adViewConstructorParams.getDefStyleAttr(), adViewConstructorParams.getDefStyleRes(), mediaView);
                break;
            default:
                throw new IllegalArgumentException(A04(155, 37, 26));
        }
        A01(true);
    }

    @Override // com.facebook.ads.redexgen.core.C74105Y, com.facebook.ads.internal.api.AdComponentViewApi
    public final void onAttachedToView(AdComponentView adComponentView, AdComponentViewParentApi adComponentViewParentApi) {
        super.onAttachedToView(adComponentView, adComponentViewParentApi);
        this.A06 = adComponentViewParentApi;
    }

    @Override // com.facebook.ads.internal.context.Repairable
    public final void repair(Throwable th) {
        int width = this.A03.getWidth();
        int currentHeight = this.A03.getHeight();
        if (width > 0 && currentHeight > 0) {
            this.A03.repair(th);
            this.A03.getLayoutParams().width = width;
            this.A03.getLayoutParams().height = currentHeight;
            this.A03.setBackgroundColor(-3355444);
            return;
        }
        this.A03.repair(th);
    }

    @Override // com.facebook.ads.internal.api.MediaViewApi
    public final void setListener(MediaViewListener mediaViewListener) {
        this.A04 = mediaViewListener;
        if (mediaViewListener == null) {
            ((C74195h) this.A05.getMediaViewVideoRendererApi()).A07(null);
        } else {
            ((C74195h) this.A05.getMediaViewVideoRendererApi()).A07(new C9268aN(this, mediaViewListener));
        }
    }

    @Override // com.facebook.ads.internal.api.MediaViewApi
    public final void setVideoRenderer(MediaViewVideoRenderer mediaViewVideoRenderer) {
        if (!this.A0D) {
            if (this.A05 != null) {
                this.A03.removeView(this.A05);
                this.A05.getMediaViewVideoRendererApi().destroy();
            }
            ((C74195h) mediaViewVideoRenderer.getMediaViewVideoRendererApi()).A05(this.A07.A09());
            mediaViewVideoRenderer.setVisibility(8);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13);
            ((C9267aM) this.A03.getMediaViewApi()).A09(mediaViewVideoRenderer, layoutParams);
            this.A05 = mediaViewVideoRenderer;
            this.A0C = !(this.A05 instanceof DefaultMediaViewVideoRenderer);
            mediaViewVideoRenderer.setId(AbstractC8385M3.A00());
            return;
        }
        throw new IllegalStateException(A04(215, 43, 70));
    }
}

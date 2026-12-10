package com.facebook.ads.redexgen.core;

import android.R;
import android.animation.ObjectAnimator;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.view.animation.LinearInterpolator;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.N5 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8449N5 extends RelativeLayout implements InterfaceC8685Qt {
    public static byte[] A08;
    public static String[] A09 = {"QrML4Ecz92sfYCeCtaSnFCosFmipGlTz", "VhmrcYjsqpOA7Iy", "ZK9HRS350jRidth", "ZjYoflRzQYTDfI0m0JAvuVl9vp7GlkSu", "MmC", "ZvQ3uBw3DQ7M1xesozkO3pU9", "XD5i8EmzP8U96tjWoOsk6YaJBmNCgDM7", "cjtQcAKtxYCLU"};
    public static final int A0A;
    public int A00;
    public ObjectAnimator A01;
    public ProgressBar A02;
    public AbstractC76068x A03;
    public AbstractC76068x A04;
    public AbstractC76068x A05;
    public AbstractC76068x A06;
    public C8822T7 A07;

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 83);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        String[] strArr = A09;
        if (strArr[0].charAt(7) != strArr[6].charAt(7)) {
            throw new RuntimeException();
        }
        A09[4] = "F3xM2b87YXaGRbor1WnSFNsn05JfW";
        A08 = new byte[]{-5, -3, -6, -14, -3, -16, -2, -2};
    }

    static {
        A03();
        A0A = (int) (AbstractC8345LP.A02 * 6.0f);
    }

    public C8449N5(C9237Zs c9237Zs) {
        this(c9237Zs, A0A, -12549889, 0);
    }

    public C8449N5(C9237Zs c9237Zs, int i3, int i4, int i5) {
        super(c9237Zs);
        this.A00 = -1;
        this.A06 = new AbstractC8700R8() { // from class: com.facebook.ads.redexgen.X.7F
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.core.AbstractC76068x
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C76339O c76339o) {
                if (this.A00.A07 != null) {
                    this.A00.A07(true);
                }
            }
        };
        this.A04 = new AbstractC8793Sd() { // from class: com.facebook.ads.redexgen.X.7E
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.core.AbstractC76068x
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C76349P c76349p) {
                this.A00.A02();
            }
        };
        this.A05 = new AbstractC8741Rn() { // from class: com.facebook.ads.redexgen.X.7D
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.core.AbstractC76068x
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C8789SZ c8789sz) {
                if (this.A00.A07 != null) {
                    this.A00.A07(true);
                }
            }
        };
        this.A03 = new AbstractC8799Sj() { // from class: com.facebook.ads.redexgen.X.7C
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.core.AbstractC76068x
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C76369R c76369r) {
                if (this.A00.A07 != null) {
                    this.A00.A05();
                }
            }
        };
        this.A02 = new ProgressBar(c9237Zs, null, R.attr.progressBarStyleHorizontal);
        A06(i4, i5);
        this.A02.setMax(10000);
        addView(this.A02, new RelativeLayout.LayoutParams(-1, i3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A02() {
        if (this.A01 != null) {
            this.A01.cancel();
            this.A01.setTarget(null);
            this.A01 = null;
            this.A02.clearAnimation();
        }
    }

    public final void A05() {
        A02();
        this.A01 = ObjectAnimator.ofInt(this.A02, A01(0, 8, 56), 0, 0);
        this.A01.setDuration(0L);
        this.A01.setInterpolator(new LinearInterpolator());
        this.A01.start();
        this.A00 = -1;
    }

    public final void A06(int i3, int i4) {
        ColorDrawable colorDrawable = new ColorDrawable(i4);
        ColorDrawable colorDrawable2 = new ColorDrawable(i4);
        Drawable secProgressDr = new ScaleDrawable(new ColorDrawable(i3), 8388611, 1.0f, -1.0f);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{colorDrawable, colorDrawable2, secProgressDr});
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.secondaryProgress);
        layerDrawable.setId(2, R.id.progress);
        this.A02.setProgressDrawable(layerDrawable);
    }

    public final void A07(boolean z2) {
        if (this.A07 == null) {
            return;
        }
        A02();
        int currentPositionInMillis = this.A07.getCurrentPositionInMillis();
        int duration = this.A07.getDuration();
        int i3 = duration > 0 ? (currentPositionInMillis * 10000) / duration : 0;
        int position = this.A00;
        if (position >= i3 || duration <= currentPositionInMillis) {
            return;
        }
        if (z2) {
            ProgressBar progressBar = this.A02;
            int position2 = this.A00;
            this.A01 = ObjectAnimator.ofInt(progressBar, A01(0, 8, 56), position2, i3);
            ObjectAnimator objectAnimator = this.A01;
            int position3 = Math.min(IronSourceConstants.INTERSTITIAL_DAILY_CAPPED, duration - currentPositionInMillis);
            objectAnimator.setDuration(position3);
            this.A01.setInterpolator(new LinearInterpolator());
            this.A01.start();
        } else {
            this.A02.setProgress(i3);
        }
        this.A00 = i3;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8685Qt
    public final void A9r(C8822T7 c8822t7) {
        this.A07 = c8822t7;
        c8822t7.getEventBus().A03(this.A04, this.A05, this.A06, this.A03);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8685Qt
    public final void AHD(C8822T7 c8822t7) {
        c8822t7.getEventBus().A04(this.A06, this.A05, this.A04, this.A03);
        this.A07 = null;
    }
}

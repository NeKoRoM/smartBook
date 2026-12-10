package com.facebook.ads.redexgen.core;

import android.view.View;
import android.view.ViewGroup;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ao */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9294ao implements InterfaceC73264B {
    public static byte[] A01;
    public final /* synthetic */ C7980FL A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 72);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-26, 4, Ascii.f52489SI, Ascii.f52489SI, 8, 7, -61, 4, Ascii.ETB, Ascii.ETB, 4, 6, Ascii.f52493VT, -61, Ascii.DC2, 17, -61, 4, -61, 6, Ascii.f52493VT, Ascii.f52482FF, Ascii.f52489SI, 7, -61, Ascii.SUB, Ascii.f52493VT, Ascii.f52482FF, 6, Ascii.f52493VT, -61, Ascii.f52482FF, Ascii.SYN, -61, 17, Ascii.DC2, Ascii.ETB, -61, 7, 8, Ascii.ETB, 4, 6, Ascii.f52493VT, 8, 7, -35, -61, -53, -55, -44, -44, -51, -52, -120, -52, -51, -36, -55, -53, -48, -120, -41, -42, -120, -55, -42, -120, -55, -44, -38, -51, -55, -52, -31, -120, -52, -51, -36, -55, -53, -48, -51, -52, -120, -53, -48, -47, -44, -52, -120};
    }

    public C9294ao(C7980FL c7980fl) {
        this.A00 = c7980fl;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC73264B
    public final void A40(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        AbstractC738256 abstractC738256A0F = C7980FL.A0F(view);
        if (abstractC738256A0F != null) {
            if (abstractC738256A0F.A0c() || abstractC738256A0F.A0f()) {
                abstractC738256A0F.A0P();
            } else {
                throw new IllegalArgumentException(A00(0, 48, 91) + abstractC738256A0F + this.A00.A1H());
            }
        }
        this.A00.attachViewToParent(view, i3, layoutParams);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC73264B
    public final void A5T(int i3) {
        AbstractC738256 abstractC738256A0F;
        View view = A6k(i3);
        if (view != null && (abstractC738256A0F = C7980FL.A0F(view)) != null) {
            if (!abstractC738256A0F.A0c() || abstractC738256A0F.A0f()) {
                abstractC738256A0F.A0T(256);
            } else {
                throw new IllegalArgumentException(A00(48, 43, 32) + abstractC738256A0F + this.A00.A1H());
            }
        }
        this.A00.detachViewFromParent(i3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC73264B
    public final View A6k(int i3) {
        return this.A00.getChildAt(i3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC73264B
    public final int A6l() {
        return this.A00.getChildCount();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC73264B
    public final AbstractC738256 A6o(View view) {
        return C7980FL.A0F(view);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC73264B
    public final int A9C(View view) {
        return this.A00.indexOfChild(view);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC73264B
    public final void ABr(View view) {
        AbstractC738256 abstractC738256A0F = C7980FL.A0F(view);
        if (abstractC738256A0F != null) {
            abstractC738256A0F.A07(this.A00);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC73264B
    public final void ACO(View view) {
        AbstractC738256 abstractC738256A0F = C7980FL.A0F(view);
        if (abstractC738256A0F != null) {
            abstractC738256A0F.A08(this.A00);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC73264B
    public final void AFZ() {
        int iA6l = A6l();
        for (int i3 = 0; i3 < iA6l; i3++) {
            View viewA6k = A6k(i3);
            this.A00.A1e(viewA6k);
            viewA6k.clearAnimation();
        }
        this.A00.removeAllViews();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC73264B
    public final void AFd(int i3) {
        View childAt = this.A00.getChildAt(i3);
        if (childAt != null) {
            this.A00.A1e(childAt);
            childAt.clearAnimation();
        }
        this.A00.removeViewAt(i3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC73264B
    public final void addView(View view, int i3) {
        this.A00.addView(view, i3);
        this.A00.A1d(view);
    }
}

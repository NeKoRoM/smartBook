package com.facebook.ads.redexgen.core;

import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mu */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8438Mu implements InterfaceC8707RF {
    public static byte[] A06;
    public ValueAnimator A00;
    public EnumC8706RE A01 = EnumC8706RE.A04;
    public final int A02;
    public final int A03;
    public final int A04;
    public final View A05;

    static {
        A05();
    }

    public static String A04(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 16);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A06 = new byte[]{49, 32, 61, 49, 6, 42, 41, 42, 55};
    }

    public C8438Mu(View view, int i3, int i4, int i5) {
        this.A02 = i3;
        this.A05 = view;
        this.A04 = i4;
        this.A03 = i5;
    }

    private void A06(int i3, int i4) {
        this.A01 = i3 == this.A04 ? EnumC8706RE.A03 : EnumC8706RE.A05;
        this.A00 = ObjectAnimator.ofInt((TextView) this.A05, A04(0, 9, 85), i3, i4);
        this.A00.setEvaluator(new ArgbEvaluator());
        this.A00.setDuration(this.A02);
        this.A00.addListener(new C8713RL(this, i3, i4));
        this.A00.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07(int i3, int i4, boolean z2) {
        if (z2) {
            A06(i3, i4);
        } else {
            ((TextView) this.A05).setTextColor(i4);
            this.A01 = i4 == this.A03 ? EnumC8706RE.A02 : EnumC8706RE.A04;
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8707RF
    public final void A3u(boolean z2, boolean z3) {
        int endColor = z3 ? this.A03 : this.A04;
        int startColor = z3 ? this.A04 : this.A03;
        A07(endColor, startColor, z2);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8707RF
    public final EnumC8706RE A8Q() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8707RF
    public final void cancel() {
        if (this.A00 != null) {
            this.A00.cancel();
        }
    }
}

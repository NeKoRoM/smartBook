package com.facebook.ads.redexgen.core;

import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3P */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractViewOnTouchListenerC72793P extends C7980FL implements View.OnTouchListener {
    public static byte[] A07;
    public static String[] A08 = {"ySOBxSJ7y2GELC2cR9WRTK6hAhZYocJS", "8dRmuXbfMCidMDGiSpjEcbCkPgx3mm8G", "li61zS9WhZTBvI47lvKtLPcqAcNkij1S", "lH5BfkXLxOyhi", "q0Ccq4Fbg7VKO8sxkIKNcZgKtjQ1fZ14", "ep7ggC7RKpg7Ol5cXUmXF8JhcfOkgUip", "fpgtpMAGWAVh3a0xLZP1kWTjCGk3An57", "s5"};
    public int A00;
    public C9299at A01;
    public InterfaceC8647QH A02;
    public boolean A03;
    public boolean A04;
    public int A05;
    public final int A06;

    public static String A09(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 110);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        A07 = new byte[]{-4, Ascii.ETB, 10, Ascii.f52481EM, -5, Ascii.f52490SO, Ascii.f52482FF, 34, Ascii.f52482FF, Ascii.NAK, Ascii.f52490SO, Ascii.ESC, -1, Ascii.DC2, Ascii.f52490SO, 32, -55, Ascii.CAN, Ascii.ETB, Ascii.NAK, 34, -55, Ascii.f52483FS, Ascii.f52488RS, Ascii.f52481EM, Ascii.f52481EM, Ascii.CAN, Ascii.ESC, Ascii.f52484GS, Ascii.f52483FS, -55, -11, Ascii.DC2, Ascii.ETB, Ascii.f52490SO, 10, Ascii.ESC, -11, 10, 34, Ascii.CAN, Ascii.f52488RS, Ascii.f52484GS, -10, 10, Ascii.ETB, 10, Ascii.DLE, Ascii.f52490SO, Ascii.ESC};
    }

    static {
        A0A();
    }

    public AbstractViewOnTouchListenerC72793P(C9237Zs c9237Zs) {
        super(c9237Zs);
        this.A05 = 0;
        this.A00 = 0;
        this.A03 = true;
        this.A04 = false;
        this.A06 = A05();
        setOnTouchListener(this);
    }

    public AbstractViewOnTouchListenerC72793P(C9237Zs c9237Zs, AttributeSet attributeSet) {
        super(c9237Zs, attributeSet);
        this.A05 = 0;
        this.A00 = 0;
        this.A03 = true;
        this.A04 = false;
        this.A06 = A05();
        setOnTouchListener(this);
    }

    public AbstractViewOnTouchListenerC72793P(C9237Zs c9237Zs, AttributeSet attributeSet, int i3) {
        super(c9237Zs, attributeSet, i3);
        this.A05 = 0;
        this.A00 = 0;
        this.A03 = true;
        this.A04 = false;
        this.A06 = A05();
        setOnTouchListener(this);
    }

    private int A05() {
        return ((int) getContext().getResources().getDisplayMetrics().density) * 10;
    }

    private int A06(int i3) {
        int delta = this.A00 - i3;
        int iA87 = this.A02.A87(delta);
        int scrollX = this.A06;
        if (delta > scrollX) {
            int scrollX2 = this.A05;
            return A08(scrollX2, iA87);
        }
        int scrollX3 = this.A06;
        if (delta < (-scrollX3)) {
            int i4 = this.A05;
            if (A08[6].charAt(24) != 67) {
                throw new RuntimeException();
            }
            A08[7] = "Vh4";
            int scrollX4 = A07(i4, iA87);
            return scrollX4;
        }
        int scrollX5 = this.A05;
        return scrollX5;
    }

    private int A07(int i3, int i4) {
        return Math.max(i3 - i4, 0);
    }

    private int A08(int i3, int i4) {
        return Math.min(i3 + i4, getItemCount() - 1);
    }

    public void A1y(int i3, boolean z2) {
        if (getAdapter() == null) {
            return;
        }
        this.A05 = i3;
        if (z2) {
            A1W(i3);
        } else {
            A1V(i3);
        }
    }

    public int getCurrentPosition() {
        return this.A05;
    }

    private int getItemCount() {
        if (getAdapter() == null) {
            return 0;
        }
        return getAdapter().A0E();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int rawX = (int) motionEvent.getRawX();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1 && actionMasked != 6 && actionMasked != 3) {
            int action = A08[7].length();
            if (action == 18) {
                throw new RuntimeException();
            }
            A08[4] = "tIjSEqZVzrzr7cEE0p57iZetopRejSVd";
            if (actionMasked != 4) {
                if (actionMasked == 0 || actionMasked == 5 || (this.A03 && actionMasked == 2)) {
                    this.A00 = rawX;
                    if (this.A03) {
                        this.A03 = false;
                    }
                    this.A04 = true;
                }
                return false;
            }
        }
        if (this.A04) {
            int rawX2 = A06(rawX);
            A1y(rawX2, true);
        }
        this.A03 = true;
        this.A04 = false;
        return true;
    }

    @Override // com.facebook.ads.redexgen.core.C7980FL
    public void setLayoutManager(AbstractC73644o abstractC73644o) {
        if (abstractC73644o instanceof C9299at) {
            super.setLayoutManager(abstractC73644o);
            this.A01 = (C9299at) abstractC73644o;
            return;
        }
        throw new IllegalArgumentException(A09(0, 50, 59));
    }

    public void setSnapDelegate(InterfaceC8647QH interfaceC8647QH) {
        this.A02 = interfaceC8647QH;
    }
}

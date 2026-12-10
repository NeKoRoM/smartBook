package com.facebook.ads.redexgen.core;

import android.os.Build;
import android.widget.Button;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.OL */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8527OL extends Button {
    public static String[] A0A = {"AuzWZ8osEfq4z249PYqxDxnd", "GmaNjpajnwuNMOpMTnafkSdm", "IXSwi1vel7aGkSvKIjHlp", "5xYCukR2VNv2y0", "9gt7y21mjsR", "XkvVk", "YCgMHGcNxR5BY", "3lMWF0VDfBsAiU48Gpk3b"};
    public static final int A0B = (int) (AbstractC8345LP.A02 * 16.0f);
    public static final int A0C = (int) (AbstractC8345LP.A02 * 4.0f);
    public int A00;
    public int A01;
    public C71551O A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final float A06;
    public final int A07;
    public final Runnable A08;
    public final Runnable A09;

    public AbstractC8527OL(C9237Zs c9237Zs, C71551O c71551o) {
        super(c9237Zs);
        this.A03 = false;
        this.A01 = 0;
        this.A00 = 0;
        this.A04 = true;
        this.A05 = false;
        this.A08 = new C8920Uh(this);
        this.A09 = new C8919Ug(this);
        this.A02 = c71551o;
        this.A07 = C8187Im.A05(c9237Zs);
        this.A06 = C8187Im.A00(c9237Zs);
        AbstractC8385M3.A0Y(this, false, 16);
        setGravity(17);
        A03();
    }

    private void A03() {
        if (this.A02 != null) {
            this.A00 = this.A02.A08(this.A05);
            this.A01 = this.A02.A09(this.A05);
        }
        AbstractC8385M3.A0O(this, this.A00, this.A04 ? A0C : 0);
        setTextColor(this.A01);
    }

    private void A04() {
        if (this.A07 < 0 || this.A03) {
            return;
        }
        this.A03 = true;
        String[] strArr = A0A;
        if (strArr[1].length() != strArr[0].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0A;
        strArr2[1] = "QVGWsKZ9hUXhPHMuZeCIqAcU";
        strArr2[0] = "lfolaSZCl8ASaScD6QDCGzAz";
        if (C8187Im.A2W(getContext()) && Build.VERSION.SDK_INT >= 16) {
            postDelayed(this.A08, this.A07);
        }
    }

    public C71551O getColorInfo() {
        return this.A02;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        A04();
    }

    public void setRoundedCornersEnabled(boolean z2) {
        this.A04 = z2;
        A03();
    }

    public void setText(String str) {
        super.setText((CharSequence) str.toUpperCase(Locale.US));
    }

    public void setUpButtonColors(C71551O c71551o) {
        this.A02 = c71551o;
        A03();
    }

    public void setViewShowsOverMedia(boolean z2) {
        this.A05 = z2;
        A03();
    }
}

package com.facebook.ads.redexgen.core;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.OE */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8520OE extends LinearLayout {
    public static byte[] A0A;
    public static final LinearLayout.LayoutParams A0B;
    public LinearLayout A00;
    public TextView A01;
    public String A02;
    public boolean A03;
    public final int A04;
    public final View.OnClickListener A05;
    public final RelativeLayout A06;
    public final C9237Zs A07;
    public final ViewOnClickListenerC8921Ui A08;
    public final C8536OU A09;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0A, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 11);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A0A = new byte[]{-96, -93, -93, -92, -77, -96, -88, -85, -78};
    }

    public abstract void A0D(int i3);

    static {
        A01();
        A0B = new LinearLayout.LayoutParams(-2, -2);
    }

    public AbstractC8520OE(C9237Zs c9237Zs, int i3, C71551O c71551o, boolean z2, String str, InterfaceC8208J7 interfaceC8208J7, InterfaceC8409MR interfaceC8409MR, C8738Rk c8738Rk, C8377Lv c8377Lv, C71601T c71601t, boolean z3, String str2) {
        super(c9237Zs);
        this.A02 = A00(0, 0, 37);
        AbstractC8385M3.A0K(this);
        this.A07 = c9237Zs;
        this.A04 = i3;
        this.A03 = z3;
        this.A02 = str2;
        this.A09 = new C8536OU(c9237Zs);
        AbstractC8385M3.A0M(this.A09, 0);
        AbstractC8385M3.A0K(this.A09);
        if (z3) {
            this.A00 = new LinearLayout(c9237Zs);
            this.A01 = new TextView(c9237Zs);
            AbstractC8385M3.A0K(this.A01);
        }
        this.A08 = new ViewOnClickListenerC8921Ui(c9237Zs, str, c71551o, z2, interfaceC8208J7, interfaceC8409MR, c8738Rk, c8377Lv, c71601t);
        AbstractC8385M3.A0G(1001, this.A08);
        this.A05 = AbstractC8547Of.A03(this.A08, A00(0, 9, 52));
        this.A06 = new RelativeLayout(c9237Zs);
        this.A06.setLayoutParams(A0B);
        AbstractC8385M3.A0K(this.A06);
    }

    public void A0C() {
        this.A09.setOnClickListener(this.A05);
    }

    public final ViewOnClickListenerC8921Ui getCTAButton() {
        return this.A08;
    }

    public View getExpandableLayout() {
        return null;
    }

    public final ImageView getIconView() {
        return this.A09;
    }

    public void setInfo(C71531M c71531m, C71561P c71561p, String str, String str2, InterfaceC8355LZ interfaceC8355LZ, InterfaceC8522OG interfaceC8522OG) {
        this.A08.setCta(c71561p, str, new HashMap(), interfaceC8355LZ, interfaceC8522OG);
        new AsyncTaskC8926Un(this.A09, this.A07).A05(this.A04, this.A04).A07(str2);
    }

    public void setTitleMaxLines(int i3) {
    }
}

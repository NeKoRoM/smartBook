package com.facebook.ads.internal.view;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.redexgen.core.AbstractC8345LP;
import com.facebook.ads.redexgen.core.AbstractC8385M3;
import com.facebook.ads.redexgen.core.AbstractC8408MQ;
import com.facebook.ads.redexgen.core.AbstractC8547Of;
import com.facebook.ads.redexgen.core.C71551O;
import com.facebook.ads.redexgen.core.C71661Z;
import com.facebook.ads.redexgen.core.C71721f;
import com.facebook.ads.redexgen.core.C8216JF;
import com.facebook.ads.redexgen.core.C8406MO;
import com.facebook.ads.redexgen.core.C8437Mt;
import com.facebook.ads.redexgen.core.C8445N1;
import com.facebook.ads.redexgen.core.C8649QJ;
import com.facebook.ads.redexgen.core.C9237Zs;
import com.facebook.ads.redexgen.core.EnumC8393MB;
import com.facebook.ads.redexgen.core.InterfaceC8407MP;
import com.facebook.ads.redexgen.core.InterfaceC8409MR;
import com.facebook.ads.redexgen.core.ViewOnClickListenerC8418Ma;
import com.facebook.ads.redexgen.core.ViewOnClickListenerC8921Ui;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class FullScreenAdToolbar extends AbstractC8408MQ {
    public static byte[] A0B;
    public static String[] A0C = {"bFTGQZCDUsZohbmTeIVqSIHEteTzH9ln", "yXw5A2C", "1AgOSkHO0Pb00RrFT9UOiqy", "TxDFqDHdXRoHKl2DTNxbpTLqI26RISWJ", "CWbWmw8OaNX6ff1fhEYiHQW6wjCjGro9", "znIzyGoGhCcdAsXYdQkLlPNG9alZ5sNL", "lf2qO9K", "XEgUxEHpppw1PxIgjlcxmDWHelwWu1Ow"};
    public static final int A0D;
    public static final int A0E;
    public static final int A0F;
    public static final int A0G;
    public static final int A0H;
    public C8406MO A00;
    public InterfaceC8407MP A01;
    public InterfaceC8407MP A02;
    public C8437Mt A03;
    public boolean A04;
    public boolean A05;
    public final RelativeLayout A06;
    public final C8216JF A07;
    public final InterfaceC8409MR A08;
    public final C8445N1 A09;
    public final C8649QJ A0A;

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 22);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        byte[] bArr = {113, -102, -99, -95, -109, 78, 111, -110, -100, -81, -70, -71, -68, -66, 106, -117, -82, -71, -76, -76, -79, -89, -90, -73};
        if (A0C[5].charAt(20) != 'l') {
            throw new RuntimeException();
        }
        A0C[2] = "ATFpsL3dKIxr1CEZIKZeGPZ";
        A0B = bArr;
    }

    static {
        A03();
        A0D = (int) (AbstractC8345LP.A02 * 10.0f);
        A0H = (int) (AbstractC8345LP.A02 * 16.0f);
        A0F = A0H - A0D;
        A0G = (A0H * 2) - A0D;
        A0E = (int) (AbstractC8345LP.A02 * 4.0f);
    }

    public FullScreenAdToolbar(C9237Zs c9237Zs, InterfaceC8409MR interfaceC8409MR, C8216JF c8216jf, int i3, int i4, boolean z2) {
        super(c9237Zs);
        this.A01 = null;
        this.A04 = true;
        this.A05 = z2;
        this.A08 = interfaceC8409MR;
        this.A07 = c8216jf;
        setGravity(16);
        this.A09 = new C8445N1(c9237Zs, i3, z2);
        this.A09.setContentDescription(A02(0, 8, 24));
        this.A09.setActionClickListener(new ViewOnClickListenerC8418Ma(this));
        if (!this.A05) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(A0F, A0F, A0G, A0F);
            addView(this.A09, layoutParams);
            this.A06 = new RelativeLayout(c9237Zs);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2);
            layoutParams2.weight = 1.0f;
            this.A0A = new C8649QJ(c9237Zs);
            AbstractC8385M3.A0G(1006, this.A0A);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams3.gravity = 17;
            this.A0A.setLayoutParams(layoutParams3);
            this.A06.addView(this.A0A);
            addView(this.A06, layoutParams2);
            if (i4 != -1) {
                A0C(c9237Zs, i4);
                return;
            }
            return;
        }
        if (i4 != -1) {
            A0C(c9237Zs, i4);
        }
        this.A06 = new RelativeLayout(c9237Zs);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 1.0f;
        this.A0A = new C8649QJ(c9237Zs);
        AbstractC8385M3.A0G(1006, this.A0A);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.gravity = 17;
        this.A0A.setLayoutParams(layoutParams5);
        this.A06.addView(this.A0A);
        addView(this.A06, layoutParams4);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.setMargins(0, A0H / 2, A0H / 2, A0H / 2);
        addView(this.A09, layoutParams6);
    }

    private void A04(View view, boolean z2) {
        if (view == null) {
            return;
        }
        view.setVisibility(z2 ? 0 : 8);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8408MQ
    public final void A05() {
        this.A09.A02();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8408MQ
    public final void A06() {
        if (this.A01 != null) {
            this.A02 = this.A01;
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8408MQ
    public final void A07() {
        this.A01 = getToolbarListener();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8408MQ
    public final void A08(float f3, int i3) {
        this.A09.A03(f3, i3);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8408MQ
    public final void A09(C71551O c71551o, boolean z2) {
        boolean z3 = this.A04;
        int iA04 = c71551o.A04(z3);
        this.A0A.A02(c71551o.A0A(z3), iA04);
        boolean z4 = this.A05;
        String strA02 = A02(8, 9, 52);
        if (!z4) {
            if (this.A00 != null) {
                this.A00.setIconColors(iA04);
                this.A00.setContentDescription(strA02);
            }
        } else if (this.A03 != null) {
            this.A03.setIconColors(iA04);
            this.A03.setContentDescription(strA02);
        }
        this.A09.A04(c71551o, z3, z2);
        if (z3) {
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-1778384896, 0});
            gradientDrawable.setCornerRadius(0.0f);
            AbstractC8385M3.A0S(this, gradientDrawable);
            boolean fullScreenEnabled = this.A05;
            setReportingViewColor(!fullScreenEnabled ? this.A00 : this.A03);
            return;
        }
        AbstractC8385M3.A0M(this, 0);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8408MQ
    public final boolean A0A() {
        return this.A09.A05();
    }

    public final void A0B(C71661Z c71661z, String str, int i3) {
        this.A09.setInitialUnskippableSeconds(i3);
        if (this.A05) {
            if (this.A03 != null) {
                this.A03.setAdDetails(c71661z, str, this.A07, this.A08);
            }
        } else {
            if (this.A00 == null) {
                return;
            }
            this.A00.setAdDetails(c71661z, str, this.A07, this.A08);
        }
    }

    public final void A0C(C9237Zs c9237Zs, int i3) {
        if (this.A00 != null) {
            AbstractC8385M3.A0J(this.A00);
            this.A00.removeAllViews();
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        if (!this.A05) {
            this.A00 = new C8406MO(c9237Zs, i3);
            layoutParams.setMargins(0, A0H / 2, A0H / 2, A0H / 2);
            addView(this.A00, layoutParams);
        } else {
            this.A03 = new C8437Mt(c9237Zs);
            layoutParams.setMargins(A0F, A0F, A0G, A0F);
            addView(this.A03, layoutParams);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8408MQ
    public View getDetailsContainer() {
        return this.A06;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8408MQ
    public int getToolbarActionMode() {
        return this.A09.getToolbarActionMode();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8408MQ
    public int getToolbarHeight() {
        return AbstractC8408MQ.A00;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8408MQ
    public InterfaceC8407MP getToolbarListener() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8408MQ
    public void setAdReportingVisible(boolean z2) {
        A04(!this.A05 ? this.A00 : this.A03, z2);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8408MQ
    public void setCTAClickListener(View.OnClickListener onClickListener) {
        this.A0A.setOnClickListener(onClickListener);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8408MQ
    public void setCTAClickListener(ViewOnClickListenerC8921Ui viewOnClickListenerC8921Ui) {
        this.A0A.setOnClickListener(AbstractC8547Of.A03(viewOnClickListenerC8921Ui, A02(17, 7, 47)));
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8408MQ
    public void setFullscreen(boolean z2) {
        this.A04 = z2;
    }

    public void setOnlyPageDetails(C71661Z c71661z) {
        if (c71661z != null) {
            this.A0A.setPageDetails(c71661z);
        } else {
            this.A0A.A01();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8408MQ
    public void setPageDetails(C71661Z c71661z, String str, int i3, C71721f c71721f) {
        this.A09.setInitialUnskippableSeconds(i3);
        this.A0A.setPageDetails(c71661z);
        if (this.A05) {
            if (this.A03 != null) {
                this.A03.setAdDetails(c71661z, str, this.A07, this.A08);
            }
        } else {
            if (this.A00 == null) {
                return;
            }
            this.A00.setAdDetails(c71661z, str, this.A07, this.A08);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8408MQ
    public void setPageDetailsVisible(boolean z2) {
        this.A06.removeAllViews();
        if (z2) {
            this.A06.addView(this.A0A);
        }
        this.A09.setToolbarMessageEnabled(!z2);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8408MQ
    public void setProgress(float f3) {
        this.A09.setProgress(f3);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8408MQ
    public void setProgressClickListener(View.OnClickListener onClickListener) {
        this.A09.setProgressClickListener(onClickListener);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8408MQ
    public void setProgressImage(EnumC8393MB enumC8393MB) {
        this.A09.setProgressImage(enumC8393MB);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8408MQ
    public void setProgressImmediate(float f3) {
        this.A09.setProgressImmediate(f3);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8408MQ
    public void setProgressSpinnerInvisible(boolean z2) {
        this.A09.setProgressSpinnerInvisible(z2);
    }

    private void setReportingViewColor(View view) {
        if (view != null) {
            AbstractC8385M3.A0Q(view, 0, -16777216, A0E);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8408MQ
    public void setToolbarActionMessage(String str) {
        this.A09.setToolbarMessage(str);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8408MQ
    public void setToolbarActionMode(int i3) {
        this.A09.setToolbarActionMode(i3);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8408MQ
    public void setToolbarListener(InterfaceC8407MP interfaceC8407MP) {
        this.A02 = interfaceC8407MP;
    }
}

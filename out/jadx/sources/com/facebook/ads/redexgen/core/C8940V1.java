package com.facebook.ads.redexgen.core;

import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.V1 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8940V1 extends AbstractC8458NE {
    public static byte[] A05;
    public static final int A06;
    public static final int A07;
    public static final int A08;
    public final ImageView A00;
    public final LinearLayout A01;
    public final ScrollView A02;
    public final C72212S A03;
    public final C9237Zs A04;

    public static String A0B(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 24);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0C() {
        A05 = new byte[]{-52, -21, -19, -11, 120, -95, -92, -88, -102, 85, 118, -103, 85, -121, -102, -91, -92, -89, -87, -98, -93, -100};
    }

    static {
        A0C();
        A08 = (int) (AbstractC8345LP.A02 * 8.0f);
        A07 = (int) (AbstractC8345LP.A02 * 10.0f);
        A06 = (int) (AbstractC8345LP.A02 * 44.0f);
    }

    public C8940V1(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, String str) {
        super(c9237Zs, interfaceC8208J7, str);
        this.A04 = c9237Zs;
        this.A03 = AbstractC72222T.A00(this.A04.A01());
        this.A00 = new ImageView(getContext());
        this.A00.setPadding(A07, A07, A07, A07);
        this.A00.setColorFilter(-10459280);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(A06, A06);
        layoutParams.gravity = 3;
        this.A00.setLayoutParams(layoutParams);
        this.A02 = new ScrollView(getContext());
        this.A02.setFillViewport(true);
        AbstractC8385M3.A0M(this.A02, -218103809);
        this.A01 = new LinearLayout(getContext());
        this.A01.setOrientation(1);
        this.A01.setPadding(A08, A08, A08, A08);
        this.A02.addView(this.A01, new FrameLayout.LayoutParams(-1, -2));
        addView(this.A02, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8458NE
    public final void A0L() {
        this.A00.setImageBitmap(AbstractC8394MC.A01(EnumC8393MB.CROSS));
        this.A00.setOnClickListener(new ViewOnClickListenerC8477NX(this));
        this.A00.setContentDescription(A0B(4, 18, 29));
        C8462NI c8462ni = new C8462NI(this.A04);
        c8462ni.setData(this.A03.A0H(), EnumC8393MB.HIDE_AD);
        c8462ni.setOnClickListener(new ViewOnClickListenerC8478NY(this, c8462ni));
        C8462NI c8462ni2 = new C8462NI(this.A04);
        c8462ni2.setData(this.A03.A0L(), EnumC8393MB.REPORT_AD);
        c8462ni2.setOnClickListener(new ViewOnClickListenerC8479NZ(this, c8462ni2));
        C8462NI c8462ni3 = new C8462NI(this.A04);
        c8462ni3.setData(this.A03.A0M(), EnumC8393MB.AD_CHOICES_ICON);
        c8462ni3.setOnClickListener(new ViewOnClickListenerC8480Na(this, c8462ni3));
        LinearLayout.LayoutParams menuParams = new LinearLayout.LayoutParams(-2, -2);
        menuParams.setMargins(A08, A08, A08, A08);
        menuParams.gravity = 17;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, 0);
        layoutParams.gravity = 17;
        layoutParams.weight = 1.0f;
        AbstractC8385M3.A0T(this.A01);
        this.A01.removeAllViews();
        this.A01.addView(this.A00);
        this.A01.addView(linearLayout, layoutParams);
        linearLayout.addView(c8462ni, menuParams);
        linearLayout.addView(c8462ni2, menuParams);
        linearLayout.addView(c8462ni3, menuParams);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8458NE
    public final void A0M() {
        AbstractC8385M3.A0I(this);
        AbstractC8385M3.A0J(this);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8458NE
    public final void A0N(C72252W c72252w, EnumC72232U enumC72232U) {
        String strA0H;
        EnumC8393MB enumC8393MB;
        int i3;
        this.A00.setOnClickListener(null);
        if (enumC72232U == EnumC72232U.A06) {
            strA0H = this.A03.A0F();
            enumC8393MB = EnumC8393MB.REPORT_AD;
            i3 = -552389;
        } else {
            strA0H = this.A03.A0H();
            enumC8393MB = EnumC8393MB.HIDE_AD;
            i3 = -13272859;
        }
        C8456NC c8456ncA0I = new C8456NC(this.A04, this.A0B).A0I(strA0H);
        String title = this.A03.A0D();
        C8456NC c8456ncA0H = c8456ncA0I.A0H(title);
        String title2 = c72252w.A04();
        C8457ND adHiddenView = c8456ncA0H.A0F(title2).A0K(false).A0E(enumC8393MB).A0D(i3).A0L(false).A0J(false).A0M();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.gravity = 17;
        layoutParams.weight = 1.0f;
        AbstractC8385M3.A0T(this.A01);
        this.A02.fullScroll(33);
        this.A01.removeAllViews();
        this.A01.addView(adHiddenView, layoutParams);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8458NE
    public final void A0O(C72252W c72252w, EnumC72232U enumC72232U) {
        boolean isReportFlow = enumC72232U == EnumC72232U.A06;
        C8476NW c8476nw = new C8476NW(this.A04, c72252w, this.A0B, isReportFlow ? EnumC8393MB.REPORT_AD : EnumC8393MB.HIDE_AD);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, 0);
        layoutParams.gravity = 17;
        layoutParams.weight = 1.0f;
        this.A00.setImageBitmap(AbstractC8394MC.A01(EnumC8393MB.BACK_ARROW));
        this.A00.setOnClickListener(new ViewOnClickListenerC8481Nb(this));
        this.A00.setContentDescription(A0B(0, 4, IronSourceConstants.FIRST_INSTANCE_RESULT));
        AbstractC8385M3.A0T(this.A01);
        this.A02.fullScroll(33);
        this.A01.removeAllViews();
        this.A01.addView(this.A00);
        this.A01.addView(c8476nw, layoutParams);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8458NE
    public final boolean A0P() {
        return true;
    }
}

package com.facebook.ads.redexgen.core;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.UZ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8912UZ extends AbstractC8550Oi implements InterfaceC8339LJ {
    public static byte[] A05;
    public static final int A06;
    public final AbstractC9379cD A00;
    public final C8341LL A01;
    public final InterfaceC8409MR A02;
    public final C8577P9 A03;
    public final C8649QJ A04;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 86);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{38, 42, Ascii.f52488RS, 36, 34};
    }

    static {
        A01();
        A06 = Resources.getSystem().getDisplayMetrics().widthPixels;
    }

    public C8912UZ(C8554Om c8554Om, boolean z2) {
        int id;
        int iA01;
        super(c8554Om, z2);
        this.A02 = c8554Om.A0A();
        this.A00 = c8554Om.A04();
        this.A03 = new C8577P9(c8554Om.A05(), c8554Om.A02());
        this.A03.A01(getTitleDescContainer(), z2);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        layoutParams.setMargins(AbstractC8550Oi.A07, AbstractC8550Oi.A07, AbstractC8550Oi.A07, AbstractC8550Oi.A07);
        getCtaButton().setLayoutParams(layoutParams);
        if (c8554Om.A0D()) {
            this.A04 = new C8649QJ(c8554Om.A05());
            this.A04.setPageDetails(c8554Om.A04().A1S());
            AbstractC8385M3.A0G(1007, this.A04);
            RelativeLayout.LayoutParams pageDetailsParams = new RelativeLayout.LayoutParams(-2, -2);
            pageDetailsParams.addRule(2, getCtaButton().getId());
            pageDetailsParams.setMargins(AbstractC8550Oi.A07, AbstractC8550Oi.A07 - (AbstractC8550Oi.A07 / 2), AbstractC8550Oi.A07, 0);
            this.A04.setLayoutParams(pageDetailsParams);
            id = this.A04.getId();
            iA01 = c8554Om.A01() - (AbstractC8550Oi.A07 / 2);
        } else {
            id = getCtaButton().getId();
            iA01 = c8554Om.A01();
            this.A04 = null;
        }
        FrameLayout insideContainerLayout = new FrameLayout(c8554Om.A05());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(10);
        layoutParams2.addRule(2, id);
        layoutParams2.setMargins(0, iA01, 0, 0);
        insideContainerLayout.setLayoutParams(layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams3.gravity = 17;
        layoutParams3.setMargins(AbstractC8550Oi.A07, 0, AbstractC8550Oi.A07, 0);
        insideContainerLayout.addView(this.A03, layoutParams3);
        addView(insideContainerLayout);
        if (this.A04 != null) {
            addView(this.A04);
        }
        addView(getCtaButton());
        getCtaButton().A0A(c8554Om.A04(), c8554Om.A09());
        View viewA02 = c8554Om.A02();
        this.A01 = C8341LL.A01(c8554Om.A05(), this.A00, this);
        C8340LK c8340lkA0A = this.A01.A0A(this.A00);
        c8554Om.A05().A0G().A00(c8340lkA0A.A01);
        getCtaButton().setCreativeAsCtaLoggingHelper(this.A01);
        if (viewA02 != null && c8340lkA0A.A00) {
            viewA02.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.redexgen.X.Os
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.A00.A13(view);
                }
            });
        } else if (viewA02 != null && C8187Im.A1C(getAdContextWrapper())) {
            AbstractC8517OB.A00(viewA02, C8187Im.A1D(getAdContextWrapper()), new ViewOnClickListenerC8561Ot(this));
        }
        if (C8187Im.A12(c8554Om.A05())) {
            getTitleDescContainer().setCTAClickListener(getCtaButton());
            if (c8554Om.A09() != null) {
                c8554Om.A09().setCTAClickListener(getCtaButton());
            }
        }
        if (this.A04 != null && C8187Im.A13(c8554Om.A05())) {
            this.A04.setOnClickListener(getCtaButton());
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8550Oi
    public final boolean A02() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8550Oi
    public final boolean A0C() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8550Oi
    public final void A0v() {
        super.A0v();
        this.A01.A0B();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8550Oi
    public final void A10(C71461F c71461f, String str, double d3, Bundle bundle) {
        super.A10(c71461f, str, d3, bundle);
        if (d3 > 0.0d) {
            int mediaHeight = (int) (((double) (A06 - (AbstractC8550Oi.A07 * 2))) / d3);
            this.A03.A00(mediaHeight);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8550Oi
    public final boolean A11() {
        return false;
    }

    public final /* synthetic */ void A13(View view) {
        getCtaButton().A09(A00(0, 5, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8339LJ
    public final void ACa() {
        this.A02.A4P(this.A00.A0Y());
    }
}

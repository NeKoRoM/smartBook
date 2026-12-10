package com.facebook.ads.redexgen.core;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.json.InterfaceC13347c3;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Uc */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8915Uc extends AbstractC8550Oi implements InterfaceC8339LJ {
    public static byte[] A03;
    public static String[] A04 = {"jViytUMb8W4ggVUJxJM4ipopCTL5", "9aLNfhHGIgyW1yw0lAvb2knTk6C61HAs", "tSRmVjXXTSnTtzrce7INiQjRTYiInlbV", "4hcdJiGUQmFME9vgh87fiTmYWHBJid0b", "Sl93MFe7LYTqHCUKgRBPFfcYUFdC2Wx2", "6CReOOSeiw7R4vGYWPFAi839J8MszZAI", "rkSedGSxOJTtoP7gEY2R8PFp4jzzUrYJ", "HZKY5YyrBfN27m9O42YnVDeAUeo6GkfS"};
    public final AbstractC9379cD A00;
    public final C8341LL A01;
    public final InterfaceC8409MR A02;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i3, i3 + i4);
        int i6 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A04[0].length() != 28) {
                throw new RuntimeException();
            }
            String[] strArr = A04;
            strArr[1] = "P3g3yiO3ICi92ZTGqQIjITPfAPWFUEMm";
            strArr[2] = "pyBqNmisWoZkDTGCi8bHuToayw1uFlPn";
            if (i6 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 78);
            i6++;
        }
    }

    public static void A01() {
        A03 = new byte[]{64, 68, 72, 78, 76};
    }

    static {
        A01();
    }

    public C8915Uc(C8554Om c8554Om, boolean z2) {
        FrameLayout.LayoutParams layoutParams;
        super(c8554Om, true);
        this.A02 = c8554Om.A0A();
        this.A00 = c8554Om.A04();
        RelativeLayout relativeLayout = new RelativeLayout(c8554Om.A05());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        AbstractC8385M3.A0R(relativeLayout, getAdContextWrapper());
        LinearLayout linearLayout = new LinearLayout(c8554Om.A05());
        linearLayout.setOrientation(!z2 ? 1 : 0);
        linearLayout.setGravity(80);
        AbstractC8385M3.A0K(linearLayout);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.setMargins(AbstractC8550Oi.A07, 0, AbstractC8550Oi.A07, AbstractC8550Oi.A07);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(z2 ? -2 : -1, -2);
        layoutParams4.setMargins(z2 ? AbstractC8550Oi.A07 : 0, z2 ? 0 : AbstractC8550Oi.A07, 0, 0);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(z2 ? 0 : -1, -2);
        layoutParams5.setMargins(0, 0, 0, 0);
        layoutParams5.weight = 1.0f;
        linearLayout.addView(getTitleDescContainer(), layoutParams5);
        this.A01 = C8341LL.A01(c8554Om.A05(), this.A00, this);
        C8340LK c8340lkA0A = this.A01.A0A(this.A00);
        c8554Om.A05().A0G().A00(c8340lkA0A.A01);
        if (c8554Om.A0D() && !z2) {
            C8649QJ c8649qj = new C8649QJ(c8554Om.A05());
            c8649qj.setPageDetails(c8554Om.A04().A1S());
            int iA04 = this.A06.A04().A1O().A00().A04(true);
            c8649qj.A02(iA04, iA04);
            AbstractC8385M3.A0G(1007, c8649qj);
            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams6.setMargins(0, AbstractC8550Oi.A07, 0, 0);
            linearLayout.addView(c8649qj, layoutParams6);
            if (C8187Im.A13(c8554Om.A05())) {
                c8649qj.setOnClickListener(getCtaButton());
            }
        }
        linearLayout.addView(getCtaButton(), layoutParams4);
        relativeLayout.addView(linearLayout, layoutParams3);
        getCtaButton().A0A(c8554Om.A04(), c8554Om.A09());
        View viewA02 = c8554Om.A02();
        if (viewA02 != null && (c8340lkA0A.A00 || C8187Im.A1C(getAdContextWrapper()))) {
            if (z2) {
                layoutParams = new FrameLayout.LayoutParams(-2, -1);
            } else {
                layoutParams = new FrameLayout.LayoutParams(-1, -2);
            }
            layoutParams.gravity = 17;
            FrameLayout frameLayout = new FrameLayout(c8554Om.A05());
            frameLayout.addView(viewA02, layoutParams);
            addView(frameLayout, new RelativeLayout.LayoutParams(-1, -1));
            getCtaButton().setCreativeAsCtaLoggingHelper(this.A01);
            if (c8340lkA0A.A00) {
                viewA02.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.redexgen.X.Og
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.A00.A13(view);
                    }
                });
            } else {
                AbstractC8517OB.A00(viewA02, C8187Im.A1D(getAdContextWrapper()), new ViewOnClickListenerC8549Oh(this));
            }
        } else if (viewA02 != null) {
            addView(viewA02, new RelativeLayout.LayoutParams(-1, -1));
        }
        addView(relativeLayout, layoutParams2);
        if (C8187Im.A12(c8554Om.A05())) {
            getTitleDescContainer().setCTAClickListener(getCtaButton());
            if (c8554Om.A09() != null) {
                c8554Om.A09().setCTAClickListener(getCtaButton());
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8550Oi
    public final void A0v() {
        super.A0v();
        this.A01.A0B();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8550Oi
    public final void A10(C71461F c71461f, String str, double d3, Bundle bundle) {
        super.A10(c71461f, str, d3, bundle);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8550Oi
    public final boolean A11() {
        return true;
    }

    public final /* synthetic */ void A13(View view) {
        getCtaButton().A09(A00(0, 5, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8339LJ
    public final void ACa() {
        this.A02.A4P(this.A00.A0Y());
    }
}

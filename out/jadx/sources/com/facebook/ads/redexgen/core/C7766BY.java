package com.facebook.ads.redexgen.core;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.BY */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7766BY extends AbstractC8916Ud {
    public static byte[] A02;
    public static String[] A03 = {"ccLmdgMtf", "50lpHgsnQSuWf1CWCacJGyiAwAWsDUud", "Nq2vo108Bdlpu7LWCjcAC5dDG31maruF", "TAe0PaklKNA7XHBVlxrhZCtyBfgeydAO", "ouUdcivF6", "IAXVD4SBpgtyrGYWX4yc8p2wBrUpSeUf", "nA5GNdAWyE31pAGlKcdnPdOQEY7Q2fwD", "a5Dyr8HKQP9cZfy0xnx35qJg31dQk6"};
    public static final int A04;
    public final View A00;
    public final boolean A01;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        int i6 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A03[7].length() != 30) {
                throw new RuntimeException();
            }
            String[] strArr = A03;
            strArr[0] = "FT3046kmt";
            strArr[4] = "J6Q3a22Lt";
            if (i6 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 71);
            i6++;
        }
    }

    public static void A01() {
        A02 = new byte[]{37, 33, 45, 43, 41};
    }

    static {
        A01();
        A04 = Resources.getSystem().getDisplayMetrics().widthPixels;
    }

    public C7766BY(C8554Om c8554Om, boolean z2) {
        super(c8554Om, true);
        this.A01 = z2;
        this.A00 = c8554Om.A02();
        A14();
        if (this.A01) {
            addView(c8554Om.A02(), new RelativeLayout.LayoutParams(-1, -1));
        } else {
            FrameLayout frameLayout = new FrameLayout(c8554Om.A05());
            RelativeLayout.LayoutParams insideContainerParams = new RelativeLayout.LayoutParams(-1, -1);
            insideContainerParams.addRule(2, getAdDetailsView().getId());
            frameLayout.setLayoutParams(insideContainerParams);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 17;
            layoutParams.setMargins(AbstractC8550Oi.A07, 0, AbstractC8550Oi.A07, 0);
            frameLayout.addView(this.A00, layoutParams);
            addView(frameLayout);
        }
        C8340LK c8340lkA0A = this.A07.A0A(getAdDataBundle());
        c8554Om.A05().A0G().A00(c8340lkA0A.A01);
        getCtaButton().setCreativeAsCtaLoggingHelper(this.A07);
        if (this.A00 != null) {
            if (c8340lkA0A.A00) {
                this.A00.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.redexgen.X.On
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.A00.A16(view);
                    }
                });
            } else if (C8187Im.A1C(getAdContextWrapper())) {
                AbstractC8517OB.A00(this.A00, C8187Im.A1D(getAdContextWrapper()), new ViewOnClickListenerC8556Oo(this));
            }
        }
        getAdDetailsView().bringToFront();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8550Oi
    public final boolean A02() {
        return this.A01 && super.A02();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8550Oi
    public final boolean A0C() {
        return this.A01 && super.A02();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8916Ud, com.facebook.ads.redexgen.core.AbstractC8550Oi
    public final void A10(C71461F c71461f, String str, double d3, Bundle bundle) {
        super.A10(c71461f, str, d3, bundle);
        if (!this.A01 && d3 > 0.0d) {
            int mediaHeight = (int) (((double) (A04 - (AbstractC8550Oi.A07 * 2))) / d3);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, mediaHeight);
            layoutParams.gravity = 17;
            int i3 = AbstractC8550Oi.A07;
            int mediaHeight2 = AbstractC8550Oi.A07;
            layoutParams.setMargins(i3, 0, mediaHeight2, 0);
            this.A00.setLayoutParams(layoutParams);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8550Oi
    public final boolean A11() {
        return this.A01;
    }

    public final /* synthetic */ void A16(View view) {
        getCtaButton().A09(A00(0, 5, 11));
    }
}

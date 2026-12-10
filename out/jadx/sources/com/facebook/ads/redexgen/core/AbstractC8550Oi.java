package com.facebook.ads.redexgen.core;

import android.content.res.Configuration;
import android.os.Bundle;
import android.widget.RelativeLayout;
import java.util.HashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Oi */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8550Oi extends RelativeLayout {
    public static final int A07 = (int) (AbstractC8345LP.A02 * 16.0f);
    public static final int A08 = (int) (AbstractC8345LP.A02 * 28.0f);
    public C71551O A00;
    public boolean A01;
    public final C9237Zs A02;
    public final InterfaceC8208J7 A03;
    public final ViewOnClickListenerC8921Ui A04;
    public final C8542Oa A05;
    public final C8554Om A06;

    public abstract boolean A11();

    public AbstractC8550Oi(C8554Om c8554Om, boolean z2) {
        C71551O c71551oA00;
        super(c8554Om.A05());
        this.A06 = c8554Om;
        this.A02 = c8554Om.A05();
        this.A03 = c8554Om.A06();
        if (c8554Om.A00() == 1) {
            c71551oA00 = c8554Om.A04().A1O().A01();
        } else {
            c71551oA00 = c8554Om.A04().A1O().A00();
        }
        this.A00 = c71551oA00;
        this.A01 = z2;
        this.A04 = new ViewOnClickListenerC8921Ui(c8554Om.A05(), c8554Om.A04(), this.A00, c8554Om.A06(), c8554Om.A0A(), c8554Om.A0C(), c8554Om.A08(), c8554Om.A07());
        this.A04.setRoundedCornersEnabled(A00());
        this.A04.setViewShowsOverMedia(A0C());
        AbstractC8385M3.A0G(1001, this.A04);
        this.A05 = new C8542Oa(this.A02, this.A00, this.A01, A01(), A02());
        AbstractC8385M3.A0K(this.A05);
    }

    public boolean A00() {
        return true;
    }

    public boolean A01() {
        return true;
    }

    public boolean A02() {
        return true;
    }

    public boolean A0C() {
        return true;
    }

    public void A0D(C76369R c76369r) {
    }

    public void A0E(C76339O c76339o) {
    }

    public void A0v() {
    }

    public void A0w() {
    }

    public void A0x() {
    }

    public void A0y() {
    }

    public void A0z() {
    }

    public void A10(C71461F c71461f, String str, double d3, Bundle bundle) {
        this.A05.A03(c71461f.A0F().A07(), c71461f.A0F().A02(), null, false, !A11() && d3 > 0.0d && d3 < 1.0d);
        this.A04.setCta(c71461f.A0G(), str, new HashMap());
    }

    public boolean A12(boolean z2) {
        return false;
    }

    public C9237Zs getAdContextWrapper() {
        return this.A02;
    }

    public InterfaceC8208J7 getAdEventManager() {
        return this.A03;
    }

    public int getCloseButtonStyle() {
        return 0;
    }

    public C71551O getColors() {
        return this.A00;
    }

    public ViewOnClickListenerC8921Ui getCtaButton() {
        return this.A04;
    }

    public C8542Oa getTitleDescContainer() {
        return this.A05;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        C71551O c71551oA00;
        super.onConfigurationChanged(configuration);
        if (configuration.orientation == 1) {
            c71551oA00 = this.A06.A04().A1O().A01();
        } else {
            c71551oA00 = this.A06.A04().A1O().A00();
        }
        this.A00 = c71551oA00;
        this.A04.setViewShowsOverMedia(A0C());
        this.A04.setUpButtonColors(this.A00);
        this.A05.A02(this.A00, this.A01);
    }
}

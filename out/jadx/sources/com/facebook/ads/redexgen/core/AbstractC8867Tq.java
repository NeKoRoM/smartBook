package com.facebook.ads.redexgen.core;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.view.FullScreenAdToolbar;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tq */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8867Tq extends FrameLayout implements InterfaceC8410MS {
    public static String[] A0D = {"TjJo4iSgng0vXhs45r72rqpPNY8skILr", "91ouIxxhnH3Z5", "W0nriFofCJUyd1UjJ1D34NnkecurTiQg", "io9DF8pP4zbnzlMZ0cU9ebyf5c8MGTpw", "GW5XhaY0JB8EDDs", "wmyPNYIHMh217", "CqbXOmo7iYNySqq5By1vz3nqMfrwlLlZ", "8HyCFF6UzaJGyjOzTS3wQDIkiaQQj"};
    public static final RelativeLayout.LayoutParams A0E = new RelativeLayout.LayoutParams(-1, -1);
    public boolean A00;
    public final AbstractC9379cD A01;
    public final C74786f A02;
    public final C9237Zs A03;
    public final InterfaceC8208J7 A04;
    public final C8216JF A05;
    public final C8377Lv A06;
    public final AbstractC8408MQ A07;
    public final InterfaceC8409MR A08;
    public final InterfaceC8453N9 A09;
    public final C8738Rk A0A;
    public final ViewOnSystemUiVisibilityChangeListenerC8372Lq A0B;
    public final AbstractC8737Rj A0C;

    public abstract void A0W();

    public abstract void A0Y(C74025Q c74025q);

    public abstract boolean A0Z();

    public AbstractC8867Tq(C9237Zs c9237Zs, InterfaceC8453N9 interfaceC8453N9, InterfaceC8208J7 interfaceC8208J7, AbstractC9379cD abstractC9379cD, C74786f c74786f, InterfaceC8409MR interfaceC8409MR) {
        super(c9237Zs);
        this.A0C = new C8871Tu(this);
        this.A06 = new C8377Lv();
        this.A00 = false;
        this.A03 = c9237Zs;
        this.A09 = interfaceC8453N9;
        this.A04 = interfaceC8208J7;
        this.A01 = abstractC9379cD;
        this.A02 = c74786f;
        this.A08 = interfaceC8409MR;
        this.A05 = new C8216JF(this.A01.A1U(), this.A04);
        this.A0A = new C8738Rk(this, 1, new WeakReference(this.A0C), this.A03);
        this.A0A.A0W(this.A01.A0O());
        this.A0A.A0X(this.A01.A0P());
        this.A07 = A0T();
        this.A0B = new ViewOnSystemUiVisibilityChangeListenerC8372Lq(this);
        this.A0B.A05(EnumC8371Lp.A02);
    }

    private FullScreenAdToolbar A0T() {
        FullScreenAdToolbar fullScreenAdToolbar = new FullScreenAdToolbar(this.A03, this.A08, this.A05, 1, this.A01.A1J(), this.A01.A1D());
        fullScreenAdToolbar.setFullscreen(true);
        int iA03 = this.A01.A1P().A0E().A03();
        fullScreenAdToolbar.setPageDetails(this.A01.A1S(), this.A01.A1U(), iA03, this.A01.A1T());
        fullScreenAdToolbar.A09(this.A01.A1O().A01(), ViewOnClickListenerC8921Ui.A08(this.A01));
        if (iA03 < 0) {
            boolean zA0O = this.A01.A1P().A0O();
            int unskippableSeconds = A0D[4].length();
            if (unskippableSeconds == 14) {
                throw new RuntimeException();
            }
            A0D[6] = "uU4tl2aYQOakqMcDwa3XaYHVuDk2NjaN";
            if (zA0O) {
                fullScreenAdToolbar.setToolbarActionMode(4);
            }
        }
        fullScreenAdToolbar.setToolbarListener(new C8868Tr(this));
        return fullScreenAdToolbar;
    }

    private void A0U() {
        if (this.A01.A1P().A0R()) {
            C8637Q7 c8637q7A0F = new C8635Q5(this.A03, this.A01.A1P().A0F(), this.A01.A1S()).A0A(this.A01.A1O().A01()).A0F();
            AbstractC8218JH.A04(c8637q7A0F, this.A05, EnumC8215JE.A0U);
            addView(c8637q7A0F, A0E);
            c8637q7A0F.A04(new C8869Ts(this));
            return;
        }
        A0W();
    }

    public final void A0V() {
        if (!this.A00) {
            this.A0A.A0U();
            this.A00 = true;
        }
    }

    public final void A0X(int i3, AbstractRunnableC8294KY abstractRunnableC8294KY) {
        new C8337LH(i3, new C8870Tt(this, i3, abstractRunnableC8294KY)).A07();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void A9q(Intent intent, Bundle bundle, C74025Q c74025q) {
        this.A08.A3q(this, A0E);
        A0Y(c74025q);
        A0U();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void AFx(Bundle bundle) {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public String getCurrentClientToken() {
        return this.A01.A1U();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final boolean onActivityResult(int i3, int i4, Intent intent) {
        return false;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public void onDestroy() {
        this.A0B.A03();
        if (!TextUtils.isEmpty(this.A01.A1U())) {
            this.A04.A9x(this.A01.A1U(), new C8514O8().A03(this.A0A).A02(this.A06).A05());
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.A06.A06(this.A03, motionEvent, this, this);
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setListener(InterfaceC8409MR interfaceC8409MR) {
    }

    public void setUpFullscreenMode(boolean z2) {
        EnumC8371Lp enumC8371Lp;
        if (Build.VERSION.SDK_INT < 19) {
            return;
        }
        if (z2) {
            enumC8371Lp = EnumC8371Lp.A03;
        } else {
            enumC8371Lp = EnumC8371Lp.A02;
        }
        this.A0B.A05(enumC8371Lp);
    }
}

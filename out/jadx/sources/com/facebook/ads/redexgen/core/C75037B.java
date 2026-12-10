package com.facebook.ads.redexgen.core;

import android.view.View;
import android.view.animation.AlphaAnimation;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.facebook.ads.internal.settings.AdInternalSettings;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7B */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C75037B extends AbstractC8980Vg<C8738Rk> implements InterfaceC75267e {
    public C9237Zs A00;
    public boolean A01;

    public C75037B(C8738Rk c8738Rk, C9237Zs c9237Zs) {
        super(c8738Rk);
        this.A00 = c9237Zs;
        this.A01 = false;
    }

    private void A00(int i3) {
        if (!this.A01) {
            this.A00.A0E().A3g(i3);
        }
        this.A01 = true;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        C8738Rk c8738RkA07 = A07();
        int iIntValue = 0;
        if (c8738RkA07 == null) {
            A00(0);
            return;
        }
        View view = c8738RkA07.A0C;
        AbstractC8737Rj abstractC8737Rj = (AbstractC8737Rj) c8738RkA07.A0E.get();
        int i3 = 1;
        boolean z2 = view == null;
        if (!z2 && abstractC8737Rj != null) {
            C8739Rl c8739RlA0E = C8738Rk.A0E(view, c8738RkA07.A0A, this.A00);
            if (c8739RlA0E.A04()) {
                C8738Rk.A05(c8738RkA07);
            } else {
                c8738RkA07.A00 = 0;
            }
            boolean z3 = c8738RkA07.A00 > c8738RkA07.A09;
            boolean wasViewable = c8738RkA07.A05 != null && c8738RkA07.A05.A04();
            if (z3 || !c8739RlA0E.A04()) {
                c8738RkA07.A05 = c8739RlA0E;
            }
            String strValueOf = String.valueOf(c8739RlA0E.A01());
            synchronized (c8738RkA07) {
                if (c8738RkA07.A06.containsKey(strValueOf)) {
                    iIntValue = ((Integer) c8738RkA07.A06.get(strValueOf)).intValue();
                }
                c8738RkA07.A06.put(strValueOf, Integer.valueOf(iIntValue + 1));
            }
            if (z3 && !wasViewable) {
                this.A01 = true;
                c8738RkA07.A03 = System.currentTimeMillis();
                if (c8738RkA07.A07) {
                    this.A00.A0E().A3h();
                }
                abstractC8737Rj.A03();
                if (BuildConfigApi.isDebug() && AdInternalSettings.isVisibleAnimation()) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                    alphaAnimation.setDuration(500L);
                    view.startAnimation(alphaAnimation);
                }
                if (!c8738RkA07.A0F) {
                    return;
                }
            } else if (!z3 && wasViewable) {
                this.A01 = true;
                if (c8738RkA07.A07) {
                    this.A00.A0E().A3D(c8739RlA0E.A02());
                }
                abstractC8737Rj.A00();
            } else {
                abstractC8737Rj.A02();
                if (!this.A01 && c8738RkA07.A07) {
                    this.A00.A0E().A3f(c8739RlA0E.A02());
                }
                this.A01 = true;
            }
            if (!c8738RkA07.A08 && c8738RkA07.A04 != null) {
                c8738RkA07.A0B.postDelayed(c8738RkA07.A04, c8738RkA07.A02);
                return;
            }
            return;
        }
        if (c8738RkA07.A07) {
            if (!z2) {
                i3 = 2;
            }
            A00(i3);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75267e
    public final C9237Zs A6G() {
        return this.A00;
    }
}

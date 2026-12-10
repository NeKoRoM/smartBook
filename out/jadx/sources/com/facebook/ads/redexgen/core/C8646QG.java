package com.facebook.ads.redexgen.core;

import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.QG */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8646QG implements InterfaceC8685Qt {
    public static String[] A0C = {"2ZSu0wXuDbQnaud22BC", "QCmSLF", "fQxhtf", "E3sU0uCnWEnB3ZcSzOkvj4xNFgaNSXPe", "Ye0yKWwaCEsRuR61siA7kBVWrkv2bkox", "1q930HE08Ni0sTckStF", "wfAs2pJjw0biCEJKLi3nGPcNksloIp8Y", "ZBBhRoR6L"};
    public C8822T7 A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final AbstractC8793Sd A07 = new AbstractC8793Sd() { // from class: com.facebook.ads.redexgen.X.9N
        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.facebook.ads.redexgen.core.AbstractC76068x
        /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
        public final void A03(C76349P c76349p) {
            this.A00.A05.removeCallbacksAndMessages(null);
            if (this.A00.A0D(EnumC8706RE.A04)) {
                this.A00.A03();
                this.A00.A06(true, false);
            }
            this.A00.A03 = true;
        }
    };
    public final AbstractC8799Sj A06 = new AbstractC8799Sj() { // from class: com.facebook.ads.redexgen.X.9M
        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.facebook.ads.redexgen.core.AbstractC76068x
        /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
        public final void A03(C76369R c76369r) {
            this.A00.A03();
            this.A00.A06(false, false);
            this.A00.A03 = true;
        }
    };
    public final AbstractC8741Rn A08 = new C76299K(this);
    public final AbstractC8700R8 A09 = new AbstractC8700R8() { // from class: com.facebook.ads.redexgen.X.9D
        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.facebook.ads.redexgen.core.AbstractC76068x
        /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
        public final void A03(C76339O c76339o) {
            if (this.A00.A02 || !this.A00.A0D(EnumC8706RE.A04)) {
                return;
            }
            this.A00.A03();
            this.A00.A06(true, false);
        }
    };
    public final AbstractC8689Qx A0A = new C761798(this);
    public final Handler A05 = new Handler();
    public final List<InterfaceC8707RF> A0B = new ArrayList();
    public int A00 = 2000;

    public C8646QG(boolean z2) {
        this.A02 = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A03() {
        this.A05.removeCallbacksAndMessages(null);
        Iterator<InterfaceC8707RF> it = this.A0B.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A0C[7].length() != 9) {
                throw new RuntimeException();
            }
            String[] strArr = A0C;
            strArr[6] = "Y40dGjVL9Zscw9FMyiKWKh6z3JvZ0T5u";
            strArr[4] = "hO4VpYUkDoigTR3nwiJ8PFOPPoG0N1QG";
            if (zHasNext) {
                it.next().cancel();
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A06(boolean z2, boolean z3) {
        Iterator<InterfaceC8707RF> it = this.A0B.iterator();
        while (it.hasNext()) {
            it.next().A3u(z2, z3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0D(EnumC8706RE enumC8706RE) {
        Iterator<InterfaceC8707RF> it = this.A0B.iterator();
        while (it.hasNext()) {
            if (it.next().A8Q() != enumC8706RE) {
                return false;
            }
        }
        return true;
    }

    public final void A0E() {
        this.A0B.clear();
    }

    public final void A0F() {
        if (this.A02) {
            this.A05.removeCallbacksAndMessages(null);
            this.A02 = false;
        }
    }

    public final void A0G() {
        this.A04 = true;
        this.A03 = true;
        A06(false, false);
    }

    public final void A0H(int i3) {
        this.A00 = i3;
    }

    public final void A0I(InterfaceC8707RF interfaceC8707RF) {
        this.A0B.add(interfaceC8707RF);
    }

    public final boolean A0J() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8685Qt
    public final void A9r(C8822T7 c8822t7) {
        this.A01 = c8822t7;
        c8822t7.getEventBus().A03(this.A07, this.A0A, this.A08, this.A09, this.A06);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8685Qt
    public final void AHD(C8822T7 c8822t7) {
        A03();
        c8822t7.getEventBus().A04(this.A06, this.A0A, this.A08, this.A09, this.A07);
        this.A01 = null;
    }
}

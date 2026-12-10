package com.facebook.ads.redexgen.core;

import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Uw */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8935Uw extends AbstractC73524c<C8842TR> {
    public int A00;
    public int A01;
    public int A02;
    public InterfaceC8409MR A03;
    public C8738Rk A04;
    public String A05;
    public List<C8650QK> A06;
    public final SparseBooleanArray A07 = new SparseBooleanArray();
    public final AbstractC9379cD A08;
    public final C74786f A09;
    public final C9237Zs A0A;
    public final InterfaceC8208J7 A0B;
    public final C9007W7 A0C;
    public final C8377Lv A0D;
    public final C7777Bl A0E;
    public final C8449N5 A0F;

    public C8935Uw(C9237Zs c9237Zs, List<C8650QK> list, AbstractC9379cD abstractC9379cD, InterfaceC8208J7 interfaceC8208J7, C9007W7 c9007w7, InterfaceC8409MR interfaceC8409MR, String str, C7777Bl c7777Bl, C8449N5 c8449n5) {
        this.A0A = c9237Zs;
        this.A0B = interfaceC8208J7;
        this.A0C = c9007w7;
        this.A09 = c9007w7.A10();
        this.A04 = c9007w7.A1A();
        this.A0D = c9007w7.A19();
        this.A03 = interfaceC8409MR;
        this.A08 = abstractC9379cD;
        this.A06 = list;
        this.A05 = str;
        this.A0E = c7777Bl;
        this.A0F = c8449n5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.AbstractC73524c
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final C8842TR A0C(ViewGroup viewGroup, int i3) {
        return new C8842TR(AbstractC8524OI.A00(new C8553Ol(this.A0A, this.A0B, this.A03, this.A08, null, this.A04, this.A0D).A0K(this.A0F).A0H(this.A0C).A0M(), this.A0C, this.A05, this.A0E), this.A07, this.A04, this.A06.size(), this.A0A, this.A08.A1Q());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.AbstractC73524c
    /* JADX INFO: renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final void A0D(C8842TR c8842tr, int i3) {
        C8650QK c8650qk = this.A06.get(i3);
        c8842tr.A0k(this.A04);
        c8842tr.A0j(c8650qk, this.A0B, this.A09, this.A0D, this.A05, this.A00, this.A02, this.A01);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73524c
    public final int A0E() {
        return this.A06.size();
    }

    public final void A0F(int i3, int i4, int i5) {
        boolean needsUpdate = i3 != this.A00;
        this.A00 = i3;
        this.A02 = i4;
        this.A01 = i5;
        if (needsUpdate) {
            A06();
        }
    }

    public final void A0G(C8738Rk c8738Rk) {
        this.A04 = c8738Rk;
    }
}

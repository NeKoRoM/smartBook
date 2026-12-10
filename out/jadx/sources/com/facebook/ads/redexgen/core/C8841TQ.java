package com.facebook.ads.redexgen.core;

import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.TQ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8841TQ extends AbstractC73524c<C8835TK> {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public AbstractC8408MQ A04;
    public InterfaceC8409MR A05;
    public String A06;
    public List<C8650QK> A07;
    public boolean A08;
    public final SparseBooleanArray A09 = new SparseBooleanArray();
    public final AbstractC9379cD A0A;
    public final C74786f A0B;
    public final C9237Zs A0C;
    public final InterfaceC8208J7 A0D;
    public final C8377Lv A0E;
    public final C8846TV A0F;
    public final C8738Rk A0G;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 18 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public C8841TQ(C9237Zs c9237Zs, List<C8650QK> list, AbstractC9379cD abstractC9379cD, InterfaceC8208J7 interfaceC8208J7, C74786f c74786f, C8738Rk c8738Rk, C8377Lv c8377Lv, InterfaceC8409MR interfaceC8409MR, String str, int i3, int i4, int i5, int i6, C8846TV c8846tv, AbstractC8408MQ abstractC8408MQ) {
        this.A0C = c9237Zs;
        this.A0D = interfaceC8208J7;
        this.A0B = c74786f;
        this.A0G = c8738Rk;
        this.A0E = c8377Lv;
        this.A05 = interfaceC8409MR;
        this.A0A = abstractC9379cD;
        this.A07 = list;
        this.A00 = i3;
        this.A03 = i6;
        this.A06 = str;
        this.A01 = i5;
        this.A02 = i4;
        this.A0F = c8846tv;
        this.A04 = abstractC8408MQ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.AbstractC73524c
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final C8835TK A0C(ViewGroup viewGroup, int i3) {
        return new C8835TK(AbstractC8591PN.A00(new C8553Ol(this.A0C, this.A0D, this.A05, this.A0A, null, this.A0G, this.A0E).A0J(this.A04).A0M(), this.A03, this.A06, this.A0F), this.A09, this.A0G, this.A00, this.A01, this.A02, this.A07.size(), this.A0C, this.A0A.A1Q());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.AbstractC73524c
    /* JADX INFO: renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final void A0D(C8835TK c8835tk, int i3) {
        c8835tk.A0j(this.A07.get(i3), this.A0D, this.A0B, this.A0E, this.A06);
        if (!this.A08 && i3 == 0) {
            c8835tk.AGH();
            this.A08 = true;
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73524c
    public final int A0E() {
        return this.A07.size();
    }
}

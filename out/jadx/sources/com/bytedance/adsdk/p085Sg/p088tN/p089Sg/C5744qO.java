package com.bytedance.adsdk.p085Sg.p088tN.p089Sg;

import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.NjR;
import com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5720tN;
import com.bytedance.adsdk.p085Sg.YFl.YFl.wXo;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5749Sg;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.tN.Sg.qO */
/* JADX INFO: loaded from: classes2.dex */
public class C5744qO implements InterfaceC5745tN {
    private final C5749Sg AlY;

    /* JADX INFO: renamed from: Sg */
    private final YFl f63230Sg;
    private final String YFl;

    /* JADX INFO: renamed from: tN */
    private final C5749Sg f63231tN;

    /* JADX INFO: renamed from: vc */
    private final boolean f63232vc;

    /* JADX INFO: renamed from: wN */
    private final C5749Sg f63233wN;

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.tN.Sg.qO$YFl */
    /* JADX INFO: loaded from: classes8.dex */
    public enum YFl {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static YFl YFl(int i3) {
            if (i3 == 1) {
                return SIMULTANEOUSLY;
            }
            if (i3 == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type ".concat(String.valueOf(i3)));
        }
    }

    public C5744qO(String str, YFl yFl, C5749Sg c5749Sg, C5749Sg c5749Sg2, C5749Sg c5749Sg3, boolean z2) {
        this.YFl = str;
        this.f63230Sg = yFl;
        this.f63231tN = c5749Sg;
        this.AlY = c5749Sg2;
        this.f63233wN = c5749Sg3;
        this.f63232vc = z2;
    }

    public C5749Sg AlY() {
        return this.f63231tN;
    }

    /* JADX INFO: renamed from: Sg */
    public YFl m56312Sg() {
        return this.f63230Sg;
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.p089Sg.InterfaceC5745tN
    public InterfaceC5720tN YFl(NjR njR, DSW dsw, com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl yFl) {
        return new wXo(yFl, this);
    }

    public String YFl() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: tN */
    public C5749Sg m56313tN() {
        return this.AlY;
    }

    public String toString() {
        return "Trim Path: {start: " + this.f63231tN + ", end: " + this.AlY + ", offset: " + this.f63233wN + "}";
    }

    /* JADX INFO: renamed from: vc */
    public boolean m56314vc() {
        return this.f63232vc;
    }

    /* JADX INFO: renamed from: wN */
    public C5749Sg m56315wN() {
        return this.f63233wN;
    }
}

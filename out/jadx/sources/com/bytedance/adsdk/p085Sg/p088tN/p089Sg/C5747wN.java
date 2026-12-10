package com.bytedance.adsdk.p085Sg.p088tN.p089Sg;

import android.graphics.Path;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.NjR;
import com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5720tN;
import com.bytedance.adsdk.p085Sg.YFl.YFl.qsH;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.AlY;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5749Sg;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5752tN;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5753vc;
import com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.tN.Sg.wN */
/* JADX INFO: loaded from: classes12.dex */
public class C5747wN implements InterfaceC5745tN {
    private final AlY AlY;
    private final String DSW;
    private final C5749Sg NjR;

    /* JADX INFO: renamed from: Sg */
    private final Path.FillType f63250Sg;
    private final DSW YFl;

    /* JADX INFO: renamed from: nc */
    private final boolean f63251nc;
    private final C5749Sg qsH;

    /* JADX INFO: renamed from: tN */
    private final C5752tN f63252tN;

    /* JADX INFO: renamed from: vc */
    private final C5753vc f63253vc;

    /* JADX INFO: renamed from: wN */
    private final C5753vc f63254wN;

    public C5747wN(String str, DSW dsw, Path.FillType fillType, C5752tN c5752tN, AlY alY, C5753vc c5753vc, C5753vc c5753vc2, C5749Sg c5749Sg, C5749Sg c5749Sg2, boolean z2) {
        this.YFl = dsw;
        this.f63250Sg = fillType;
        this.f63252tN = c5752tN;
        this.AlY = alY;
        this.f63254wN = c5753vc;
        this.f63253vc = c5753vc2;
        this.DSW = str;
        this.qsH = c5749Sg;
        this.NjR = c5749Sg2;
        this.f63251nc = z2;
    }

    public C5752tN AlY() {
        return this.f63252tN;
    }

    public C5753vc DSW() {
        return this.f63253vc;
    }

    /* JADX INFO: renamed from: Sg */
    public DSW m56327Sg() {
        return this.YFl;
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.p089Sg.InterfaceC5745tN
    public InterfaceC5720tN YFl(NjR njR, DSW dsw, YFl yFl) {
        return new qsH(njR, dsw, yFl, this);
    }

    public String YFl() {
        return this.DSW;
    }

    public boolean qsH() {
        return this.f63251nc;
    }

    /* JADX INFO: renamed from: tN */
    public Path.FillType m56328tN() {
        return this.f63250Sg;
    }

    /* JADX INFO: renamed from: vc */
    public C5753vc m56329vc() {
        return this.f63254wN;
    }

    /* JADX INFO: renamed from: wN */
    public AlY m56330wN() {
        return this.AlY;
    }
}

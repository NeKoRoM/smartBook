package com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl;

import com.bytedance.adsdk.YFl.p093Sg.AlY.EnumC5798tN;
import com.bytedance.adsdk.YFl.p093Sg.AlY.EnumC5799vc;
import com.bytedance.adsdk.YFl.p093Sg.AlY.InterfaceC5800wN;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl;

/* JADX INFO: renamed from: com.bytedance.adsdk.YFl.Sg.Sg.YFl.lG */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5808lG implements YFl {

    /* JADX INFO: renamed from: Sg */
    protected YFl f63402Sg;
    protected YFl YFl;

    /* JADX INFO: renamed from: tN */
    protected EnumC5798tN f63403tN;

    protected AbstractC5808lG(EnumC5798tN enumC5798tN) {
        this.f63403tN = enumC5798tN;
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl
    /* JADX INFO: renamed from: Sg */
    public String mo56451Sg() {
        return this.YFl.mo56451Sg() + this.f63403tN.YFl() + this.f63402Sg.mo56451Sg();
    }

    /* JADX INFO: renamed from: Sg */
    public void m56452Sg(YFl yFl) {
        this.f63402Sg = yFl;
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl
    public InterfaceC5800wN YFl() {
        return EnumC5799vc.OPERATOR_RESULT;
    }

    public void YFl(YFl yFl) {
        this.YFl = yFl;
    }

    public String toString() {
        return mo56451Sg();
    }
}

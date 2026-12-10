package com.bytedance.sdk.component.adexpress.p116Sg;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public class YoT implements InterfaceC5985nc.YFl {
    private AtomicBoolean AlY = new AtomicBoolean(false);

    /* JADX INFO: renamed from: Sg */
    private List<InterfaceC5985nc> f64114Sg;
    InterfaceC5981EH YFl;

    /* JADX INFO: renamed from: tN */
    private NjR f64115tN;

    public YoT(List<InterfaceC5985nc> list, NjR njR) {
        this.f64114Sg = list;
        this.f64115tN = njR;
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5985nc.YFl
    /* JADX INFO: renamed from: Sg */
    public InterfaceC5981EH mo56990Sg() {
        return this.YFl;
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5985nc.YFl
    /* JADX INFO: renamed from: Sg */
    public boolean mo56991Sg(InterfaceC5985nc interfaceC5985nc) {
        int iIndexOf = this.f64114Sg.indexOf(interfaceC5985nc);
        return iIndexOf < this.f64114Sg.size() - 1 && iIndexOf >= 0;
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5985nc.YFl
    public void YFl() {
        this.f64115tN.AlY();
        Iterator<InterfaceC5985nc> it = this.f64114Sg.iterator();
        while (it.hasNext() && !it.next().YFl(this)) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5985nc.YFl
    public void YFl(InterfaceC5981EH interfaceC5981EH) {
        this.YFl = interfaceC5981EH;
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5985nc.YFl
    public void YFl(InterfaceC5985nc interfaceC5985nc) {
        int iIndexOf = this.f64114Sg.indexOf(interfaceC5985nc);
        if (iIndexOf < 0) {
            return;
        }
        do {
            iIndexOf++;
            if (iIndexOf >= this.f64114Sg.size()) {
                return;
            }
        } while (!this.f64114Sg.get(iIndexOf).YFl(this));
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5985nc.YFl
    public void YFl(boolean z2) {
        this.AlY.getAndSet(z2);
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5985nc.YFl
    /* JADX INFO: renamed from: tN */
    public boolean mo56992tN() {
        return this.AlY.get();
    }
}

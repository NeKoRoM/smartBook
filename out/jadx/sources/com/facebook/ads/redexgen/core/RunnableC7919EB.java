package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.EB */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC7919EB implements Runnable {
    public final /* synthetic */ RunnableC7920EC A00;
    public final /* synthetic */ DownloadAction[] A01;

    public RunnableC7919EB(RunnableC7920EC runnableC7920EC, DownloadAction[] downloadActionArr) {
        this.A00 = runnableC7920EC;
        this.A01 = downloadActionArr;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            if (this.A00.A00.A03) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.A00.A00.A0C);
            this.A00.A00.A0C.clear();
            for (DownloadAction downloadAction : this.A01) {
                this.A00.A00.A02(downloadAction);
            }
            this.A00.A00.A02 = true;
            Iterator it = this.A00.A00.A0D.iterator();
            while (it.hasNext()) {
                ((InterfaceC7922EE) it.next()).ACB(this.A00.A00);
            }
            if (!arrayList.isEmpty()) {
                this.A00.A00.A0C.addAll(arrayList);
                this.A00.A00.A0B();
            }
            this.A00.A00.A0A();
            for (int i3 = 0; i3 < this.A00.A00.A0C.size(); i3++) {
                RunnableC7925EI runnableC7925EI = (RunnableC7925EI) this.A00.A00.A0C.get(i3);
                if (runnableC7925EI.A06 == 0) {
                    this.A00.A00.A0E(runnableC7925EI);
                }
            }
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}

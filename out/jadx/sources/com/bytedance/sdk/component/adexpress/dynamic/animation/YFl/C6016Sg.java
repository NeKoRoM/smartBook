package com.bytedance.sdk.component.adexpress.dynamic.animation.YFl;

import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC6029GS;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.animation.YFl.Sg */
/* JADX INFO: loaded from: classes9.dex */
public class C6016Sg implements InterfaceC6029GS {
    List<AlY> YFl = new ArrayList();

    public C6016Sg(View view, List<com.bytedance.sdk.component.adexpress.dynamic.AlY.YFl> list) {
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.AlY.YFl> it = list.iterator();
        while (it.hasNext()) {
            AlY alYYFl = C6019tN.YFl().YFl(view, it.next());
            if (alYYFl != null) {
                this.YFl.add(alYYFl);
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC6029GS
    /* JADX INFO: renamed from: Sg */
    public void mo57304Sg() {
        Iterator<AlY> it = this.YFl.iterator();
        while (it.hasNext()) {
            try {
                it.next().mo57304Sg();
            } catch (Exception unused) {
            }
        }
    }

    public void YFl() {
        Iterator<AlY> it = this.YFl.iterator();
        while (it.hasNext()) {
            try {
                it.next().m57305tN();
            } catch (Exception unused) {
            }
        }
    }
}

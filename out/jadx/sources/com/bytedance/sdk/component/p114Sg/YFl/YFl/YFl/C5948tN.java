package com.bytedance.sdk.component.p114Sg.YFl.YFl.YFl;

import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5940EH;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5941GA;
import com.bytedance.sdk.component.p114Sg.YFl.qsH;
import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.component.Sg.YFl.YFl.YFl.tN */
/* JADX INFO: loaded from: classes3.dex */
public class C5948tN implements qsH.YFl {

    /* JADX INFO: renamed from: Sg */
    AbstractC5941GA f63996Sg;
    List<qsH> YFl;

    /* JADX INFO: renamed from: tN */
    int f63997tN = 0;

    C5948tN(List<qsH> list, AbstractC5941GA abstractC5941GA) {
        this.YFl = list;
        this.f63996Sg = abstractC5941GA;
    }

    @Override // com.bytedance.sdk.component.Sg.YFl.qsH.YFl
    public AbstractC5940EH YFl(AbstractC5941GA abstractC5941GA) throws IOException {
        this.f63996Sg = abstractC5941GA;
        int i3 = this.f63997tN + 1;
        this.f63997tN = i3;
        if (i3 >= this.YFl.size()) {
            return null;
        }
        return this.YFl.get(this.f63997tN).YFl(this);
    }

    @Override // com.bytedance.sdk.component.Sg.YFl.qsH.YFl
    public AbstractC5941GA YFl() {
        return this.f63996Sg;
    }
}

package com.bytedance.sdk.component.p114Sg.YFl.YFl.YFl;

import android.text.TextUtils;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5941GA;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5951eT;
import com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5942Sg;

/* JADX INFO: loaded from: classes10.dex */
public class AlY extends AbstractC5951eT {
    public YFl NjR;
    public C5950wN qsH;

    public AlY(AbstractC5951eT.YFl yFl) {
        super(yFl);
        C5950wN c5950wN = new C5950wN();
        this.qsH = c5950wN;
        this.NjR = new YFl(c5950wN.mo56803Sg());
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.AbstractC5951eT
    public com.bytedance.sdk.component.p114Sg.YFl.AlY YFl() {
        return this.qsH;
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.AbstractC5951eT
    public InterfaceC5942Sg YFl(AbstractC5941GA abstractC5941GA) {
        abstractC5941GA.YFl(this);
        if (abstractC5941GA.mo56825Sg() == null || abstractC5941GA.mo56825Sg().YFl() == null || TextUtils.isEmpty(abstractC5941GA.mo56825Sg().YFl().toString())) {
            return null;
        }
        if (YFl.YFl == null || !YFl.YFl.mo56851Sg() || !this.NjR.m56854wN() || "setting".equals(abstractC5941GA.mo56827vc())) {
            C5947Sg c5947Sg = new C5947Sg(abstractC5941GA, this.qsH);
            this.qsH.mo56804tN().add(c5947Sg);
            return c5947Sg;
        }
        C5947Sg c5947Sg2 = new C5947Sg(abstractC5941GA, this.NjR);
        this.NjR.mo56804tN().add(c5947Sg2);
        return c5947Sg2;
    }
}

package com.bytedance.sdk.openadsdk.core.p161GA.p163tN;

import com.bytedance.sdk.component.utils.C6135vc;
import com.bytedance.sdk.openadsdk.p151Sg.C6280Sg;
import java.io.File;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.GA.tN.tN */
/* JADX INFO: loaded from: classes14.dex */
public class C6623tN extends C6280Sg {
    public C6623tN(int i3, int i4) {
        super(i3, i4);
    }

    public C6623tN(int i3, int i4, boolean z2) {
        super(i3, i4);
        this.YFl = z2;
    }

    @Override // com.bytedance.sdk.openadsdk.p151Sg.C6280Sg, com.bytedance.sdk.openadsdk.p151Sg.YFl
    protected void YFl(List<File> list) {
        int size = list.size();
        if (YFl(0L, size)) {
            return;
        }
        for (File file : list) {
            C6135vc.m57516tN(file);
            size--;
            if (YFl(file, 0L, size)) {
                return;
            }
        }
    }
}

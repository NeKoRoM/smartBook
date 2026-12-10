package com.bytedance.sdk.openadsdk.component.reward;

import com.bytedance.sdk.component.utils.C6122EH;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.Sg */
/* JADX INFO: loaded from: classes8.dex */
public class C6490Sg extends com.bytedance.sdk.component.qsH.qsH {
    private final List<? extends com.bytedance.sdk.component.qsH.qsH> YFl;

    public C6490Sg(String str, List<? extends com.bytedance.sdk.component.qsH.qsH> list) {
        super(str);
        this.YFl = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        List<? extends com.bytedance.sdk.component.qsH.qsH> list;
        if (C6122EH.m57470tN(C6707lG.YFl()) != 0 && (list = this.YFl) != null) {
            Iterator<? extends com.bytedance.sdk.component.qsH.qsH> it = list.iterator();
            while (it.hasNext()) {
                C6979mn.YFl(it.next(), 1);
                it.remove();
            }
        }
        try {
            com.bytedance.sdk.component.utils.DSW.YFl().removeCallbacks(this);
        } catch (Exception unused) {
        }
    }
}
